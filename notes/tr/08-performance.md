# 08 · Okuma kapsamı ve performans deneyleri

[İçindekiler](README.md) · [English](../en/08-performance.md)

Bir işaretçi sağa kayarken boyutu sabit kalabilir. Kendi Layout'unda çocuğu bir kez ölç, çıkan Placeable ile yerleştirme bloğunda çalış. x hesabı için ebeveynin genişliğinden çocuğun genişliğini çıkar. placeRelative düzen yönünü hesaba katar. Örnekte fillMaxWidth ve height ile sonlu kısıtlar gelir. Sınırsız genişlikte maxWidth doğrudan ekran boyutu olarak kullanılamaz.

Bir optimizasyon iddiasını sınanabilir kıl. “Sayaç dört kez arttı” davranış ölçüsüdür. “Rozet daha az kez uygulandı” belirli bir okuma kapsamı ve bu çalıştırmadaki log ile sınanır. “Kaydırma hızlandı” iddiası ise temsili cihazda aynı etkileşimin kare sürelerini ölçmeyi gerektirir. derivedStateOf sonuç girdiden daha seyrek değişiyorsa anlamlı olabilir, her basit ifadeye eklemek de maliyetlidir.

<a id="lesson-10d"></a>

## 10d · Ölçüm ve yerleştirmeyi ayır

Özel Layout, çocuğun minimum kısıtlarını gevşeterek Marker'ı kendi boyutunda ölçer. layout bloğunda parent ve child boyutlarından koordinatı hesaplar.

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

**Cihazda dene** — Move marker'a iki kez bas. 300 px genişliğe 60 px bir işaretçi yerleştirildiğini varsay. İki başlangıç koordinatını hesapla.

**Tahmin et** — Yön soldan sağa iken işaretçi hangi x değerlerine gider?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

0 ve 240 px. atEnd.value yerleştirme içinde okunur, bu nedenle bu değişim tek başına çocuğun enini yeniden ölçmeyi gerektirmez. placeRelative başlangıcı düzen yönüne göre yorumlar.

</details>

<a id="lesson-10e"></a>

## 10e · Türetilmiş durum ve eşik

Sayaç her eklemede değişir. Rozetin ihtiyacı yalnızca üç birime ulaşılıp ulaşılmadığıdır. derivedStateOf bu daha seyrek değişen Boolean sonucunu izlenebilir kılar.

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
<summary>Cevabı ve gerekçeyi aç</summary>

İki sayı da true üretir. Rozet türetilen Boolean'ı, UnitCount ise ham sayıyı okur. Rozet sayıyı da doğrudan okusaydı her sayı değişimine bağımlı olurdu.

</details>

### Bölüm ödevi

Üç birim yerine beş birim eşiği kullan. 0'dan 6'ya kadar her adımda sayıyı ve rozeti ayrı sütunlara yaz. Sonra Reset'e bas.

<details>
<summary>Çözüm yolu ve kabul ölçütü</summary>

0–4 için Packing, 5–6 için Ready to ship, sıfırlamada Packing görünmeli. Sayacın altı artışı ile Boolean'ın tek yukarı geçişini ayır. Gözlenen yeniden çalışmaları Logcat ile karşılaştır.

</details>

[Compose phases](https://developer.android.com/develop/ui/compose/phases)

[← Önceki bölüm](07-runtime.md) · [İçindekiler](README.md)
