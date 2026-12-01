# Jetpack Compose ders notları

[English](../en/README.md)

İlk hedefin **Hello, Ada!** satırını değiştirmek. Son hedefin arama ve favoriler içeren bir ekranı kendin yazmak, ardından hangi parçanın neden tekrar çalıştığını açıklamak. Her bölüm Android Studio’daki ders kodunu kullanır. Örneği açmadan önce sonucu tahmin et, sonra tek bir girdiyi değiştirerek tahminini sına.

[Öğrenme yolları ve 32 örneğin dosya haritası](paths.md) · [Hata ayıklama rehberi](debugging.md) · [Ödevler ve çözümler](../../homework/README.tr.md)

## İlk çalıştırma

1. Android Studio’da settings.gradle.kts içeren klasörü aç. SDK Manager’dan Android SDK Platform 36, Gradle için JDK 17 veya 21 seç. İlk eşitleme bağımlılıkları indirir.
2. Device Manager’da API 24 veya üstü bir telefon başlat. Run menüsünde **00 · Start here: your first screen** seç ve ▶ düğmesine bas. Menüde yalnızca **app** varsa uygulamayı çalıştırıp katalogdan **00**’ı aç.
3. FirstScreen.kt içinde Ada yerine kendi adını yaz. Tekrar Run yap. İkinci satır sabit kalırken selam değişmeli. Önizleme için dosyada Split’i seç. Sonraki derslerde numara aynı zamanda Run konfigürasyonudur.

## İçindekiler

- [01 · XML'den ilk composable'a](01-foundations.md) · 00, 01a, 01b, 02a, 02b, 02p, 02s
- [02 · Derleyiciden gözlemlenen okumaya](02-composition.md) · 03, 04a, 04b, 05a, 05
- [03 · Durumun sahibi ve ömrü](03-state.md) · 06a, 06b, 06c
- [04 · Ekranın ölçülmesi, yerleşimi ve çizimi](04-layout.md) · 07a, 07b, 07c, 07d, 07p, 07s
- [05 · Liste kimliği ve istek durumları](05-lists.md) · 08a, 08b, 08c
- [06 · Atölye, erişilebilirlik ve ekran testi](06-workshop.md) · 09p, 09, 09b
- [07 · Atlama, snapshot ve effect ömrü](07-runtime.md) · 10a, 10b, 10c
- [08 · Okuma kapsamı ve performans deneyleri](08-performance.md) · 10d, 10e

[İlk dersin kodu](../../app/src/main/java/dev/lessons/compose/foundations/FirstScreen.kt) · [Sunum ve eğitmen kılavuzu](../../README.md)

## Takıldığında

Önizleme boşsa Build çıktısındaki ilk hataya bak. Cihaz eski metni gösteriyorsa seçili Run numarasını ve hedef cihazı kontrol edip tekrar çalıştır. Dönüş deneyi iki alanı da koruyorsa Activity’nin gerçekten yeniden oluşturulduğunu doğrula. Log deneylerinde doğru uygulama sürecini ve ComposeLessons etiketini seç. Her örneğe katalogdan yeniden girerek yerel durum deneyini baştan yapabilirsin.

Bölüm dizini, kodla izlenen ders ve cevap anahtarı düzeni için esin kaynağı · [Kekod Kotlin Ders Notları](https://github.com/tolgaprm/Kekod_Kotlin_DersNotlari).
