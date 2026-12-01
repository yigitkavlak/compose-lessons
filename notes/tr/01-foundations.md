# 01 · XML’den ilk Compose ekranına

[İçindekiler](README.md) · [English](../en/01-foundations.md)

Favori düğmesinin iki hâlini kâğıda çiz. Ürün favorilerde değilken yıldız görünmez ve düğmede **Add favorite** yazar. Ürünü favorilere ekleyince yıldız görünür, düğmede **Remove favorite** yazar. XML de başlangıçtaki görünümü bildirimsel olarak tanımlar. İki örnek arasındaki farkı görmek için düğmeye dokunduktan sonra ne olduğuna bak.

Kodu okumak için birkaç Kotlin kuralı yeterli. `fun` bir fonksiyon tanımlar. `name: String`, fonksiyonun metin türünde bir ad aldığını belirtir. `val` ile tanımladığın değişkene yeniden değer atayamazsın, `var` ile tanımladığına atayabilirsin. Bu ayrım tek başına Compose’un değişiklikleri izlemesini sağlamaz. `Text("Hello, $name!")` içindeki `$name` adın değerini metne ekler. `Column { … }` içindeki blok ekrana nelerin yerleşeceğini anlatır. `onClick = { … }` içindeki blok ise düğmeye dokunduğunda çalışır.

[MainActivity.kt](../../app/src/main/java/dev/lessons/compose/MainActivity.kt) · [favorite.xml](../../app/src/main/res/layout/favorite.xml)

<a id="lesson-00"></a>

## 00 · İlk ekranı oku ve değiştir

`@Composable`, bir Kotlin fonksiyonunun Compose içinde çağrılabileceğini belirtir. `FirstScreen` içinde bir `Column` ve onun içinde iki `Text` çağrısı var. İlk çağrının metni üstte, ikincininki altta görünür.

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

**Cihazda dene** — Ada yerine kendi adını yaz. İkinci `Text` çağrısını ilkinin üstüne taşı. Önizlemeyi yenile ve 00 numaralı dersi çalıştır.

**Tahmin et** — İki farklı selam için fonksiyonu kopyalamak gerekir mi?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Fonksiyona `name` parametresini ekle ve adı `Text` içinde kullan. Sonra aynı fonksiyonu bir `Column` içinde iki farklı adla çağır. 02a dersinde selamlama metnini tek yerde değiştirip her iki satırdaki sonucu görebilirsin.

</details>

<a id="lesson-01a"></a>

## 01a · XML ile favori düğmesi

`LayoutInflater`, `favorite.xml` içindeki etiketlerden `View` nesnelerini oluşturur. `AndroidView` bunları Compose ekranında gösterir. Düğmeye dokununca tıklama dinleyicisi yıldızın görünürlüğünü ve düğmenin metnini günceller.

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
<summary>Cevabı ve gerekçesini göster</summary>

Ürünü favorilere ekleyince yıldız görünür ama düğmede hâlâ **Add favorite** yazar. `favorite` doğru değeri almıştır. Yıldızı güncelleyen satır çalışır, düğmenin metni ise eski hâlinde kalır.

</details>

<a id="lesson-01b"></a>

## 01b · Compose ile favori düğmesi

`favorite`, ürünün favorilerde olup olmadığını gösterir. Compose hem yıldızın görünürlüğünü hem de düğmenin metnini bu değere göre belirler. Düğmeye dokunduğunda yalnızca `favorite` değişir.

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

**Cihazda dene** — **Add favorite** düğmesine bas. Düğmenin yeni metnini oku ve bir kez daha bas. Kodda önce `favorite` değerinin değiştiği satırı, ardından yıldızı gösteren `if` koşulunu bul.

**Tahmin et** — `favorite` değeri `false` olduğunda yıldızı gösteren `Text` çağrısına ne olur?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Koşul artık sağlanmadığı için Compose yıldızı gösteren `Text` öğesini kaldırır. Değer yeniden `true` olduğunda aynı dal çalışır ve yıldız geri gelir.

</details>

<a id="lesson-02a"></a>

## 02a · Bir tanım, iki çağrı

Activity, Compose içeriğini `setContent` ile tanımlar. Bu örnekte `Greeting`, göstereceği adı parametre olarak alır. Aynı fonksiyonu farklı adlarla çağırabilirsin.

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
<summary>Cevabı ve gerekçesini göster</summary>

Her iki çağrı da aynı fonksiyon gövdesini kullanır. Selamlama metnini gövdede değiştirirsen iki satır da değişir. Yalnızca ilk çağrıya verdiğin adı değiştirirsen yeni ad ilk satırda görünür.

</details>

<a id="lesson-02b"></a>

## 02b · İçerik ve olay fonksiyonları

`TitledCard` başlığı ve kartın içeriğini yerleştirir. `content` parametresinin türünde `@Composable` bulunduğu için bu bloğun içinde `Text` veya `Button` çağırabilirsin. `onClick` ise kullanıcı düğmeye dokunduğunda çalışır.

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
<summary>Cevabı ve gerekçesini göster</summary>

`onClick` içinde bir durum değerini değiştir. Kartın içerik bloğunda bu değeri oku ve koşul sağlandığında `Text` çağır. Böylece tıklama, hangi içeriğin görüneceğini belirler.

</details>

<a id="lesson-02p"></a>

## 02p · İki teslimat kartı · başlangıç

02p dersini çalıştır ve dört metnin hangi sırayla göründüğünü yaz. `NoticePractice.kt` dosyasında başlık ve içerik alan bir `Notice` fonksiyonu oluştur. İlk kartta **Desk 4**, ikinci kartta **Friday** ve **Bring your ticket** görünsün. Her iki kartın başlığını da `Notice` içinde biçimlendir.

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

Başlığın nerede duracağını ve altında ne kadar boşluk kalacağını kart belirler. Başlığın altında hangi öğelerin görüneceğini ise `Notice` fonksiyonunu çağırırken seçersin.

</details>

<a id="lesson-02s"></a>

## 02s · İki teslimat kartı · çözüm

`NoticeSolution` aynı `Notice` fonksiyonunu iki kez çağırır. Başlık her iki kartta da aynı yerde görünür. `content()` çağrısı ilk kartta bir, ikinci kartta iki metin satırı ekler. İki kartın içeriği aynıysa metni yanlışlıkla ortak fonksiyona yazmış olabilirsin. Yalnızca başlıklar görünüyorsa `content()` çağrısını kontrol et.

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

Yalnızca **Pickup** kartı değişir. İki çağrıda da `Notice` çalışır ama her çağrının içerik bloğu ayrıdır.

</details>

### Bir composable çağrısına hangi işi koymalısın?

`Greeting("Ada")` aynı girdiyle yeniden çalıştığında aynı selamı tarif edebilmelidir. Compose bir çağrıyı atlayabilir veya başladığı bir yeniden hesaplamayı bırakabilir. Fonksiyonun kaç kez çalıştığını “kullanıcı kaç kez tıkladı?” sorusunun cevabı olarak kullanamazsın. Denemek için 02b’deki düğmeye bir kez dokun. `onClick` tek bir kullanıcı eylemini işler. Yeni sayıyı gösteren `Text` ise içerik her değerlendirildiğinde güncel değeri okur. Ekranın dışındaki bir nesneyi güncellemen gerekiyorsa [olay ve yan etki örneklerine](07-runtime.md#lesson-10c2) geç.

01a’daki `AndroidView` içinde `factory` bir View oluşturur. İki özelliği de tıklama dinleyicisi güncellediği için bu örnek bütün değişiklikleri View tarafında işler. Aynı View bir üst Compose bileşeninden gelen değeri de gösterecekse `update` bloğunda o değeri oku ve View özelliğine ata. Böylece kullanıcı tıklamadan da örneğin dışarıdan gelen bir başlık değişikliği ekrana yansır. [AndroidView ile birlikte kullanım](https://developer.android.com/develop/ui/compose/migrate/interoperability-apis/views-in-compose)

### Bölüm ödevi

Favori düğmesinin altına her iki durumda da görünen bir açıklama ekle. İlk dokunuştan önce, ilk dokunuştan sonra ve ikinci dokunuştan sonra açıklamada ne yazacağını belirt.

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

Açıklamayı da `favorite` değerine göre seç. İlk dokunuşta açıklama ve yıldız birlikte değişmeli, ikinci dokunuşta ikisi de başlangıçtaki hâline dönmeli. Bunun için ikinci bir değişken gerekmez.

</details>

[Composable lifecycle](https://developer.android.com/develop/ui/compose/lifecycle)

[İçindekiler](README.md) · [Sonraki bölüm →](02-composition.md)
