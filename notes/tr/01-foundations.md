# 01 · XML'den ilk composable'a

[İçindekiler](README.md) · [English](../en/01-foundations.md)

Bir favori düğmesiyle başla. Olası iki ekranı kâğıda çiz. Favori değilken yıldız yok ve düğme “Add favorite” diyor. Favoriyken yıldız var ve düğme “Remove favorite” diyor. XML de başlangıç görünümünü bildirimsel tarif eder. Bu dersteki fark, kullanıcı dokunduktan sonra doğrudan View özelliklerini değiştirmek ile ekranı güncel veriden tarif etmek arasında.

Kotlin okuma anahtarı: fun bir fonksiyon tanımlar, name: String metin türünde parametredir. val yeniden atanamaz, var atanabilir. Bunların hiçbiri tek başına gözlem eklemez. Text("Hello, $name!") içindeki dolar işareti adı metne yerleştirir. Column { … } gövdesi çocukları tarif eder. Button(onClick = { … }) içindeki lambda ise ancak dokununca çalışır.

[MainActivity.kt](../../app/src/main/java/dev/lessons/compose/MainActivity.kt) · [favorite.xml](../../app/src/main/res/layout/favorite.xml)

<a id="lesson-00"></a>

## 00 · İlk ekranı oku ve değiştir

Bir composable, Compose bağlamında çağrılabilen bir Kotlin fonksiyonudur. FirstScreen bir Column içinde iki Text çağırır. Kotlin satırlarının sırası burada ekrandaki dikey sıraya dönüşür.

[FirstScreen.kt](../../app/src/main/java/dev/lessons/compose/foundations/FirstScreen.kt)

```kotlin
@Composable
fun FirstScreen() {
    val name = "Ada"
    Column {
        Text("Hello, $name!")
        Text("My first Compose screen")
    }
}
```

**Cihazda dene** — Ada yerine kendi adını yaz. İkinci Text'i birinci satırın üstüne taşı. Önizlemeyi yenile ve 00'ı çalıştır.

**Tahmin et** — İki farklı selam için fonksiyonu kopyalamak gerekir mi?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Bir name parametresi alıp Text içinde kullan. Column içinde fonksiyonu iki farklı adla çağır. İki çağrının da aynı düzen değişikliğini aldığını 02a'da gözle.

</details>

<a id="lesson-01a"></a>

## 01a · XML ile favori düğmesi

LayoutInflater, favorite.xml içindeki etiketlerden View nesneleri oluşturur. AndroidView, bu küçük View ağacını dersin Compose ekranına yerleştirir. Dinleyici, bulduğu nesnelerin özelliklerini sonradan değiştirir.

[XmlFavorite.kt](../../app/src/main/java/dev/lessons/compose/foundations/XmlFavorite.kt)

```kotlin
@Composable
fun XmlFavorite() {
    AndroidView(factory = { context ->
        val root = android.widget.FrameLayout(context)
        android.view.LayoutInflater.from(context).inflate(R.layout.favorite, root, true)
        val star = root.findViewById<android.widget.TextView>(R.id.star)
        val button = root.findViewById<android.widget.Button>(R.id.toggle)
        var favorite = false
        button.setOnClickListener {
            favorite = !favorite
            star.visibility = if (favorite) android.view.View.VISIBLE else android.view.View.GONE
            button.text = if (favorite) "Remove favorite" else "Add favorite"
        }
        root
    })
}
```

**Cihazda dene** — İki kez dokun. Dinleyicide yalnızca button.text atamasını geçici olarak kaldırıp tekrar dene.

**Tahmin et** — Etiket güncellemesini kaldırırsan hangi iki bilgi çelişir?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

İlk dokunuşta yıldız görünür ama düğme hâlâ Add favorite der. Boolean doğru değişmiştir. Görsel durumun yazıldığı iki yoldan birini eksiltmiş oldun.

</details>

<a id="lesson-01b"></a>

## 01b · Aynı davranışı durumdan çiz

favorite tek bir soruyu yanıtlar. Ürün favori mi? Yıldızın ekranda bulunması da düğme metni de bu cevaptan hesaplanır. Tıklama kodunda güncellenecek iki View araman gerekmez.

[ComposeFavorite.kt](../../app/src/main/java/dev/lessons/compose/foundations/ComposeFavorite.kt)

```kotlin
@Composable
fun ComposeFavorite() {
    var favorite by remember { mutableStateOf(false) }
    Column {
        if (favorite) Text("★")
        Button(onClick = { favorite = !favorite }) {
            Text(if (favorite) "Remove favorite" else "Add favorite")
        }
    }
}
```

**Cihazda dene** — Add favorite ve Remove favorite düğmelerine sırayla dokun. Tıklama ile yıldızı ekleyen if arasındaki veri akışını takip et.

**Tahmin et** — false olunca yıldızın çağrısına ne olur?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Koşullu Text composition'dan çıkar. true olunca aynı dal yeniden eklenir. Düğmenin tıklama fonksiyonu yalnızca girdiyi değiştirmiştir.

</details>

<a id="lesson-02a"></a>

## 02a · Bir tanım, iki çağrı

setContent, Activity'nin Compose içeriği için giriş noktasıdır. Greeting adını parametreden alır. Her çağrı yerinde farklı bir argüman kullanılabilir.

[Greetings.kt](../../app/src/main/java/dev/lessons/compose/foundations/Greetings.kt)

```kotlin
@Composable
fun Greetings() {
    Column {
        Greeting("Ada")
        Greeting("Can")
    }
}

@Composable
private fun Greeting(name: String) {
    Text("Hello $name")
}
```

**Cihazda dene** — Sadece ilk çağrının adını değiştir. Sonra Greeting içindeki selamlama metnini değiştirip iki satırı karşılaştır.

**Tahmin et** — Hangi düzenleme iki satırı birden etkiler?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Fonksiyonun gövdesi ortaktır, dolayısıyla metin şablonunu orada değiştirince iki selam da değişir. Argüman düzenlemesi yalnızca o çağrıyı etkiler.

</details>

<a id="lesson-02b"></a>

## 02b · İçerik ve olay fonksiyonları

TitledCard başlığı ve içeriği yerleştirir. content parametresinin türündeki @Composable, içine Text ya da Button çağrısı koyabilmeni sağlar. onClick bir girdiyi daha sonra işleyecek normal fonksiyondur.

[ContentLambdas.kt](../../app/src/main/java/dev/lessons/compose/foundations/ContentLambdas.kt)

```kotlin
@Composable
fun ContentLambdas() {
    var quantity by remember { mutableIntStateOf(0) }
    Column {
        TitledCard("Reading list") { Text("Compose Internals") }
        TitledCard("Counter") {
            Button(onClick = { quantity++ }) { Text("Increment · $quantity") }
        }
    }
}

@Composable
private fun TitledCard(title: String, content: @Composable () -> Unit) {
    Card {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            content()
        }
    }
}
```

**Cihazda dene** — İlk kartın içeriğini değiştir, ikinci karttaki sayacı artır. TitledCard içinde content() satırını başlığın üstüne taşı.

**Tahmin et** — onClick içinde yeni bir Text göstermek isteseydin ne yapardın?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Olayda bir durum değerini değiştir. Kartın içerik bloğunda o değeri okuyup Text'i koşullu çağır. Böylece düğmeye dokunma zamanı ile içeriğin tarif edildiği zaman ayrılır.

</details>

<a id="lesson-02p"></a>

## 02p · İki teslimat kartı · başlangıç

02p'yi çalıştır ve dört metnin sırasını kaydet. NoticePractice.kt içinde başlık ve içerik alan bir Notice oluştur. İlk çağrıda Desk 4, ikinci çağrıda Friday ve Bring your ticket göster. Başlık düzenini yalnızca Notice içinde belirle.

[NoticePractice.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticePractice.kt) · [Ödev ve kabul ölçütleri](../../homework/01-notices/README.tr.md)

```kotlin
@Composable
fun NoticePractice() {

    Column {
        Text("Pickup")
        Text("Desk 4")
        Text("Delivery")
        Text("Friday")
    }
}
```

**Ortak kartın hangi kısımları sabit kalmalı?**

<details>
<summary>Cevabı aç</summary>

Başlık ile içerik arasındaki yerleşimi kart belirler. Gövdedeki çocukları çağıran verir.

</details>

<a id="lesson-02s"></a>

## 02s · İki teslimat kartı · çözüm

NoticeSolution iki ayrı Notice çağırır. Ortak Card ve Column başlığın konumunu belirler. content() ilk çağrıda bir Text, ikinci çağrıda iki Text ekler. Eğer iki kartta da aynı gövde görünüyorsa gövdeyi ortak fonksiyonda sabit yazıp yazmadığını kontrol et. Sadece başlıklar görünüyorsa içerik parametresini tanımlamış ama çağırmamış olabilirsin.

[NoticeSolution.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticeSolution.kt) · [Çözümlü örnek ve ekran görüntüsü](../../homework/01-notices/solution.tr.md)

```kotlin
@Composable
fun NoticeSolution() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Notice("Pickup") { Text("Desk 4") }
        Notice("Delivery") {
            Text("Friday")
            Text("Bring your ticket")
        }
    }
}

@Composable
private fun Notice(title: String, content: @Composable () -> Unit) {
    Card {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)

            content()
        }
    }
}
```

**Pickup gövdesine bir Text daha eklersen hangi kart değişir?**

<details>
<summary>Cevabı aç</summary>

Yalnızca Pickup. İki çağrı aynı Notice fonksiyonuna farklı içerik lambdaları geçirir.

</details>

### Bölüm ödevi

Kendi örneğin: Favori düğmesinin altına iki durumda da görünen bir açıklama ekle. İlk dokunuştan önce, sonra ve ikinci dokunuştan sonra üç görünümü yaz.

<details>
<summary>Çözüm yolu ve kabul ölçütü</summary>

Aynı favorite değerinden açıklama metnini seç. Üç gözlem başlangıç → favori → başlangıç olmalı. Yeni bir Boolean eklemediğini ve açıklama ile yıldızın ters düşemediğini kontrol et.

</details>

[Composable lifecycle](https://developer.android.com/develop/ui/compose/lifecycle)

[İçindekiler](README.md) · [Sonraki bölüm →](02-composition.md)
