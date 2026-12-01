# 02 · Compose bir değişikliği nasıl izler?

[İçindekiler](README.md) · [English](../en/02-composition.md)

Compose, ekrandaki içeriği oluştururken hangi fonksiyonları nerede çağırdığını ve bu çağrıların hangi değerleri sakladığını kaydeder. Bu kayda *composition* denir. Bir düğmeye dokunup durumu değiştirdiğinde Compose, önceki okumalar sayesinde hangi kapsamların güncellenmesi gerektiğini belirler. `Recomposer` bu işi planlar. İlgili kapsamın yeniden çalışmasına *recomposition* denir.

`remember { … }` bir hesabın sonucunu aynı çağrı yerinde yeniden kullanır. `remember(key)` kullandığında anahtar değişirse sonuç yeniden hesaplanır. Bir nesneyi saklamak, alanlarındaki her değişikliği gözlemlenebilir kılmaz. Örnekte durumu okuyan satırı metnin oluşturulduğu yerde, yeni değeri atayan satırı düğmenin tıklama bloğunda bulabilirsin. Ağ isteğini doğrudan fonksiyonun gövdesinde başlatırsan fonksiyon yeniden çalıştığında istek de tekrarlanabilir.

<a id="lesson-03"></a>

## 03 · Derleyici ve Composer

Compose derleyici eklentisi, `@Composable` fonksiyon çağrılarına örtük bir `Composer` parametresi ekler. Compose bu bağlam sayesinde çağrıyı önceki çalıştırmadaki kaydıyla eşleştirebilir. Uygulama kodunda bu parametreyi sen vermezsin.

[CompilerExample.kt](../../app/src/main/java/dev/lessons/compose/composition/CompilerExample.kt)

```kotlin
@Composable
fun CompilerExample() {
    var isMorning by remember { mutableStateOf(true) }
    Column {
        Message(if (isMorning) "Good morning" else "Good evening")
        Button(onClick = { isMorning = !isMorning }) { Text("Change greeting") }
    }
}

@Composable
private fun Message(message: String) {
    Text(message)
}
```

**Cihazda dene** — **Change greeting** düğmesine bas. Önce `isMorning` değerinin nerede değiştiğini, sonra `Message` fonksiyonuna hangi metnin verildiğini ve son olarak `Text` öğesinin ne gösterdiğini bul.

**Tahmin et** — Message içindeki metnin yenilenmesi için neden bir TextView referansı gerekmiyor?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Üst bileşen `Message` fonksiyonunu yeni metinle çağırır. Compose da ekrandaki metni günceller. `Message(text, composer, …)` gösterimi, derleyicinin yaptığı dönüşümü basitleştirerek anlatır. Üretilen kod derleyici sürümüne ve uygulanan optimizasyonlara göre değişebilir.

</details>

<a id="lesson-04a"></a>

## 04a · Çağrı yerinin kimliği

Aynı LocalCounter tanımı iki konumdan çağrılır. Her konumdaki remember kendi sayaç nesnesini saklar.

[IndependentCounters.kt](../../app/src/main/java/dev/lessons/compose/composition/IndependentCounters.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
@Composable
fun IndependentCounters() {
    Column {
        LocalCounter("Upper")
        LocalCounter("Lower")
    }
}

@Composable
fun LocalCounter(name: String) {

    var count by remember { mutableIntStateOf(0) }
    Button(onClick = { count++ }) { Text("$name · $count") }
}
```

**Cihazda dene** — Başlangıçta iki sayacın da sıfır olduğunu kontrol et. Üstteki düğmeye üç kez, alttakine bir kez bas.

**Tahmin et** — Üst ve alt sayaç hangi değerleri gösterir?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Üst sayaç 3, alt sayaç 1 gösterir. `LocalCounter` aynı fonksiyondur ama iki ayrı yerden çağrıldığı için her çağrı kendi değerini saklar. İki sayacın aynı değeri göstermesini istiyorsan bu değeri ortak üst bileşende tutabilirsin.

</details>

<a id="lesson-04b"></a>

## 04b · Bir bileşen ekrandan kaldırıldığında

Compose, `remember` ile saklanan değeri çağrının konumuyla ilişkilendirir. Bu ilişkiyi ve hatırlanan değerleri *slot table* adlı iç veri yapısında tutar. Koşul sağlanmayıp çağrı kaldırıldığında ona ait kayıt da silinir.

[ConditionalCounter.kt](../../app/src/main/java/dev/lessons/compose/composition/ConditionalCounter.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
@Composable
fun ConditionalCounter() {
    var showCounter by remember { mutableStateOf(true) }
    Column {
        Button(onClick = { showCounter = !showCounter }) { Text("Show or hide upper counter") }
        if (showCounter) LocalCounter("Upper")
        LocalCounter("Lower")
    }
}
```

**Cihazda dene** — Üste üç, alta bir kez bas. Üst sayacı gizle ve geri getir.

**Tahmin et** — Üst sayacı yeniden gösterdiğinde iki sayaçta hangi değerleri görürsün?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

Üst sayaç yeniden oluşturulduğu için 0 gösterir. Alt sayaç yerinde kaldığı için değeri hâlâ 1’dir. Üst sayacın değerini de korumak istiyorsan onu saklayan `remember` çağrısını koşulun dışına taşı.

</details>

<a id="lesson-05a"></a>

## 05a · Saklamak ve gözlemlemek

`remember` sıradan bir Kotlin nesnesini saklayabilir. Ancak bu nesnenin bir alanını değiştirdiğinde Compose kendiliğinden haberdar olmaz. `mutableStateOf` ile oluşturduğun durum ise gözlemlenebilir. Değeri değiştiğinde Compose onu okuyan kapsamı yeniden çalıştırabilir.

[PlainAndObservable.kt](../../app/src/main/java/dev/lessons/compose/composition/PlainAndObservable.kt)

```kotlin
private class PlainCounter(var value: Int = 0)

@Composable
fun PlainAndObservable() {
    val plain = remember { PlainCounter() }
    var observed by remember { mutableIntStateOf(0) }
    val plainLabel = "Plain value: ${plain.value}"
    val observedLabel = "Observable value: $observed"
    Column {
        Text(plainLabel)
        Text(observedLabel)
        Button(onClick = { plain.value++ }) { Text("Write plain value") }
        Button(onClick = { observed++ }) { Text("Write observable value") }
    }
}
```

**Cihazda dene** — Sıfırdan başla. Write plain value düğmesine iki kez, Write observable value düğmesine bir kez bas. Her dokunuştan önce iki etiketi de tahmin et.

**Tahmin et** — İlk iki dokunuştan sonra etiket hâlâ 0 gösterirken son dokunuşta neden 2 gösterir?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

İlk iki dokunuşta alanın değeri 2’ye ulaşır ama ekrandaki etiket hâlâ 0 gösterir. Üçüncü dokunuşta gözlemlenen değer değişir. Compose aynı kodu yeniden çalıştırınca iki alanı da tekrar okur. Etiketlerde artık 2 ve 1 görünür.

</details>

<a id="lesson-05"></a>

## 05 · Okuma ve yeniden çalışma

`State` nesnesini bir alt bileşene iletmek, içindeki değeri okumak anlamına gelmez. Bu örnekte `count.value` ifadesini metni oluştururken `CounterValue` okur. Compose, sayaç değiştiğinde hangi kapsamın güncellenmesi gerektiğini bu okumadan bilir.

[StateReads.kt](../../app/src/main/java/dev/lessons/compose/composition/StateReads.kt)

```kotlin
@Composable
fun StateReads() {
    val count = remember { mutableIntStateOf(0) }
    Column {
        FixedHeading()
        CounterValue(count)
        Button(onClick = { count.intValue++ }) { Text("Increment") }
    }
}

@Composable
private fun FixedHeading() { Text("Lap count") }

@Composable
private fun CounterValue(count: State<Int>) {
    Text("Completed laps: ${count.value}")
}
```

**Cihazda dene** — **Increment** düğmesine bas. `StateReads` içinde sayının değiştiği satırı, `CounterValue` içinde de okunduğu satırı bul. Layout Inspector’da sabit başlıkla sayacın kaçar kez yeniden çalıştığını karşılaştır.

**Tahmin et** — Sabit başlığın sayıyı izlemesini gerektiren bir bağımlılık var mı?

<details>
<summary>Cevabı ve gerekçesini göster</summary>

`FixedHeading` sayacı okumaz. Bu yüzden yalnızca `count` değerinin değişmesi başlığın yeniden çalışmasını gerektirmez. Başlık başka bir nedenle yeniden çalışabilir. Layout Inspector’daki sayılar o denemede ne olduğunu gösterir.

</details>

### Bölüm ödevi

Üst sayaç gizlenip yeniden gösterildiğinde değerini korusun. İki sayaç birbirinden bağımsız kalsın. Değerleri hangi bileşende saklayacağını ve her düğmenin hangisini değiştireceğini çiz.

<details>
<summary>Örnek çözüm ve beklenen sonuç</summary>

İki sayaç değerini koşulun dışında, ayrı ayrı sakla. Her sayaca kendi `value` değerini ve `onIncrement` fonksiyonunu ver. Üstteki sayacı 3’e, alttakini 1’e getir. Üst sayacı gizleyip yeniden gösterdiğinde yine 3 ve 1 görmelisin.

</details>

[AndroidX · How Composition Works](https://android.googlesource.com/platform/frameworks/support/+/androidx-main/compose/runtime/design/how-compose-works.md)

[← Önceki bölüm](01-foundations.md) · [İçindekiler](README.md) · [Sonraki bölüm →](03-state.md)
