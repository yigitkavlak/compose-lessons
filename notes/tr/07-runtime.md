# 07 · Çağrıların atlanması, snapshot ve işlerin ömrü

[İçindekiler](README.md) · [English](../en/07-runtime.md)

Derleyici raporundaki `skippable` işareti, Compose’un uygun koşullarda o fonksiyonu yeniden çalıştırmadan geçebileceğini belirtir. Üst bileşen yeniden çalıştığında Compose parametreleri karşılaştırır. Fonksiyonun okuduğu durumun değişmesi de sonucu etkileyebilir. Bu deneyde kararlı parametrelerde değer eşitliği, kararsız liste parametresinde ise aynı nesnenin verilip verilmediği önemlidir. Logcat kayıtlarını karşılaştırırken ekran ilk açıldığında oluşan kaydı ayrı say.

Aynı durum nesnesini iki farklı *snapshot* içinde okuduğunda farklı değerler görebilirsin. İlk deneyde üç okumanın yerini kodda işaretle. Kanal deneyinde ise işin ne zaman başladığını ve iptal edildiğini bir zaman çizgisine yaz. `SideEffect`, Compose değişiklikleri başarıyla uyguladıktan sonra çalışır. `LaunchedEffect` ise ilgili çağrının ömrüne bağlı bir coroutine başlatır.

<a id="lesson-10a"></a>

## 10a · Kararlı girdiler ve çağrıların atlanması (strong skipping)

Derleyici, yeniden başlatılabilen bir fonksiyonun uygun koşullarda atlanmasını sağlayan kod üretebilir. *Strong skipping* etkin olduğunda bu örnekteki kararsız `List` parametresi için Compose iki başvurunun aynı liste nesnesini gösterip göstermediğine bakar.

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

**Cihazda dene** — Logcat’te `ComposeLessons` etiketine göre filtrele. **Reuse** açıkken **Refresh parent** düğmesine iki kez bas. Ardından **Reuse** seçeneğini kapatıp aynı işlemi tekrarla. İki denemede kaç `LabelSummary applied` kaydı gördün?

**Tahmin et** — Aynı öğeleri içeren iki liste neden farklı sayıda kayıt oluşturabilir?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

**Reuse** açıkken alt bileşene her seferinde aynı liste verilir. Kapalıyken aynı öğeleri içeren yeni bir `ArrayList` oluşturulur. İçerik aynı kalsa da ikinci durumda nesne değişir. `SideEffect` içindeki kayıt, Compose’un bu çağrının sonucunu uyguladığını gösterir.

</details>

<a id="lesson-10b"></a>

## 10b · Bir snapshot içindeki değişiklik ne zaman görünür?

Değiştirilebilir bir *snapshot* içinde yaptığın değişikliği aynı snapshot’tan hemen okuyabilirsin. Dışarıdaki kod bu yeni değeri ancak `apply()` başarıyla tamamlandığında görür.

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

**Cihazda dene** — **Stage and publish** düğmesine iki kez bas. Her denemede üç değeri sırayla yaz: taslağın içinde okunan değer, `apply()` öncesinde dışarıda okunan değer ve işlemden sonra dışarıda okunan değer.

**Tahmin et** — İlk denemede aynı stok için hem 12 hem de 10 nasıl okunabiliyor?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Taslakta stok 10’dan 12’ye çıkar. Taslağın dışında `apply()` öncesinde 10, sonrasında 12 okunur. İkinci denemede bu üç değer sırasıyla 14, 12 ve 14 olur. `finally` bloğundaki `dispose()` taslağın kullandığı kaynakları serbest bırakır.

</details>

<a id="lesson-10c"></a>

## 10c · LaunchedEffect ne zaman iptal edilir?

`LaunchedEffect`, çağrı ekrana ilk kez dahil olduğunda bir coroutine başlatır. Anahtar değişirse önceki işi iptal edip yenisini başlatır. Çağrı kaldırılırsa son iş de iptal edilir.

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

**Cihazda dene** — A kanalının yanıtı gelmeden B kanalına geç. Bir buçuk saniye dolmadan **Disconnect** düğmesine bas. İki saniye bekle ve **Connect** ile yeniden bağlan.

**Tahmin et** — Yeniden bağlandığında hangi kanaldan yanıt beklersin?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Yeniden bağlanınca seçili olan B kanalı için yeni bir iş başlar. Bekleme süresi dolduğunda **Received from B** görünür. B kanalına geçmek A’nın bekleyen işini, bağlantıyı kesmek de B’nin ilk işini iptal etmiştir.

</details>

**Derleyici raporunu incele.** Aşağıdaki komutu projenin ana klasöründe çalıştır.

```sh
./gradlew :app:compileDebugKotlin -PlessonReports --rerun-tasks
```

`app/build/lesson-reports` klasöründeki raporda `LabelSummary` fonksiyonunu bul. `restartable` ve `skippable` fonksiyonun özelliklerini, `unstable labels` ise parametrenin kararlılığını belirtir. Raporu açık tutarak 10a’daki deneyi önce aynı listeyle, sonra yeni bir listeyle tekrarla.

### Bölüm ödevi

Etiket listesi eşit içerikli yeni nesne olsun. Sonra yeni kanala geçip cevap gelmeden bağlantıyı kes. Hangi gözlem için hangi aracı kullanırsın?

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

Liste için derleyici raporundaki `LabelSummary` kaydını Logcat’teki `LabelSummary applied` satırlarıyla karşılaştır. Kanal deneyinde bağlantı kesilince **Disconnected** yazdığını, yeniden bağlanınca seçili kanaldan yanıt geldiğini doğrula. Kaç kayıt oluştuğu, bir karenin kaç milisaniyede çizildiğini göstermez.

</details>

[Jorge Castillo · Jetpack Compose Internals](https://composeinternals.com/book)

[← Önceki bölüm](06-workshop.md) · [İçindekiler](README.md) · [Sonraki bölüm →](08-performance.md)
