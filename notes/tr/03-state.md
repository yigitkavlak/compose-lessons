# 03 · Durumun sahibi ve ömrü

[İçindekiler](README.md) · [English](../en/03-state.md)

Bir alan için üç karar ver: Kim yazar? Kim okur? Hangi olaydan sonra değer hâlâ gerekli? İki kardeş aynı miktarı gösteriyorsa ilk ortak ebeveyn iyi bir başlangıçtır. quantity aşağı iner, onQuantityChange yukarı gider. Kotlin'deki by, state'in value erişimini devreder. onValueChange içindeki it ise kullanıcının önerdiği yeni metindir.

Yeniden çalışma, Activity'nin yeniden oluşturulması ve yeni süreç açılması üç ayrı deney. remember ilkinde yeterlidir. Küçük ve kaydedilebilir UI girdileri için rememberSaveable Android kayıtlı durumundan yararlanır. ViewModel yapılandırma değişimini aşar. Kullanıcının günler sonra tekrar bulması gereken kayıt için kalıcı veri gerekir. Önizlemede bir bileşene doğrudan value ve callback verebilmek sahipliğin doğru ayrıldığına işarettir.

<a id="lesson-06a"></a>

## 06a · Durumun ömrü

remember aynı composition konumunda yeniden çalışma boyunca değeri tutar. rememberSaveable desteklenen küçük değerleri Android'in kayıtlı durum mekanizmasından geri alabilir.

[StateLifetime.kt](../../app/src/main/java/dev/lessons/compose/state/StateLifetime.kt)

```kotlin
@Composable
fun StateLifetime() {
    var temporaryText by remember { mutableStateOf("") }
    var savedText by rememberSaveable { mutableStateOf("") }
    Column {
        OutlinedTextField(temporaryText, { temporaryText = it }, label = { Text("remember") })
        OutlinedTextField(savedText, { savedText = it }, label = { Text("rememberSaveable") })
    }
}
```

**Cihazda dene** — İki alana farklı metinler gir, ekranı döndür. Activity'nin gerçekten yeniden oluşturulduğu bir cihazda tekrar oku.

**Tahmin et** — Aynı yöntemle sipariş geçmişini saklar mıydın?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

İlk alan baştan başlar, kaydedilebilir String geri gelebilir. Büyük veya kalıcı kayıtlar için veri katmanı gerekir. Kayıtlı ekran durumu için siparişin küçük kimliğini taşımak yeterli olabilir.

</details>

<a id="lesson-06b"></a>

## 06b · Durumun sahibi

Miktarı hem seçim bileşeni hem özet okur. İkisini kapsayan ebeveyn miktarı saklar. Çocuk yeni değer isteğini callback ile gönderir.

[StateOwnership.kt](../../app/src/main/java/dev/lessons/compose/state/StateOwnership.kt)

```kotlin
@Composable
fun StateOwnership() {
    var quantity by rememberSaveable { mutableIntStateOf(1) }
    Column {
        QuantitySelector(quantity) { quantity = it }
        Text("Order quantity · $quantity")
        TextButton(onClick = { quantity = 1 }) { Text("Reset") }
    }
}

@Composable
private fun QuantitySelector(quantity: Int, onQuantityChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Button(enabled = quantity > 1, onClick = { onQuantityChange(quantity - 1) }) { Text("−") }
        Text(" $quantity ")
        Button(onClick = { onQuantityChange(quantity + 1) }) { Text("+") }
    }
}
```

**Cihazda dene** — Miktarı artır, özeti karşılaştır ve sıfırla. İkinci bir Reset düğmesi yerleştireceğin yeri çiz.

**Tahmin et** — İkinci düğme kendi quantity alanını tutsaydı ne olurdu?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Özet ile düğmenin değeri ayrışabilirdi. Sıfırlama olayını aynı sahibe ilet. Ebeveynin gönderdiği tek değeri iki bileşen de sonraki güncellemede alır.

</details>

<a id="lesson-06c"></a>

## 06c · Metin girişi ve tema

OutlinedTextField girilen metni callback'e yollar. Ebeveyn bu değeri saklar, NameBadge güncel adı alır. MaterialTheme alt bileşenlere renk ve tipografi sağlar.

[ThemeAndInput.kt](../../app/src/main/java/dev/lessons/compose/state/ThemeAndInput.kt)

```kotlin
@Composable
fun ThemeAndInput() {
    var name by rememberSaveable { mutableStateOf("") }
    var dark by rememberSaveable { mutableStateOf(false) }
    MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme()) {
        Surface {
            Column(Modifier.fillMaxWidth().padding(16.dp)) {
                TextButton(onClick = { dark = !dark }) { Text("Switch theme") }
                OutlinedTextField(name, { name = it }, singleLine = true, label = { Text("Display name") })
                NameBadge(name.ifBlank { "Guest" }, Modifier.padding(top = 8.dp))
            }
        }
    }
}

@Composable
private fun NameBadge(name: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, color = MaterialTheme.colorScheme.primaryContainer) {
        Text(name, Modifier.padding(12.dp), style = MaterialTheme.typography.titleLarge)
    }
}
```

**Cihazda dene** — Bir ad yaz, temayı değiştir, alanı temizle. NameBadge'e geçirilen padding ile içteki Text'in padding'ini karşılaştır.

**Tahmin et** — Boşluk hangi durumda rozetin rengine boyanır?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Kökteki Surface'a dışarıdan verilen padding renkli alanın dışında kalır. Text'in padding'i yüzeyin içinde alan açar. Ad boşalınca çağırandaki ifBlank Guest üretir.

</details>

### Bölüm ödevi

Aynı adı iki rozette göster. Temayı ve cihaz yönünü değiştir. İkinci rozete ayrı bir metin alanı açmadan sonuçları tahmin et.

<details>
<summary>Çözüm yolu ve kabul ölçütü</summary>

Ebeveynin name değerini iki kez geçir. Yazarken rozetler birlikte değişmeli, tema değişince metin korunmalı. Desteklenen Activity yeniden oluşturmasında saveable ad geri gelmeli.

</details>

[State and Jetpack Compose](https://developer.android.com/develop/ui/compose/state)

[← Önceki bölüm](02-composition.md) · [İçindekiler](README.md) · [Sonraki bölüm →](04-layout.md)
