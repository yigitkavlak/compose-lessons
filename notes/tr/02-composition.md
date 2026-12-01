# 02 · Derleyiciden gözlemlenen okumaya

[İçindekiler](README.md) · [English](../en/02-composition.md)

Composition, çağrıların ve hatırlanan değerlerin yaşayan kaydıdır. Bir düğmeye basışın izini şu sırayla sür: olay bir state'e yazar, runtime önceki okumalar sayesinde hangi kapsamın etkilenebileceğini bilir, Recomposer gerekli çalışmayı koordine eder. Yeniden çalıştırılabilen kapsam yeni girdilerle içeriği değerlendirir ve gerekli değişiklikler uygulanır. Her dokunuşta bütün ekranın yeniden kurulması gerekmez.

remember { … } içindeki hesap aynı konumda tekrar kullanılır. remember(key) biçiminde anahtar değişirse hesap yenilenir. Dönen nesnenin alanlarını izlemek ayrı bir karardır. State okumasını metni kuran fonksiyonda bul, yazmayı olayda bul. Fonksiyon gövdesinde ağ isteği veya sayaç artırma gibi dış etkiler başlatırsan yeniden çalışma bu işleri tekrarlayabilir.

<a id="lesson-03"></a>

## 03 · Derleyici ve Composer

Kotlin eklentisi composable çağrılarını dönüştürür. Taşınan Composer bağlamı, çalışma zamanının önceki çağrı kayıtlarıyla yeni çalışmayı eşleştirmesine yardım eder. Uygulama kodu bu parametreyi elle geçmez.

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

**Cihazda dene** — Change greeting'e dokun. isMorning yazımından Message argümanının hesaplanmasına, oradan Text'e kadar üç adımı göster.

**Tahmin et** — Message içindeki metnin yenilenmesi için neden bir TextView referansı gerekmiyor?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Ebeveyn yeni String ile Message çağırır. Compose bu tarifin gerektirdiği değişiklikleri uygular. Message(text, composer, …) derleyici işini anlatan bir taslaktır. Gerçek çıktı sürüme ve optimizasyona bağlıdır.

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

**Cihazda dene** — Üst düğmeye üç, alta bir kez bas. Her ikisinin de başlangıçta sıfır olduğunu doğrula.

**Tahmin et** — Son değerler hangi sırada okunur?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Üstte 3, altta 1. İki çağrı aynı kodu kullanır ama composition içindeki yerleri ayrıdır. Sayacı ortak ebeveyne taşıyıp iki çocuğa verirsen davranış değişir.

</details>

<a id="lesson-04b"></a>

## 04b · Composition'dan ayrılmak

Runtime, remember sonucunu çağrının konumuyla ilişkilendirir. Slot table bu ilişkiyi sürdüren kayıtları barındırır. Koşullu dal kaldırıldığında ona ait kayıt unutulur.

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

**Tahmin et** — Geri dönen ekran hangi değerleri gösterir?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

Üst sayaç yeniden başlatılır ve 0 olur. Alt sayaç aynı çağrı yerinde kaldığı için 1 gösterir. Üst sayıyı korumak için sahipliğini koşulun üstüne taşı.

</details>

<a id="lesson-05a"></a>

## 05a · Saklamak ve gözlemlemek

remember sıradan bir Kotlin nesnesini de koruyabilir. Nesnenin normal alanı kendine yazıldığını Compose'a bildirmez. Snapshot state ise okumanın yapıldığı kapsamı izlemeye yarar.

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

**Tahmin et** — Sıradan değer neden son dokunuşta birden 2 olur?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

İlk iki yazmada alan zaten 2'ye ulaşır ama etiket 0'da kalır. İzlenen yazma kapsamı yeniden çalıştırınca güncel alan da okunur. Etiketler 2 ve 1 olur.

</details>

<a id="lesson-05"></a>

## 05 · Okuma ve yeniden çalışma

State nesnesini bir çocuğa iletmek ile .value değerini okumak farklı işlemlerdir. CounterValue değeri metni kurarken okuduğu için değişiklikten haberdar olacak kapsam burada oluşur.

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

**Cihazda dene** — Increment'e bas. StateReads içindeki yazmayı ve CounterValue içindeki okumayı işaretle. Layout Inspector ile sabit başlığın ve sayacın sayaçlarını karşılaştır.

**Tahmin et** — Sabit başlığın sayıyı izlemesini gerektiren bir bağımlılık var mı?

<details>
<summary>Cevabı ve gerekçeyi aç</summary>

FixedHeading sayı okumaz. count değişimi sayıyı okuyan kapsamı geçersiz kılar. Başka bir sebeple başlık tekrar çalışabilir. Gözlenen çalışma sayısı işlevsel bir garanti değildir.

</details>

### Bölüm ödevi

Üst sayaç gizlendiğinde de değerini korusun. İki sayaç hâlâ bağımsız kalsın. Yeni sahibi ve iki olayın hedefini çiz.

<details>
<summary>Çözüm yolu ve kabul ölçütü</summary>

İki değeri koşulun üstünde ayrı ayrı sakla. Her sayaca kendi value ve onIncrement çiftini ver. Üste 3, alta 1 yazıp üstü gizle/göster. Beklenen 3 ve 1.

</details>

[AndroidX · How Composition Works](https://android.googlesource.com/platform/frameworks/support/+/androidx-main/compose/runtime/design/how-compose-works.md)

[← Önceki bölüm](01-foundations.md) · [İçindekiler](README.md) · [Sonraki bölüm →](03-state.md)
