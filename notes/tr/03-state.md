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

<a id="lesson-06d"></a>

## 06d · Gözlemlenebilir liste

Bu örnekte üye sayısı ve adlar aynı listeden okunur. mutableStateListOf ile oluşturulan liste, öğe ekleme ve silme işlemlerini Compose’a bildirir.

[ObservableList.kt](../../app/src/main/java/dev/lessons/compose/state/ObservableList.kt) · [06d ▶](../../.run/06d-ObservableList.run.xml)

```kotlin
@Composable
fun ObservableList() {
    val names = remember { mutableStateListOf("Ada") }
    Column {
        // size ve joinToString listeyi okur. Ekleme ve silmeler bu okumaları etkiler.
        Text("Members: ${names.size}")
        Text(names.joinToString())
        Button(onClick = { names.add("Guest ${names.size}") }) { Text("Add member") }
        Button(enabled = names.size > 1, onClick = { names.removeAt(names.lastIndex) }) {
            Text("Remove last")
        }
    }
}
```

**Cihazda dene** — İki üye ekle ve son üyeyi çıkar. Her dokunuştan sonra hem sayıyı hem de ekranda kalan adları kontrol et.

**Tahmin et** — Sıradan bir MutableList nesnesini remember ile saklasan add çağrısı ekranı günceller miydi?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Liste yeni üyeyi saklar ama Compose’a değişiklik bildirmez. Öğeleri aynı liste üzerinde değiştireceksen gözlemlenebilir bir liste kullanabilirsin. Başka bir seçenek de değiştirilemeyen bir listeyi durum olarak tutup her düzenlemede yeni liste atamaktır. Bu deneyde üye sayısı sırasıyla 1, 2, 3 ve 2 olur.

</details>

İki liste türünü karşılaştırmak için geçici olarak mutableStateListOf yerine mutableListOf yazıp dersi yeniden başlat. Sonraki bir yeniden çalıştırmada yeni üye görünebilir. Ayrıca gözlemlenebilir liste kullanmak, öğenin içindeki sıradan bir alanı izlenebilir hâle getirmez. Bir veri sınıfındaki alan değiştiğinde güncel kopyayı aynı sıraya atayabilirsin.

<a id="lesson-06e"></a>

## 06e · Özel bir türü geri yüklemek

Bu ekranda sayfa numarası ve işaret bilgisi bir Bookmark nesnesinde tutulur. listSaver, nesnenin hangi değerlerle kaydedileceğini ve bu değerlerden nasıl yeniden oluşturulacağını tanımlar.

[SavedBookmark.kt](../../app/src/main/java/dev/lessons/compose/state/SavedBookmark.kt) · [06e ▶](../../.run/06e-SavedBookmark.run.xml)

```kotlin
private data class Bookmark(val page: Int, val marked: Boolean)

private val bookmarkSaver = listSaver<Bookmark, Any>(
    save = { listOf(it.page, it.marked) },
    restore = { Bookmark(it[0] as Int, it[1] as Boolean) }
)

@Preview(showBackground = true)
@Composable
fun SavedBookmark() {
    // Android iki küçük değeri saklar. Saver geri yükleme sırasında Bookmark nesnesini kurar.
    var bookmark by rememberSaveable(stateSaver = bookmarkSaver) {
        mutableStateOf(Bookmark(1, false))
    }
    Column {
        Text("Page: ${bookmark.page}")
        Text(if (bookmark.marked) "Marked" else "Unmarked")
        Button(onClick = { bookmark = bookmark.copy(page = bookmark.page + 1) }) { Text("Next page") }
        Button(onClick = { bookmark = bookmark.copy(marked = !bookmark.marked) }) { Text("Toggle mark") }
    }
}
```

**Cihazda dene** — Üçüncü sayfaya ilerle, sayfayı işaretle ve cihazı döndür. Activity yeniden oluşturulunca iki etiketi de kontrol et.

**Tahmin et** — Aynı yer imini geri yüklemek için hangi iki bilgiyi kaydetmek yeterli?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Sayfa numarasını ve sayfanın işaretli olup olmadığını saklamak yeterli. restore bu iki değerden yeni bir Bookmark oluşturur. Döndürdükten sonra Page: 3 ve Marked görünmeli.

</details>

Kaydedilen gösterimi küçük tut. save ile restore alanların sırası ve türü konusunda birbiriyle uyumlu olmalı. Dersi katalogdan tekrar açınca yeni bir örnek başlar. Buradaki amaç Android ekranı yeniden oluşturduğunda okuma yerini korumaktır. Kullanıcının kalıcı yer imleri için ayrı bir depolama gerekir.

<a id="lesson-06f"></a>

## 06f · Alt bileşenlere ortak değer sağlamak

İki etiket de aynı fonksiyonu çağırır. Yalnızca ikinci etiket bir CompositionLocalProvider içinde yer alır.

[LocalReadingStyle.kt](../../app/src/main/java/dev/lessons/compose/state/LocalReadingStyle.kt) · [06f ▶](../../.run/06f-LocalReadingStyle.run.xml)

```kotlin
private val LocalReadingMode = compositionLocalOf { "Standard" }

@Preview(showBackground = true)
@Composable
fun LocalReadingStyle() {
    var large by remember { mutableStateOf(false) }
    Column {
        ReadingModeLabel("Outside")
        CompositionLocalProvider(LocalReadingMode provides if (large) "Large" else "Compact") {
            ReadingModeLabel("Inside")
        }
        Button(onClick = { large = !large }) { Text("Change inner mode") }
    }
}

@Composable
private fun ReadingModeLabel(location: String) {
    // current en yakın sağlayıcının değerini okur. Sağlayıcı yoksa varsayılan değer kullanılır.
    Text("$location: ${LocalReadingMode.current}")
}
```

**Cihazda dene** — Outside ve Inside etiketlerini oku. İçteki okuma modunu iki kez değiştir.

**Tahmin et** — Dıştaki etiket neden Standard göstermeye devam eder?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

current, çağrıyı çevreleyen en yakın sağlayıcının değerini okur. Dışta sağlayıcı olmadığı için Standard kullanılır. İçteki değer Compact ile Large arasında değişir.

</details>

MaterialTheme de alt bileşenlere renk ve yazı stili gibi ortak değerleri bu yolla sunar. Bir alt ağaçta pek çok bileşen aynı bağlama ihtiyaç duyuyorsa bu yaklaşım işe yarar. Belirli bir ekran değerini düzenleyen bileşende ise değeri ve değişiklik isteğini parametrelerle iletmek, verinin nereden geldiğini görmeyi kolaylaştırır. Deneyde etkin modun kapsamını göstermek için modun adı yazıyla belirtilir.

<a id="lesson-06g"></a>

## 06g · Anahtar değiştiğinde taslağı sıfırlamak

Sayaç tek bir çağrı yerinde saklanır. remember çağrısına anahtar olarak seçili konu verilir.

[KeyedDraft.kt](../../app/src/main/java/dev/lessons/compose/state/KeyedDraft.kt) · [06g ▶](../../.run/06g-KeyedDraft.run.xml)

```kotlin
@Composable
fun KeyedDraft() {
    var topic by remember { mutableStateOf("State") }
    // Anahtar değişince bu konumdaki önceki değer bırakılır ve sayaç yeniden oluşturulur.
    var edits by remember(topic) { mutableIntStateOf(0) }
    Column {
        Text("Topic: $topic")
        Text("Draft edits: $edits")
        Button(onClick = { edits++ }) { Text("Edit draft") }
        Button(onClick = { topic = if (topic == "State") "Layout" else "State" }) { Text("Switch topic") }
    }
}
```

**Cihazda dene** — İki düzenleme yap. Konuyu değiştir ve yeni bir düzenleme yapmadan ilk konuya dön.

**Tahmin et** — İlk konuya dönünce önceki iki düzenleme geri gelir mi?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Hayır. Anahtar değişince Compose o konumda sakladığı değeri bırakıp başlangıç değerini yeniden hesaplar. Bu yüzden her iki geçişte de sıfır görürsün.

</details>

Anahtarı kaldırıp deneyi tekrarla. Çağrı yerinde kaldığı sürece iki konu da artık aynı sayacı kullanır. Her konu için ayrı taslak saklamak istiyorsan taslakları konu kimliğine göre tutan bir veri yapısı gerekir. remember anahtarı tek başına bütün eski değerleri saklamaz.

### Durum yazmak her zaman yeniden çalıştırır mı?

05a dersindeki gözlemlenebilir sayıyı artıran satırı geçici olarak aynı değeri atayacak biçimde değiştir. Etikette ne görmeyi beklersin? Varsayılan eşitlik ilkesini kullanan `mutableStateOf`, yeni değer eskisine eşitse bunu bir değişiklik olarak bildirmez. Ayrıca bir değer değişse bile hangi işin gerektiğini **okumanın yeri** belirler. 05 dersinde okuma metni oluştururken, 07a’daki renk örneğinde ise çizim sırasında gerçekleşir.

Durumu nereye koyacağına karar verirken önce onu okuyanları ve değiştirenleri bul. Ardından şu ayrımı yap: Yalnızca aynı çağrı yerinde mi korunmalı (`remember`)? Ekran yeniden oluşturulunca geri mi gelmeli (`rememberSaveable`)? Liste ve ayrıntı ekranları aynı iş verisini mi kullanıyor (09b’deki `ViewModel`)? Kullanıcının daha sonra yeniden açtığında bulması gereken kayıtlar için kalıcı depolama gerekir. [Durum ve Compose](https://developer.android.com/develop/ui/compose/state)

### Bölüm ödevi

Aynı adı iki rozette göster. Temayı ve cihaz yönünü değiştir. İkinci rozete ayrı bir metin alanı açmadan sonuçları tahmin et.

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

Üst bileşendeki `name` değerini iki rozete de ver. Yazarken iki rozet birlikte güncellenmeli. Temayı değiştirdiğinde ad aynı kalmalı. Cihazı döndürüp Activity yeniden oluşturulduğunda `rememberSaveable` adı geri yüklemeli.

</details>

[State and Jetpack Compose](https://developer.android.com/develop/ui/compose/state)

[← Önceki bölüm](02-composition.md) · [İçindekiler](README.md) · [Sonraki bölüm →](04-layout.md)
