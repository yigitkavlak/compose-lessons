# 05 · Liste kimliği ve istek durumları

[İçindekiler](README.md) · [English](../en/05-lists.md)

Üç farklı anahtar sorusunu ayır. items(key) sıralamada hangi öğenin aynı kaldığını söyler. remember(key) bu konumdaki hesabın ne zaman yenileneceğini belirler. LaunchedEffect(key) devam eden işin ne zaman yenisiyle değiştirileceğini tanımlar. Bir ürün kimliği ilkine, arama girdisi ikinciye, istek denemesi üçüncüye örnek olabilir.

LazyColumn görünür alan için gereken satırları ihtiyaç oldukça hazırlar. Kart her yeniden sıralamada yerel bilgiyi doğru ürüne taşımalıdır. İstek ekranında asıl sorun kimlikten çok hangi durumların geçerli olduğudur. Loading → Failed → Loading → Loaded yolunu çiz. İki bağımsız Boolean kullansaydın hem hata hem başarı dalını aynı anda açabilirdin.

<a id="lesson-08a"></a>

## 08a · Listeyi sıraya göre tanımak

LazyColumn ihtiyaç duyulan öğeleri oluşturur. Açık bir key verilmediğinde satırdaki yerel açık/kapalı durumu konuma bağlanabilir.

[PositionalList.kt](../../app/src/main/java/dev/lessons/compose/collections/PositionalList.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
items(orderedProducts) { ProductCard(it) }
```

**Cihazda dene** — Notebook'u aç, Reverse order'a bas. Açık kalan konuma ve içindeki ürün adına ayrı ayrı bak.

**Tahmin et** — Neden şimdi Bag ayrıntısı görünüyor?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

İlk konum açıktı. Sıralama değişince Bag bu konuma geldi. Gösterilen kimlik yeni ürünündür, açık bayrağı ise aynı sırada kalmıştır.

</details>

<a id="lesson-08b"></a>

## 08b · Listeyi ürün kimliğiyle tanımak

items içindeki key benzersiz ve sıralama değişse de aynı kalacak bir kimlik üretir. Burada her ürünün Int kimliği vardır.

[KeyedList.kt](../../app/src/main/java/dev/lessons/compose/collections/KeyedList.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
items(orderedProducts, key = { it.id }) { ProductCard(it) }
```

**Cihazda dene** — Notebook'u açıp sırayı ters çevir. Son satırdaki kimliği 08a ile karşılaştır.

**Tahmin et** — Notebook'un adı düzenlenebilseydi adını key olarak kullanır mıydın?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Sabit id kullan. Yeniden sıralamada Notebook son sıraya taşınır ve açık kalır. Değişen ad ya da yeni indeks aynı öğeyi güvenilir biçimde tanımlamaz.

</details>

<a id="lesson-08c"></a>

## 08c · Yükleme, hata ve yeniden deneme

RequestResult olası ekranları tek bir sealed türünde toplar. when her durum için bir görünüm seçer. Deneme sayısı değiştiğinde LaunchedEffect yeni yerel isteği temsil eder.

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

**Cihazda dene** — İlk beklemenin sonunda hatayı gör. Retry'a dokun, Loading üzerinden Layouts ve State konularına geçişi izle. Failed önizlemesini de aç.

**Tahmin et** — Neden aynı anda hem hata hem başarı metni gösterilmiyor?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

result tek bir varyant taşır. Retry önce Loading atar, sonra attempt değerini artırır. Yeni iş tamamlanınca Loaded iki konu taşır. İlk hata bu ders için bilinçli olarak üretilir.

</details>

### Bölüm ödevi

İki ürünün adı aynı ama id'si farklı olsun. Birini açıp sırayı ters çevir. Ardından veri kaynağı boş liste döndüğünde Loaded ekranını tasarla.

<details>
<summary>Çözüm yolu ve kabul ölçütü</summary>

Açık durumu benzersiz id ile eşleştir. Boş Loaded durumunda başarıyla bitmiş isteği açıklayan bir boş mesaj göster. Hata ve yeniden deneme görünümünü gerçekten başarısız olan isteğe ayır.

</details>

[Lazy lists and grids](https://developer.android.com/develop/ui/compose/lists)

[← Önceki bölüm](04-layout.md) · [İçindekiler](README.md) · [Sonraki bölüm →](06-workshop.md)
