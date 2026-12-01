# 04 · Ekranın ölçülmesi, yerleşimi ve çizimi

[İçindekiler](README.md) · [English](../en/04-layout.md)

Bir profil satırını tasarlarken önce ebeveyn-çocuk ilişkisini çiz. Ebeveyn her çocuğa izin verilen minimum/maksimum genişlik ve yüksekliği iletir. Çocuk bu aralıkta bir boyut bildirir. Ebeveyn kendi boyutunu seçer ve çocuğu yerleştirir. dp yoğunluktan bağımsız tasarım ölçüsüdür. Özel ölçüm kodunun aldığı boyutlar pikseldir.

Arrangement, ana eksende çocukların arasındaki alanı düzenler. Alignment diğer eksende çocuğun yerini belirleyebilir. Box çocukları üst üste yerleştirir. Görsel olarak aynı görünen iki düğmenin etkileşim alanları farklı olabilir: zincirde padding'i hangi modifier'ın sardığını ve kullanılan ebeveyn kapsamını incele.

<a id="lesson-07a"></a>

## 07a · Bir karenin aşamaları

Composition hangi içeriğin var olduğunu belirler. Layout boyutu ölçer ve konumu seçer. Draw pikselleri boyar. Durumun okunduğu aşama, değişikliğin yeniden gerektirdiği işi etkiler.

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
<summary>Cevabı ve gerekçeyi aç</summary>

Bu örnekte renk drawBehind çalışırken okunur. Renk yazımı çizimi geçersiz kılar. Boyut ise size için composition sırasında okunur ve farklı ölçü gerektirebilir.

</details>

<a id="lesson-07b"></a>

## 07b · Row, Column ve Box ile profil

Row avatarı ve metin grubunu yan yana dizer. Column ad ve rolü alt alta koyar. Box içindeki rozet, avatarın üstünde bağımsız hizalanabilir.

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

**Cihazda dene** — Rozeti taşı. Hangi kardeşlerin yerinde kaldığını gözle. Hiyerarşiyi üç kutu olarak çiz.

**Tahmin et** — Rozetin align çağrısını neden dış Row'a taşıyamıyoruz?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

BoxScope.align çocuğu kutunun iki ekseninde konumlandırır. Row'un hizalama kuralı farklıdır. Tüm avatarı hizalamak ile içindeki rozeti taşımak farklı ebeveynlerin işidir.

</details>

<a id="lesson-07c"></a>

## 07c · Modifier sırası ve dokunma alanı

Bir modifier zincirini dıştan içe oku. clickable önce yazılırsa içteki padding'i sarar. Padding önce yazılırsa renkli kenarın bir bölümü tıklamanın dışında kalır.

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
<summary>Cevabı ve gerekçeyi aç</summary>

Dış kenarda yalnızca ilk sayaç artar. Örnekte iç hedefe en az 48 dp yükseklik ayrıldığı için küçük hedeflerin otomatik genişletilmesi sonucu maskelemez.

</details>

<a id="lesson-07d"></a>

## 07d · Kısıtlı genişlikte weight

Row yatay alanda önce ağırlıksız çocukları ölçer. Ağırlıklı başlık, fiyattan sonra kalan payı alır. maxLines ve ellipsis metni bu paya sığdırır.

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

**Cihazda dene** — İki satırı dar genişlikte ve büyük yazı boyutuyla karşılaştır. Fiyat görünürken başlığın sonuna bak.

**Tahmin et** — Sadece maxLines = 1 vermek neden fiyat için yer ayırmaz?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Satır sayısı metnin yüksekliğini sınırlar. Ebeveynin yatay alanı nasıl dağıtacağını weight belirler. İkinci satırda ağırlıksız fiyatın ölçüsü önce ayrılır.

</details>

<a id="lesson-07p"></a>

## 07p · Dar ekranda bilet seçici · başlangıç

07p içindeki statik satırla başla. Ebeveyne kaydedilebilir bir miktar ekle. Alt satıra miktarı ve değişiklik callback'ini geçir. Less ve More ekle, toplamı altta göster. Preview genişliğini 280 dp yapıp kontrol et.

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

Miktarı kaydetmek yeterli. Toplam ve düğmelerin etkinliği miktardan yeniden hesaplanabilir.

</details>

<a id="lesson-07s"></a>

## 07s · Dar ekranda bilet seçici · çözüm

TicketSolution sayıyı rememberSaveable ile saklar, toplamı quantity × 12 olarak okur. TicketRow mevcut miktarı gösterir ve onQuantityChange ile yeni bir sayı önerir. Ebeveyn güncellenince sayı ve toplam aynı girdiyi kullanır. İki sınırda enabled koşulu kullanıcı eylemini kapatır. Başlıktaki weight kalan eni, maxLines ve ellipsis bu ene sığacak görünümü belirler. Toplamı ayrıca saklarsan bir yazmayı unutmak iki değerin ayrışmasına yeter.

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

Dönüşte miktar 4, toplam 48 kredidir. Bir azaltma miktarı 3 yapar ve toplam 36 kredi olur.

</details>

### Bölüm ödevi

260 dp'lik alana uzun bir ürün adı, sabit bir fiyat ve avatar üstü rozet yerleştir. Yazı boyutunu büyüt, sonra kenara dokun.

<details>
<summary>Çözüm yolu ve kabul ölçütü</summary>

Avatar ve rozet aynı Box içinde kalır. Row içinde başlığa weight ver, fiyatı ağırlıksız bırak. Tıklanacak boşluk clickable'ın içinde kalmalı. Dar alanda fiyat okunmalı ve rozet yalnızca avatarla hareket etmeli.

</details>

[Compose phases](https://developer.android.com/develop/ui/compose/phases)

[← Önceki bölüm](03-state.md) · [İçindekiler](README.md) · [Sonraki bölüm →](05-lists.md)
