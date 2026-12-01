# 04 · Öğeler nasıl ölçülür, yerleştirilir ve çizilir?

[İçindekiler](README.md) · [English](../en/04-layout.md)

Bir profil satırını tasarlarken önce hangi bileşenin hangisini içerdiğini çiz. Üst bileşen, her alt öğeye alabileceği en küçük ve en büyük genişlik ile yüksekliği bildirir. Alt öğe bu sınırlar içinde ölçülür. Üst bileşen de kendi boyutunu belirler ve alt öğeyi yerleştirir. Tasarımda yoğunluktan bağımsız birim (`dp`) kullanılır. Özel ölçüm kodunda boyutlar piksel cinsindendir.

`Arrangement` ana eksende öğeler arasındaki boşluğu düzenler. `Alignment` öğelerin nasıl hizalanacağını belirler. `Box` içinde öğeler üst üste durabilir. Görünüşleri aynı olan iki düğmenin dokunma alanları farklı olabilir. Nedenini anlamak için `clickable` ile `padding` sırasına bak.

<a id="lesson-07a"></a>

## 07a · Bir karenin aşamaları

Compose önce hangi öğelerin görüneceğini belirler (*composition*). Ardından onları ölçer ve yerleştirir (*layout*), son olarak da pikselleri çizer (*draw*). Bir durum değeri değiştiğinde hangi işin tekrarlanacağı, o değerin hangi aşamada okunduğuna bağlıdır.

[FramePhases.kt](../../app/src/main/java/dev/lessons/compose/layout/FramePhases.kt)

```kotlin
@Composable
fun FramePhases() {
    var showText by remember { mutableStateOf(true) }
    var isLarge by remember { mutableStateOf(false) }
    val isDark = remember { mutableStateOf(false) }
    Column {
        Box(Modifier.size(if (isLarge) 145.dp else 96.dp).drawBehind {
            drawRect(if (isDark.value) Color.DarkGray else Color.LightGray)
        }, contentAlignment = Alignment.Center) {
            if (showText) Text("Box", color = Color.Blue)
        }
        TextButton(onClick = { showText = !showText }) { Text("Content") }
        TextButton(onClick = { isLarge = !isLarge }) { Text("Size") }
        TextButton(onClick = { isDark.value = !isDark.value }) { Text("Color") }
    }
}
```

**Cihazda dene** — Content, Size ve Color düğmelerini tek tek dene. drawBehind içindeki okumayı bul.

**Tahmin et** — Yalnızca renk değişirken kutunun ölçüsünü tekrar bulmak gerekir mi?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Bu örnekte `drawBehind` rengi çizim sırasında okur. Rengi değiştirmek için kutuyu yeniden ölçmek gerekmez. Boyut ise `size` çağrısına verilirken okunur. Boyutu değiştirirsen kutunun yeniden ölçülmesi gerekebilir.

</details>

<a id="lesson-07b"></a>

## 07b · Row, Column ve Box ile profil

`Row` profil resmini ve metin grubunu yan yana dizer. `Column` adı ve görevi alt alta yerleştirir. `Box` ise rozeti profil resminin üzerine yerleştirmeyi sağlar.

[ProfileLayout.kt](../../app/src/main/java/dev/lessons/compose/layout/ProfileLayout.kt)

```kotlin
@Composable
fun ProfileLayout() {
    var atEnd by remember { mutableStateOf(true) }
    Column {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.size(64.dp).background(Color(0xffd6eee5))) {
                Text("AK", Modifier.align(Alignment.Center))
                Text("●", Modifier.align(if (atEnd) Alignment.BottomEnd else Alignment.TopStart))
            }
            Column { Text("Ada Kaya"); Text("Android developer") }
        }
        TextButton(onClick = { atEnd = !atEnd }) { Text("Move badge") }
    }
}
```

**Cihazda dene** — Rozeti taşı. Profil resmiyle metnin konumu da değişiyor mu? `Row`, `Column` ve `Box` öğelerinin hangilerinin iç içe olduğunu çiz.

**Tahmin et** — Rozetin hizasını neden dıştaki Row içinde belirleyemiyoruz?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

`BoxScope.align`, rozeti kutunun içindeki iki eksende hizalar. Dıştaki `Row` ise profil resmini yanındaki metne göre hizalar. Rozeti resmin içinde taşımak için hizalamayı `Box` içindeki rozete vermelisin.

</details>

<a id="lesson-07c"></a>

## 07c · Modifier sırası ve dokunma alanı

`Modifier` zincirini dıştan içe doğru oku. Önce `clickable` gelirse `padding` ile eklenen boşluk da dokunma alanına girer. Önce `padding` gelirse bu boşluk dokunma alanının dışında kalır.

[TouchTargets.kt](../../app/src/main/java/dev/lessons/compose/layout/TouchTargets.kt)

```kotlin
@Composable
fun TouchTargets() {
    var firstCount by remember { mutableIntStateOf(0) }
    var secondCount by remember { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("First · $firstCount", Modifier.background(Color(0xffd6eee5))
            .clickable { firstCount++ }.padding(24.dp).sizeIn(minWidth = 112.dp, minHeight = 48.dp))
        Text("Second · $secondCount", Modifier.background(Color(0xffd6eee5))
            .padding(24.dp).clickable { secondCount++ }.sizeIn(minWidth = 112.dp, minHeight = 48.dp))
    }
}
```

**Cihazda dene** — Her iki örnekte merkez ve renkli dış kenara ayrı ayrı dokun, sayaçları karşılaştır.

**Tahmin et** — Merkez her iki örnekte de çalışırken dış kenarda ne olur?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Renkli dış kenara dokunduğunda yalnızca ilk sayaç artar. Örnekte içteki dokunma alanı en az 48 dp yüksekliğindedir. Böylece küçük dokunma alanlarının otomatik olarak genişletilmesi iki örnek arasındaki farkı gizlemez.

</details>

<a id="lesson-07d"></a>

## 07d · Dar bir satırda genişliği paylaştırmak

`Row` önce ağırlık verilmemiş öğeleri ölçer. İkinci satırda önce fiyata yer ayrılır, başlık kalan genişliği alır. `maxLines` başlığı tek satırla sınırlar. `TextOverflow.Ellipsis` sığmayan metnin sonuna üç nokta koyar.

[WeightedWidth.kt](../../app/src/main/java/dev/lessons/compose/layout/WeightedWidth.kt)

```kotlin
@Composable
fun WeightedWidth() {
    val name = "Large unlined notebook for design sketches and drawings"
    Column(Modifier.widthIn(max = 260.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Natural width")
        Row { Text(name, maxLines = 1); Text("₺180") }
        Text("Remaining width")
        Row(Modifier.fillMaxWidth()) {
            Text(name, Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text("₺180")
        }
    }
}
```

**Cihazda dene** — Önizlemeyi daraltıp yazı boyutunu büyüt. Her iki satırda da fiyat okunabiliyor mu? Uzun başlığın nasıl kısaldığına bak.

**Tahmin et** — Sadece maxLines = 1 vermek neden fiyat için yer ayırmaz?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

`maxLines` yalnızca satır sayısını sınırlar. Fiyata yer açmak için başlığa `weight(1f)` verilir. Böylece `Row` önce fiyatı ölçer, kalan genişliği başlığa ayırır.

</details>

<a id="lesson-07e"></a>

## 07e · Verilen genişliğe göre yerleşim

BoxWithConstraints, bu kutuya üst bileşenin verdiği boyut sınırlarını sunar. Örnekte 180 dp eşiği, içeriğin satır mı sütun mu olacağını belirler.

[AvailableWidth.kt](../../app/src/main/java/dev/lessons/compose/layout/AvailableWidth.kt) · [07e ▶](../../.run/07e-AvailableWidth.run.xml)

```kotlin
@Composable
fun AvailableWidth() {
    var wide by remember { mutableStateOf(false) }
    Column {
        Button(onClick = { wide = !wide }) { Text("Toggle available width") }
        BoxWithConstraints(Modifier.width(if (wide) 240.dp else 140.dp)) {
            // maxWidth ekranın genişliği değil, üst bileşenin bu alana verdiği üst sınırdır.
            if (maxWidth >= 180.dp) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Summary")
                    Text("Wide")
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Summary")
                    Text("Compact")
                }
            }
        }
    }
}
```

**Cihazda dene** — 320 dp genişliğinde bir önizlemede kutuyu 140 ve 240 dp arasında değiştir. İki etiketin birbirine göre konumuna bak.

**Tahmin et** — Telefon dik konumda kalırken yerleşim değişebilir mi?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Evet. Dar kutuda etiketler alt alta, geniş kutuda aynı satırda görünür. Üst bileşen 180 dp’den daha az yer veriyorsa iki ayarda da dar yerleşim kullanılır.

</details>

Koşul maxWidth değerini dp cinsinden okur. SpaceBetween satırdaki boşluğu iki etiket arasına dağıtır. spacedBy ise sütunda sabit bir dikey aralık bırakır. 07b dersinde hizalama, var olan kutu içindeki rozeti taşır. Burada ise bileşene gerçekten verilen alana göre yerleşimin kendisi değişir. Aynı kural bir panel içine yerleştirilen bileşen için de geçerlidir.

<a id="lesson-07f"></a>

## 07f · Boyut sınırlarının zincirde ilerleyişi

Art arda iki size çağrısı, kare için farklı boyutlar ister. Dıştaki çağrı içtekinin alacağı sınırları belirler.

[SizeConstraints.kt](../../app/src/main/java/dev/lessons/compose/layout/SizeConstraints.kt) · [07f ▶](../../.run/07f-SizeConstraints.run.xml)

```kotlin
@Composable
fun SizeConstraints() {
    var smallFirst by remember { mutableStateOf(false) }
    val outer = if (smallFirst) 48.dp else 96.dp
    val inner = if (smallFirst) 96.dp else 48.dp
    Column {
        Text("Outer: ${outer.value.toInt()} dp")
        Text("Inner: ${inner.value.toInt()} dp")
        // Dıştaki size, izin verilen boyutu sabitler. İçteki size bu sınırları devralır.
        Box(Modifier.size(outer).size(inner).background(MaterialTheme.colorScheme.primary))
        Button(onClick = { smallFirst = !smallFirst }) { Text("Swap sizes") }
    }
}
```

**Cihazda dene** — 96 ve 48 dp değerlerinin sırasını değiştir. Kareye bak ve zinciri soldan sağa izle.

**Tahmin et** — Yeterli alan varken size(96.dp).size(48.dp) zincirindeki karenin kenarı kaç dp olur?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

96 dp. Dıştaki çağrı içeriye hem alt hem üst sınırı 96 dp olan bir aralık verir. Çağrıların sırası değişince kare 48 dp olur. Üst bileşenin daha küçük bir üst sınır vermesi sonucu değiştirebilir.

</details>

size, gelen sınırlar içinde bir boyut ister. sizeIn bir aralık belirtir. fillMaxWidth ise genişlik sınırlıysa kullanılabilir üst sınırı doldurur. requiredSize içeriği üst bileşenin beklediği alanın dışında ölçebilir. Böyle bir durumda taşan kısmın nasıl gösterileceğini de düşün. 07c dersinde aynı dıştan içe sırayı bu kez dokunma alanı için izle.

<a id="lesson-07p"></a>

## 07p · Dar ekranda bilet seçici · başlangıç

07p dersindeki satırla başla. Bilet sayısını üst bileşende sakla. Satıra hem güncel sayıyı hem de sayı değiştiğinde çağrılacak fonksiyonu ver. **Less** ve **More** düğmelerini ekle, toplam tutarı satırın altında göster. Önizlemeyi 280 dp genişlikte kontrol et.

[TicketPractice.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketPractice.kt) · [Ödev ve kabul ölçütleri](../../homework/02-tickets/README.tr.md)

```kotlin
@Composable
fun TicketPractice() {

    Row {
        Text("Evening ticket for the city museum")
        Text("1")
    }
}
```

**Toplam için ayrı bir kaydedilebilir sayı gerekli mi?**

<details>
<summary>Cevabı aç</summary>

Yalnızca bilet sayısını saklamak yeterli. Toplam tutarı ve hangi düğmelerin kullanılabileceğini bu sayıdan hesaplayabilirsin.

</details>

<a id="lesson-07s"></a>

## 07s · Dar ekranda bilet seçici · çözüm

`TicketSolution` bilet sayısını `rememberSaveable` ile saklar ve toplam tutarı `quantity * 12` işlemiyle hesaplar. `TicketRow` sayıyı gösterir. Kullanıcı bir düğmeye bastığında `onQuantityChange` ile yeni sayıyı bildirir. Bir bilette **Less**, dört bilette **More** devre dışı kalır. `weight` başlığa kalan genişliği ayırır. `maxLines` ve `TextOverflow.Ellipsis` uzun başlığın tek satırda kısaltılmasını sağlar. Toplamı da ayrı bir değişkende saklasaydın her işlemde iki değeri birden güncellemen gerekirdi.

[TicketSolution.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketSolution.kt) · [Çözümlü örnek ve ekran görüntüsü](../../homework/02-tickets/solution.tr.md)

```kotlin
@Composable
fun TicketSolution() {
    var quantity by rememberSaveable { mutableIntStateOf(1) }
    Column {
        TicketRow(quantity) { quantity = it }

        Text("Total: ${quantity * 12} credits")
    }
}
```

**Dört biletle cihazı döndürüp Less düğmesine basarsan toplam ne olur?**

<details>
<summary>Cevabı aç</summary>

Döndürdüğünde yine dört bilet ve 48 kredi görürsün. **Less** düğmesine bir kez basınca üç bilet kalır ve toplam 36 krediye düşer.

</details>

### Kaydırılabilir bir listede yüksekliği kim belirler?

08a dersindeki `ProductList`, dikey kaydırılabilen ders ekranının içinde bir `LazyColumn` gösterir. Örnekte listeye verilen 240 dp yükseklik bir görüntüleme alanı tanımlar. Aynı yönde kaydırılan üst bileşen, alt öğesine sınırsız yükseklik verebilir. Böyle bir durumda iç listeye de sınırsız yükseklik bırakmak ölçüm hatasına yol açabilir. Tek bir akış istiyorsan başlığı ve ürünleri aynı `LazyColumn` içine koy. İki bağımsız alan istiyorsan iç listeye sonlu bir yükseklik ver. **Kontrol:** Parmağını ürünlerin üzerinde ve listenin dışında kaydır. İki hareket hangi alanı kaydırıyor?

Boyutları yorumlarken birimi de kontrol et. `dp` ekran yoğunluğundan bağımsız boyut, `sp` kullanıcının yazı boyutu tercihini dikkate alan metin birimidir. 07d’de büyük yazı boyutu ve dar satırı birlikte dene. 10d’de özel yerleşim bloğunda okuduğun genişlikler ise pikseldir. [Kısıtlar ve Modifier sırası](https://developer.android.com/develop/ui/compose/layouts/constraints-modifiers)

### Bölüm ödevi

260 dp genişliğinde bir satıra uzun bir ürün adı, fiyat ve üzerinde rozet bulunan bir profil resmi yerleştir. Yazı boyutunu büyüt ve dokunma alanının kenarını dene.

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

Profil resmiyle rozeti aynı `Box` içine koy. `Row` içinde başlığa `weight` ver, fiyata ağırlık verme. Boşluğa da dokunulabilmesi için `clickable`, `padding` öğesinden önce gelmeli. Dar ekranda fiyat okunabilmeli ve profil resmi taşındığında rozet de onunla birlikte hareket etmeli.

</details>

[Compose phases](https://developer.android.com/develop/ui/compose/phases)

[← Önceki bölüm](03-state.md) · [İçindekiler](README.md) · [Sonraki bölüm →](05-lists.md)
