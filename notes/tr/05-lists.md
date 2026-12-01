# 05 · Listede öğe kimliği ve istek durumları

[İçindekiler](README.md) · [English](../en/05-lists.md)

Aynı “anahtar” sözcüğü üç farklı soruya karşılık gelir. `items` için “Liste sıralanınca hangi ürün aynı ürün olarak kalır?” diye sor. `remember(key)` için soru “Saklanan sonucu ne zaman yeniden hesaplamalıyım?” olur. `LaunchedEffect(key)` içinse “Çalışan işi ne zaman iptal edip yenisini başlatmalıyım?” diye düşün. Ürün kimliği, aranan metin ve deneme numarası bu üç kullanıma birer örnektir.

`LazyColumn` satırları ihtiyaç oldukça oluşturur. Sıralama değiştiğinde açık kartın aynı ürüne ait kalmasını isteriz. İstek ekranında ise hangi görünümlerin aynı anda mümkün olduğunu düşün. İlk denemede yükleme ekranını hata ekranı izler. Yeniden denediğinde yükleme ekranı tekrar görünür, ardından konular listelenir. Hata ile başarıyı iki ayrı `Boolean` değerde tutarsan ikisinin birden doğru olduğu bir duruma izin vermiş olursun.

<a id="lesson-08a"></a>

## 08a · Listeyi sıraya göre tanımak

`LazyColumn` içinde bir öğeye açıkça anahtar vermezsen Compose, öğeyi listedeki konumuyla tanır. Kartın açık olup olmadığı gibi yerel bilgiler de bu konumla eşleşebilir.

[PositionalList.kt](../../app/src/main/java/dev/lessons/compose/collections/PositionalList.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
items(orderedProducts) { ProductCard(it) }
```

**Cihazda dene** — **Notebook** kartını aç ve **Reverse order** düğmesine bas. Hangi satır açık kaldı? O satırda şimdi hangi ürün var?

**Tahmin et** — Neden şimdi Bag ayrıntısı görünüyor?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Açık olan ilk satırdı. Liste ters çevrilince o sıraya **Bag** geldi. Satır yeni ürünün ayrıntılarını gösteriyor ama açık olma bilgisi ilk sırada kaldı.

</details>

<a id="lesson-08b"></a>

## 08b · Listeyi ürün kimliğiyle tanımak

`items` çağrısındaki `key` her ürün için benzersiz bir kimlik verir. Ürün başka bir sıraya geçse de kimliği aynı kalır. Bu örnekte anahtar olarak ürünün `Int` türündeki kimliği kullanılır.

[KeyedList.kt](../../app/src/main/java/dev/lessons/compose/collections/KeyedList.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
items(orderedProducts, key = { it.id }) { ProductCard(it) }
```

**Cihazda dene** — Notebook kartını açıp sırayı ters çevir. Son satırdaki kimliği 08a ile karşılaştır.

**Tahmin et** — Notebook'un adı düzenlenebilseydi adını key olarak kullanır mıydın?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Ürünün sabit `id` değerini kullan. **Notebook** son sıraya taşındığında da aynı kimliği taşıdığı için açık kalır. Ürünün adı düzenlenebilir, listedeki sırası da değişebilir.

</details>

<a id="lesson-08c"></a>

## 08c · Yükleme, hata ve yeniden deneme

`RequestResult`, isteğin alabileceği durumları tek bir `sealed` türü altında toplar. `when` o anki duruma karşılık gelen içeriği gösterir. Deneme numarası değişince `LaunchedEffect` yeni bir istek başlatır. Bu derste istek cihazda taklit edilir.

[RequestStates.kt](../../app/src/main/java/dev/lessons/compose/collections/RequestStates.kt)

```kotlin
private sealed interface RequestResult {
    data object Loading : RequestResult
    data object Failed : RequestResult
    data class Loaded(val topics: List<String>) : RequestResult
}

@Composable
fun RequestStates() {
    var attempt by remember { mutableIntStateOf(0) }
    var result by remember { mutableStateOf<RequestResult>(RequestResult.Loading) }
    LaunchedEffect(attempt) {
        delay(800)
        result = if (attempt == 0) RequestResult.Failed
                 else RequestResult.Loaded(listOf("Layouts", "State"))
    }
    RequestContent(result) {
        result = RequestResult.Loading
        attempt++
    }
}

@Composable
private fun RequestContent(result: RequestResult, retry: () -> Unit) {
    Column {
        when (result) {
            RequestResult.Loading -> Text("Loading topics…")
            RequestResult.Failed -> {
                Text("Could not load topics")
                Button(onClick = retry) { Text("Retry") }
            }
            is RequestResult.Loaded -> result.topics.forEach { Text(it) }
        }
    }
}
```

**Cihazda dene** — İlk deneme bittiğinde hata mesajını oku. **Retry** düğmesine bas. Önce yükleme mesajı, ardından **Layouts** ve **State** başlıkları görünmeli. Hata ekranını beklemeden görmek için `Failed` durumunu kullanan önizlemeyi aç.

**Tahmin et** — Neden aynı anda hem hata hem başarı metni gösterilmiyor?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

`result` her an tek bir durumu temsil eder. **Retry** düğmesine basınca önce `Loading` atanır, ardından `attempt` artırılır. Yeni deneme tamamlandığında `Loaded` iki konuyu içerir. İlk denemenin hata vermesi bu örneğin bir parçasıdır.

</details>

### Bölüm ödevi

İki ürüne aynı adı, ancak farklı kimlikler ver. Birini açıp sırayı ters çevir. Ardından veri kaynağı boş liste döndüğünde Loaded ekranını tasarla.

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

Kartın açık olup olmadığını benzersiz ürün kimliğiyle ilişkilendir. İstek başarıyla tamamlanmış ama hiç ürün dönmemişse ekranda bunu belirten bir mesaj göster. Yeniden deneme düğmesini hata durumunda göster.

</details>

[Lazy lists and grids](https://developer.android.com/develop/ui/compose/lists)

[← Önceki bölüm](04-layout.md) · [İçindekiler](README.md) · [Sonraki bölüm →](06-workshop.md)
