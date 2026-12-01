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

### Bölüm ödevi

260 dp genişliğinde bir satıra uzun bir ürün adı, fiyat ve üzerinde rozet bulunan bir profil resmi yerleştir. Yazı boyutunu büyüt ve dokunma alanının kenarını dene.

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

Profil resmiyle rozeti aynı `Box` içine koy. `Row` içinde başlığa `weight` ver, fiyata ağırlık verme. Boşluğa da dokunulabilmesi için `clickable`, `padding` öğesinden önce gelmeli. Dar ekranda fiyat okunabilmeli ve profil resmi taşındığında rozet de onunla birlikte hareket etmeli.

</details>

[Compose phases](https://developer.android.com/develop/ui/compose/phases)

[← Önceki bölüm](03-state.md) · [İçindekiler](README.md) · [Sonraki bölüm →](05-lists.md)
