# 08 · Okuma kapsamı ve performans deneyleri

[İçindekiler](README.md) · [English](../en/08-performance.md)

Bir işaretçi, boyutu değişmeden yer değiştirebilir. Kendi `Layout` bileşeninde işaretçiyi bir kez ölç. Ölçümden dönen `Placeable` nesnesini yerleştirme bloğunda kullan. İşaretçiyi sona hizalamak için alanın genişliğinden işaretçinin genişliğini çıkar. `placeRelative` başlangıç ve son yönlerini yazı yönüne göre yorumlar. Bu örnekte kullanılabilir genişlik ve yükseklik sınırlıdır. Genişlik sınırsız olsaydı `maxWidth` ekran genişliği olarak kullanılamazdı.

“Sayaç dört kez arttı” demek için ekrandaki sayıya bakmak yeterli. “Rozet daha az kez güncellendi” demek için rozetin hangi değeri okuduğuna ve o denemedeki Logcat kayıtlarına bak. “Liste daha akıcı kayıyor” demek içinse aynı kaydırma hareketinin kare sürelerini hedef cihazda ölçmek gerekir. `derivedStateOf`, sonuç girdiden daha seyrek değiştiğinde işe yarayabilir. Her basit hesapta kullanmak ek maliyet getirir.

<a id="lesson-10d"></a>

## 10d · Ölçüm ve yerleştirmeyi ayır

Bu `Layout`, alt öğenin alabileceği en küçük genişlik ve yüksekliği sıfıra indirir. Böylece **Marker** yazısını, satırın tamamına yayılmaya zorlamadan ölçer. Yerleştirme bloğu işaretçinin konumunu hem satırın hem de yazının boyutuna göre hesaplar.

[PlacementLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/PlacementLab.kt)

```kotlin
@Composable
fun PlacementLab() {
    val atEnd = remember { mutableStateOf(false) }
    Column {
        Button(onClick = { atEnd.value = !atEnd.value }) { Text("Move marker") }
        Layout(
            content = { Text("Marker", Modifier.background(Color(0xffbee8dc))) },
            modifier = Modifier.fillMaxWidth().height(64.dp).background(Color.LightGray)
        ) { children, constraints ->
            val marker = children.single().measure(constraints.copy(minWidth = 0, minHeight = 0))
            layout(constraints.maxWidth, constraints.maxHeight) {
                val x = if (atEnd.value) constraints.maxWidth - marker.width else 0
                marker.placeRelative(x, (constraints.maxHeight - marker.height) / 2)
            }
        }
    }
}
```

**Cihazda dene** — **Move marker** düğmesine iki kez bas. 300 piksel genişliğindeki bir alana 60 piksel genişliğinde bir işaretçi yerleştirdiğini düşün. İki konum için de x koordinatını hesapla.

**Tahmin et** — Yön soldan sağa iken işaretçi hangi x değerlerine gider?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Soldan sağa yerleşimde x koordinatı 0 veya 240 pikseldir. `atEnd.value` yalnızca yerleştirme bloğunda okunur. Değer değiştiğinde işaretçinin konumu değişir, genişliğini yeniden ölçmek gerekmez. `placeRelative` başlangıç noktasını yazı yönüne göre seçer.

</details>

<a id="lesson-10e"></a>

## 10e · Türetilmiş durum ve eşik

Sayaç her eklemede değişir. Rozetin gösterdiği bilgi ise yalnızca üç birimlik eşiğe ulaşılıp ulaşılmadığıdır. `derivedStateOf` sayesinde rozet bu sorunun doğru/yanlış sonucunu izleyebilir.

[ThresholdLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/ThresholdLab.kt)

```kotlin
@Composable
fun ThresholdLab() {
    val units = remember { mutableIntStateOf(0) }
    val ready = remember { derivedStateOf { units.intValue >= 3 } }
    Column {
        Button(onClick = { units.intValue++ }) { Text("Add unit") }
        Button(onClick = { units.intValue = 0 }) { Text("Reset units") }
        UnitCount(units)
        ThresholdBadge(ready)
    }
}

@Composable
private fun UnitCount(units: State<Int>) { Text("Units: ${units.value}") }

@Composable
private fun ThresholdBadge(ready: State<Boolean>) {
    Text(if (ready.value) "Ready to ship" else "Packing")
    SideEffect { Log.i("ComposeLessons", "ThresholdBadge applied") }
}
```

**Cihazda dene** — Dört kez Add unit'e bas, sonra sıfırla. Her adımda sayıyı, rozeti ve Logcat'te ThresholdBadge applied satırlarını karşılaştır.

**Tahmin et** — Üçten dörde geçiş rozeti neden değiştirmez?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

İki sayı da true üretir. Rozet türetilen Boolean'ı, UnitCount ise ham sayıyı okur. Rozet sayıyı da doğrudan okusaydı her sayı değişimine bağımlı olurdu.

</details>

### Bölüm ödevi

Eşiği üç birimden beş birime çıkar. 0'dan 6'ya kadar her adımda sayıyı ve rozeti ayrı sütunlara yaz. Sonra Reset'e bas.

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

0–4 birimde **Packing**, 5–6 birimde **Ready to ship** görünmeli. Sayacı sıfırlayınca rozet yeniden **Packing** göstermeli. Altı artış boyunca eşik yalnızca bir kez aşılır. Bunu Logcat’te rozet için oluşan kayıtlarla karşılaştır.

</details>

[Compose phases](https://developer.android.com/develop/ui/compose/phases)

[← Önceki bölüm](07-runtime.md) · [İçindekiler](README.md)
