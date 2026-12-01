# 03 · Durumun sahibi ve ömrü

[İçindekiler](README.md) · [English](../en/03-state.md)

Bir değeri nerede tutacağına karar verirken şu soruları sor: Değeri kim okuyor, kim değiştiriyor ve ne kadar süre saklamak gerekiyor? İki bileşen aynı miktarı gösteriyorsa değeri en yakın ortak üst bileşende tutabilirsin. Üst bileşen `quantity` değerini alt bileşene verir. Alt bileşen de kullanıcı miktarı değiştirdiğinde `onQuantityChange` fonksiyonunu çağırır. Kotlin’de `by` kullanımı, durum nesnesinin `value` özelliğini her seferinde açıkça yazmadan okuyup değiştirmeyi sağlar. `onValueChange` içindeki `it` ise metin alanından gelen yeni değerdir.

Bir fonksiyonun yeniden çalışması, Activity’nin yeniden oluşturulması ve uygulamanın yeni bir süreçte başlaması farklı durumlardır. `remember` ilkinde değeri korur. Activity yeniden oluşturulduğunda `rememberSaveable` küçük ekran verilerini Android’in kaydettiği durumdan geri yükleyebilir. `ViewModel` da ekranın döndürülmesi gibi yapılandırma değişikliklerinde veriyi korur. Günler sonra da erişilmesi gereken kayıtlar için kalıcı depolama gerekir. Değeri üst bileşende tuttuğunda alt bileşeni önizlemede örnek bir değer ve olay işleyicisiyle tek başına gösterebilirsin.

<a id="lesson-06a"></a>

## 06a · Durumun ömrü

Bir çağrı aynı konumda kaldığı sürece `remember`, yeniden çalıştırmalar arasında değeri korur. `rememberSaveable` ise Android’in kaydedebildiği küçük değerleri Activity yeniden oluşturulduğunda geri yükleyebilir.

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

**Cihazda dene** — İki alana farklı metinler yaz ve cihazı döndür. Activity yeniden oluşturulduğunda hangi metnin ekranda kaldığına bak.

**Tahmin et** — Aynı yöntemle sipariş geçmişini saklar mıydın?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

İlk alan başlangıç değerine döner. İkinci alandaki metni `rememberSaveable` geri yükleyebilir. Sipariş geçmişini kalıcı depolamada sakla. Aynı sipariş ekranına dönebilmek için ekran durumunda yalnızca sipariş kimliğini saklamak yeterli olabilir.

</details>

<a id="lesson-06b"></a>

## 06b · Durumun sahibi

Hem miktar seçici hem de sipariş özeti aynı değeri gösterir. Bu değeri ikisinin ortak üst bileşeni saklar. Kullanıcı miktarı değiştirdiğinde seçici, yeni değeri `onQuantityChange` ile üst bileşene bildirir.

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

**Cihazda dene** — Miktarı artır ve özetteki sayıyla karşılaştır. **Reset** düğmesine bas. İkinci bir sıfırlama düğmesi ekleseydin hangi değeri değiştirmesi gerekirdi?

**Tahmin et** — İkinci düğme kendi quantity alanını tutsaydı ne olurdu?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Seçicideki miktarla özetteki miktar farklı kalabilirdi. İki düğmenin de üst bileşendeki aynı değeri sıfırlamasını sağla. Böylece seçici ve özet birlikte güncellenir.

</details>

<a id="lesson-06c"></a>

## 06c · Metin girişi ve tema

Kullanıcı yazdığında `OutlinedTextField` yeni metni `onValueChange` ile bildirir. Üst bileşen adı saklar ve `NameBadge` fonksiyonuna verir. Rozet, renk ve yazı stilini `MaterialTheme` üzerinden alır.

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
<summary>Cevabı ve gerekçesini göster</summary>

`Surface` öğesine dışarıdan verdiğin boşluk renkli yüzeyin dışında kalır. Boşluğu içteki `Text` öğesine verirsen yüzeyin içinde, metnin çevresinde görünür. Adı sildiğinde `ifBlank` sayesinde rozette **Guest** yazar.

</details>

### Bölüm ödevi

Aynı adı iki rozette göster. Temayı ve cihaz yönünü değiştir. İkinci rozete ayrı bir metin alanı açmadan sonuçları tahmin et.

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

Üst bileşendeki `name` değerini iki rozete de ver. Yazarken iki rozet birlikte güncellenmeli. Temayı değiştirdiğinde ad aynı kalmalı. Cihazı döndürüp Activity yeniden oluşturulduğunda `rememberSaveable` adı geri yüklemeli.

</details>

[State and Jetpack Compose](https://developer.android.com/develop/ui/compose/state)

[← Önceki bölüm](02-composition.md) · [İçindekiler](README.md) · [Sonraki bölüm →](04-layout.md)
