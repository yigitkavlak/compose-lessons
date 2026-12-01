# 06 · Atölye, erişilebilirlik ve ekran testi

[İçindekiler](README.md) · [English](../en/06-workshop.md)

Ekranda üç şey değişebilir: aranan metin (`query`), yalnızca favorileri gösterme seçimi (`onlyFavorites`) ve favori ürünlerin kimlikleri (`favoriteIds`). Ürün kataloğu sabit kalır. Bir ürünün görünmesi için adı aramayla eşleşmeli, favori filtresi açıksa ürün ayrıca favorilerde olmalıdır. Hiç sonuç kalmasa bile filtre ekranda kalmalı ki kullanıcı onu kapatabilsin.

Erişilebilirlik servisleri ve arayüz testleri, bir öğenin etiketini, rolünü, durumunu ve desteklediği eylemleri anlam ağacından (*semantics tree*) okur. Bu örnekte `Row.toggleable` satıra onay kutusu rolünü verir ve dokunmayı işler. İçteki `Checkbox` aynı seçimi gösterir. `onCheckedChange = null` olduğu için ayrı bir dokunma eylemi tanımlamaz. Böylece yazıya da kutuya da dokunsan aynı seçim değişir.

[Katalog ödevi ve kabul ölçütleri](../../homework/03-catalog/README.tr.md)

<a id="lesson-09p"></a>

## 09p · Kataloğu kendin kur

Bu dosya alıştırmanın başlangıcıdır. Arama metni, favori kimlikleri ve filtre seçimi bağımsız girdilerdir. Uygulamayı önce kendi çözümünle çalıştır.

[CatalogPractice.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt)

```kotlin
@Composable
fun CatalogPractice() {
    val products = listOf("Notebook", "Pen", "Bag")
    Column {
        products.forEach { name -> Text(name) }
    }
}
```

**Cihazda dene** — PEN ara, Pen'i favoriye ekle, aramayı temizle ve favorileri filtrele. Son favoriyi çıkar. Filtreyi kapat.

**Tahmin et** — Filtreleme sırasında ürünlerin katalogdan silinmediğini nasıl kontrol edersin?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Arama alanı boşken filtreyi kapat. Üç ürün de yeniden görünmeli. Son favoriyi çıkardığında ise sonuç bulunamadığını belirten mesaj görünmeli ve filtre kullanılabilir durumda kalmalı. Bunun için filtre satırını ürün listesini gösteren koşulun dışında tut.

</details>

<a id="lesson-09"></a>

## 09 · Katalog çözümünü incele

`visible`, kaynak katalogdaki ürünlere arama ve favori koşulları uygulanarak hesaplanır. Favoriler ürün kimlikleriyle saklanır. Kullanıcı bir favoriyi değiştirdiğinde `favoriteIds` değişkenine yeni bir dizi atanır. Compose bu atamayı izleyebilir.

[CatalogWorkshop.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt)

```kotlin
var query by rememberSaveable { mutableStateOf("") }
var onlyFavorites by rememberSaveable { mutableStateOf(false) }
var favoriteIds by rememberSaveable { mutableStateOf(intArrayOf()) }
val visible = catalog.filter { it.name.contains(query, ignoreCase = true) &&
        (!onlyFavorites || it.id in favoriteIds) }
```

**Cihazda dene** — Notebook'u favoriye ekle. Filtreyi açıp son favoriyi kaldır. Sonra filtreyi kapatıp küçük harfle pen ara.

**Tahmin et** — Filtrelenmiş liste için ikinci bir mutableState alanına ihtiyaç var mı?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Hayır. Görünen listeyi aranan metinden, filtre seçiminden ve favori kimliklerinden hesaplamak yeterli. Bu girdilerden biri değiştiğinde ayrıca güncel tutman gereken ikinci bir liste olmaz.

</details>

<a id="lesson-09b"></a>

## 09b · Liste ve ayrıntı ekranlarında ortak veri

`ViewModel`, tamamlanan konuları `StateFlow` ile yayımlar. Ekran, yaşam döngüsü uygun durumdayken bu akıştaki değişiklikleri izler. Hangi konunun açık olduğu ise `rememberSaveable` ile ayrı tutulur.

[ReadingList.kt](../../app/src/main/java/dev/lessons/compose/workshop/ReadingList.kt)

```kotlin
class ReadingListViewModel : ViewModel() {
    private val completed = MutableStateFlow<Set<String>>(emptySet())
    val completedTopics = completed.asStateFlow()

    fun toggle(topic: String) {
        completed.update { if (topic in it) it - topic else it + topic }
    }
}
```

**Cihazda dene** — Layouts'u aç, tamamlandı olarak işaretle, cihazı döndür ve sistem geri tuşuyla listeye dön. Özeti kontrol et.

**Tahmin et** — Geri gidince seçimi temizlemek tamamlanma kaydını neden silmez?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

`BackHandler` seçili konuyu `null` yapınca listeye dönersin. Tamamlanan konuları ise Activity’ye bağlı `ViewModel` saklar. Bu yüzden geri dönmek tamamlanma bilgisini silmez. Uygulama süreci sonlanırsa bu bilgiyi geri getirebilmek için ayrıca kaydetmek gerekir.

</details>

### Çözümünü çalıştır ve kontrol et

Bir cihaz veya emülatör bağlıyken aşağıdaki komutları projenin ana klasöründe çalıştır. İlk komut hazır çözümü (09), ikincisi senin çözümünü (09p) aynı testlerle sınar. Başlangıç dosyasında arama ve favoriler henüz uygulanmadığı için ikinci komuttaki testlerin ilk denemede başarısız olması beklenir.

```sh
./gradlew :app:connectedDebugAndroidTest
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.catalogTarget=practice
```

[CatalogWorkshopTest.kt](../../app/src/androidTest/java/dev/lessons/compose/CatalogWorkshopTest.kt)

### Bölüm ödevi

09p'de başla. Ürün bulunamayan sorguyu temizle, son favoriyi çıkar ve filtreyi kapat. Sonra sorgu ve favori seçiliyken cihazı döndür.

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

İki otomatik test, aramayı ve son favori kaldırıldıktan sonraki davranışı denetler. Döndürmeyi ayrıca cihazda dene. Hem arama metni hem de favori seçimi korunmalı. Ardından 09b dersinde hangi ekranın açık olduğunu ve hangi konuların tamamlandığını kimin sakladığını karşılaştır.

</details>

[Testing in Compose](https://developer.android.com/develop/ui/compose/testing)

[← Önceki bölüm](05-lists.md) · [İçindekiler](README.md) · [Sonraki bölüm →](07-runtime.md)
