# 06 · Atölye, erişilebilirlik ve ekran testi

[İçindekiler](README.md) · [English](../en/06-workshop.md)

Önce değişebilen girdileri yaz: query, onlyFavorites, favoriteIds. Kaynak ürün listesi sabittir. Her ürün için ad eşleşmeli ve filtre açıksa kimliği favorilerde olmalı. Boş sonuç da geçerli bir sonuçtur. Kontrolleri yalnızca sonuç varken üretmek kullanıcının filtreden geri çıkmasını engeller.

Semantics ağacı bir denetimin etiketini, rolünü, durumunu ve eylemini erişilebilirlik servislerine ve UI testlerine sunar. Örnekte Row.toggleable rolü ve tıklamayı üstlenir. İçteki Checkbox aynı değeri çizer ve onCheckedChange = null alır. Böylece etiket ve kutu tek denetim olarak kullanılabilir. Ekran testinde kullanıcının gördüğü sonuca ve filtreden çıkabilmesine bak.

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

**Tahmin et** — Öğelerin kaynaktan silinmediğini nasıl ispatlarsın?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Boş sorguyla filtre kapandığında üç ürün de dönmeli. Son favori kaldırılınca boş durum görünmeli ve filtre hâlâ kullanılabilmeli. Kontrolleri listenin dolu olma koşulunun dışında tut.

</details>

<a id="lesson-09"></a>

## 09 · Katalog çözümünü incele

visible kaynak kataloğa iki koşul uygulayarak hesaplanır. Favoriler ürün kimlikleridir. Yeni dizi atamak gözlenebilen bir state yazımı üretir.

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
<summary>Cevabı ve gerekçeyi aç</summary>

Hayır. Bir ürünün adı sorguyu karşılamalı, filtre açıksa kimliği de favorilerde olmalı. Bu ifadeyi yeniden hesaplamak, üç girdiden biri değiştiğinde eski sonuç gösterme riskini ortadan kaldırır.

</details>

<a id="lesson-09b"></a>

## 09b · Liste ve detay arasında ortak veri

ViewModel tamamlanan konuları StateFlow ile yayımlar. UI akışı yaşam döngüsüne duyarlı toplar. Seçilen konu ise hangi ekranın açık olduğunu belirleyen küçük bir saveable değerdir.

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
<summary>Cevabı ve gerekçeyi aç</summary>

Seçim ve tamamlama farklı sahiplerde yaşar. BackHandler seçimi null yapar. Activity kapsamlı ViewModel tamamlama kümesini korur. Yeni süreçte geri getirmek için ayrıca saklama gerekir.

</details>

### Çözümünü çalıştır ve kontrol et

Bir cihaz bağlıyken proje kökünden çalıştır. İlk komut 09 referans çözümünü sınar. İkinci komut aynı davranışları kendi 09p çözümünde arar. Başlangıç dosyasındaki denetimler henüz yazılmadığı için ikinci komuttaki testlerin önce başarısız olması beklenir.

```sh
./gradlew :app:connectedDebugAndroidTest
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.catalogTarget=practice
```

[CatalogWorkshopTest.kt](../../app/src/androidTest/java/dev/lessons/compose/CatalogWorkshopTest.kt)

### Bölüm ödevi

09p'de başla. Ürün bulunamayan sorguyu temizle, son favoriyi çıkar ve filtreyi kapat. Sonra sorgu ve favori seçiliyken cihazı döndür.

<details>
<summary>Çözüm yolu ve kabul ölçütü</summary>

Otomatik iki senaryo arama ve son favoriyi kapsar. Döndürmeyi ayrıca doğrula: sorgu ve favori korunmalı. Ekran gösterimini seçime bağlayan 09b ile iş verisinin sahibini karşılaştır.

</details>

[Testing in Compose](https://developer.android.com/develop/ui/compose/testing)

[← Önceki bölüm](05-lists.md) · [İçindekiler](README.md) · [Sonraki bölüm →](07-runtime.md)
