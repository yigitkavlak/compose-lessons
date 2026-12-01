# Jetpack Compose ders notları

[English](../en/README.md)

İlk derste ekrandaki **Hello, Ada!** selamını kendi adınla değiştireceksin. Atölyeye geldiğinde ürün arayabildiğin ve favorilerini seçebildiğin bir ekran yazacaksın. Her bölümde önce örneğin nasıl davranacağını tahmin et. Ardından Android Studio’da tek bir girdiyi değiştirip sonucu gözlemle.

[Öğrenme yolları ve 32 örneğin dosya haritası](paths.md) · [Hata ayıklama rehberi](debugging.md) · [Ödevler ve çözümler](../../homework/README.tr.md)

## İlk çalıştırma

1. Android Studio’da `settings.gradle.kts` dosyasının bulunduğu klasörü aç. SDK Manager’dan Android SDK Platform 36’yı yükle. Gradle için JDK 17 veya 21’i seç. İlk eşitlemede proje bağımlılıkları indirilir.
2. Device Manager’da API düzeyi 24 veya üzeri bir emülatör başlat. Çalıştırma listesinden **00 · Start here: your first screen** seçeneğini işaretleyip ▶ düğmesine bas. Yalnızca **app** görünüyorsa uygulamayı çalıştır ve ders listesinden **00**’ı aç.
3. `FirstScreen.kt` dosyasında Ada yerine kendi adını yazıp örneği yeniden çalıştır. İlk satırdaki selam değişmeli, ikinci satır aynı kalmalı. Kodu ve önizlemeyi birlikte görmek için **Split** görünümünü aç. Diğer örnekleri de ders numarasına göre çalıştırabilirsin.

## İçindekiler

- [01 · XML’den ilk Compose ekranına](01-foundations.md) · 00, 01a, 01b, 02a, 02b, 02p, 02s
- [02 · Compose bir değişikliği nasıl izler?](02-composition.md) · 03, 04a, 04b, 05a, 05
- [03 · Durumun sahibi ve ömrü](03-state.md) · 06a, 06b, 06c
- [04 · Öğeler nasıl ölçülür, yerleştirilir ve çizilir?](04-layout.md) · 07a, 07b, 07c, 07d, 07p, 07s
- [05 · Listede öğe kimliği ve istek durumları](05-lists.md) · 08a, 08b, 08c
- [06 · Atölye, erişilebilirlik ve ekran testi](06-workshop.md) · 09p, 09, 09b
- [07 · Çağrıların atlanması, snapshot ve işlerin ömrü](07-runtime.md) · 10a, 10b, 10c
- [08 · Okuma kapsamı ve performans deneyleri](08-performance.md) · 10d, 10e

[İlk dersin kodu](../../app/src/main/java/dev/lessons/compose/foundations/FirstScreen.kt) · [Sunum ve eğitmen kılavuzu](../../README.md)

## Takıldığında

Önizleme boşsa **Build** çıktısındaki ilk hataya bak. Cihaz hâlâ eski metni gösteriyorsa doğru dersin ve cihazın seçili olduğunu kontrol edip yeniden çalıştır. Döndürme deneyinde iki alan da metnini koruyorsa Activity’nin gerçekten yeniden oluşturulup oluşturulmadığına bak. Logcat deneylerinde uygulamanın sürecini seç ve `ComposeLessons` etiketine göre filtrele. Yerel durum deneyini baştan yapmak için ders listesine dönüp örneği yeniden aç.

Konuları, örnek kodları ve ödev çözümlerini düzenlerken [Kekod Kotlin Ders Notları](https://github.com/tolgaprm/Kekod_Kotlin_DersNotlari) projesinden esinlendik.
