# 07 · Atlama, snapshot ve effect ömrü

[İçindekiler](README.md) · [English](../en/07-runtime.md)

Bir composable'ın derleyici raporunda skippable görünmesi, her çağrıda atlanacağı anlamına gelmez. Bir ebeveyn tekrar çalıştığında değişen girdiler ve gözlemlenen okumalar önemlidir. İlk uygulama kaydı ile deney düğmesine bastıktan sonraki kayıtları ayrı say. Kararlı parametreler için eşitlik, bu laboratuvardaki kararsız liste için referans kimliği karşılaştırması sonucu etkileyebilir.

Snapshot deneyinde üç okuma yerini yaz. Bir iş aynı state nesnesine sahipken bile hangi snapshot içinde okuduğu gördüğü sürümü değiştirir. Effect deneyinde ise bir zaman çizgisi çiz: giriş, anahtar değişimi, çıkış, tekrar giriş. SideEffect başarıyla uygulanan composition'dan sonra gözlem yapmak için, LaunchedEffect ise yaşam döngülü askıya alınabilir iş için kullanılır.

<a id="lesson-10a"></a>

## 10a · Kararlı girdiler ve strong skipping

Derleyici yeniden başlatılabilir bir fonksiyon için atlama yolu üretebilir. Strong skipping altında buradaki kararsız List girdisinde nesne kimliği karşılaştırılır.

[SkippingLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/SkippingLab.kt)

```kotlin
@Composable
fun SkippingLab() {
    var refresh by remember { mutableIntStateOf(0) }
    var reuse by remember { mutableStateOf(true) }
    val saved = remember { listOf("Ink", "Paper") }
    val labels = if (reuse) saved else ArrayList(saved)
    Column {
        Text("Parent refresh: $refresh")
        Button(onClick = { refresh++ }) { Text("Refresh parent") }
        Button(onClick = { reuse = !reuse }) { Text(if (reuse) "Reuse: on" else "Reuse: off") }
        LabelSummary(labels)
    }
}

@Composable
private fun LabelSummary(labels: List<String>) {
    SideEffect { Log.i("ComposeLessons", "LabelSummary applied") }
    Text(labels.joinToString())
}
```

**Cihazda dene** — Logcat'te ComposeLessons etiketini filtrele. Reuse açıkken iki kez Refresh parent'a bas. Kapatıp tekrarla. LabelSummary applied satırlarını karşılaştır.

**Tahmin et** — İçerikleri eşit iki liste niçin farklı sonuç verebilir?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Bir yol aynı nesneyi, diğeri her çalışmada yeni ArrayList'i iletir. Ebeveyn güncellenirken alt çağrının girdisi kimlikçe değişebilir. SideEffect kaydı başarıyla uygulanmış çalışmayı gösterir.

</details>

<a id="lesson-10b"></a>

## 10b · Snapshot içinde yalıtılmış yazma

Mutable snapshot aynı state nesnesinin taslak değerini kendi bağlamında görebilir. Başarılı apply bu yazmayı dışarıya yayımlar.

[SnapshotLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/SnapshotLab.kt)

```kotlin
@Composable
fun SnapshotLab() {
    var stock by remember { mutableIntStateOf(10) }
    var trace by remember { mutableStateOf("Ready") }
    Column {
        Text("Published stock: $stock")
        Button(onClick = {
            val draft = Snapshot.takeMutableSnapshot()
            try {
                val inside = draft.enter { stock += 2; stock }
                val beforeApply = stock
                draft.apply().check()
                trace = "Inside: $inside / Outside before apply: $beforeApply / After: $stock"
            } finally {
                draft.dispose()
            }
        }) { Text("Stage and publish") }
        Text(trace)
    }
}
```

**Cihazda dene** — Stage and publish'e iki kez bas. Her turda içeride, apply öncesi dışarıda ve sonrasında okunan üç sayıyı sırayla kaydet.

**Tahmin et** — İlk turda 12 ve 10 nasıl ikisi de doğru olabilir?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Taslak 10'u 12 yapar, dış okuma apply öncesi 10 görür, sonrasında 12 görür. İkinci tur 14 / 12 / 14 üretir. finally içindeki dispose taslağın kaynaklarını bırakır.

</details>

<a id="lesson-10c"></a>

## 10c · Bir effect ne zaman iptal olur?

LaunchedEffect çağrısı composition'da kaldığı sürece anahtarına bağlı bir coroutine yönetir. Anahtar değişince eski iş iptal edilir. Çağrı daldan çıkınca iş de sona erer.

[EffectKeysLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/EffectKeysLab.kt)

```kotlin
@Composable
fun EffectKeysLab() {
    var channel by remember { mutableStateOf("A") }
    var visible by remember { mutableStateOf(true) }
    var message by remember { mutableStateOf("Waiting") }
    Column {
        Button(onClick = { channel = if (channel == "A") "B" else "A" }) { Text("Switch channel") }
        Button(onClick = { visible = !visible }) { Text(if (visible) "Disconnect" else "Connect") }
        Text("Selected channel: $channel")
        if (visible) {
            LaunchedEffect(channel) {
                message = "Waiting for $channel"
                delay(1500)
                message = "Received from $channel"
            }
            Text(message)
        } else {
            Text("Disconnected")
        }
    }
}
```

**Cihazda dene** — A yanıtından önce B'ye geç ve 1,5 saniye dolmadan Disconnect'e bas. İki saniye bekleyip Connect'e bas.

**Tahmin et** — Geri gelince hangi kanaldan yanıt beklersin?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Güncel kanal B için yeni iş başlar, gecikmenin ardından Received from B görünür. B'ye geçiş A'nın gecikmesini, Disconnect ise ilk B işini iptal etmiştir.

</details>

**Derleyici kararını incele.** Proje kökünden çalıştır.

```sh
./gradlew :app:compileDebugKotlin -PlessonReports --rerun-tasks
```

app/build/lesson-reports içindeki composables raporunda LabelSummary ara. Fonksiyonun restartable/skippable niteliklerini ve labels parametresinin kararlılığını ayrı oku. Sonra 10a’daki aynı/yeni nesne deneyini tekrar et.

### Bölüm ödevi

Etiket listesi eşit içerikli yeni nesne olsun. Sonra yeni kanala geçip cevap gelmeden bağlantıyı kes. Hangi gözlem için hangi aracı kullanırsın?

<details>
<summary>Çözüm yolu ve kabul ölçütü</summary>

Liste için derleyici raporunda LabelSummary ve Logcat'te applied kaydını karşılaştır. Kanal için bekleyip Disconnected durumunu ve geri bağlanınca güncel kanalın yanıtını gözle. Log adedi kare süresini ölçmez.

</details>

[Jorge Castillo · Jetpack Compose Internals](https://composeinternals.com/book)

[← Önceki bölüm](06-workshop.md) · [İçindekiler](README.md) · [Sonraki bölüm →](08-performance.md)
