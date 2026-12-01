# Uygulamalı ödevler

[English](README.md) · [Öğrenme yolları](../notes/tr/paths.md)

Önce başlangıç örneğini çalıştır. Kendi çözümünü kabul ölçütlerine göre denedikten sonra örnek çözümü aç. Doğru örneğin açık olduğunu ekrandaki ders numarasından kontrol edebilirsin.

| [Teslimat kartları](01-notices/README.tr.md) | [Bilet seçici](02-tickets/README.tr.md) | [Boş katalog](03-catalog/README.tr.md) |
|---|---|---|
| ![Teslimat kartları](../screenshots/notice-cards.png) | ![Bilet seçici](../screenshots/ticket-selector.png) | ![Boş katalog](../screenshots/empty-catalog.png) |

## [İki teslimat kartı](01-notices/README.tr.md)

Aynı ekranda iki teslimat kartı göstereceksin. Her kartın üstünde bir başlık var. İlk kart teslim alma noktasını, ikincisi teslim gününü ve bir hatırlatmayı gösteriyor. Başlığın görünümünü tek yerde değiştirdiğinde iki kartta da aynı değişikliği görmek istiyorsun.

[NoticePractice.kt](../app/src/main/java/dev/lessons/compose/foundations/NoticePractice.kt) → [NoticeSolution.kt](../app/src/main/java/dev/lessons/compose/foundations/NoticeSolution.kt) · [Cevap anahtarı](01-notices/solution.tr.md)

## [Dar ekranda bilet seçici](02-tickets/README.tr.md)

Bir müze bileti 12 kredi. Kullanıcı bir ile dört arasında bilet seçebilmeli. Etkinliğin adı uzun olsa bile iki düğme de ekrana sığmalı. Kullanıcı cihazı döndürdüğünde seçtiği bilet sayısı korunmalı.

[TicketPractice.kt](../app/src/main/java/dev/lessons/compose/layout/TicketPractice.kt) → [TicketSolution.kt](../app/src/main/java/dev/lessons/compose/layout/TicketSolution.kt) · [Cevap anahtarı](02-tickets/solution.tr.md)

## [Aranabilir favori kataloğu](03-catalog/README.tr.md)

Kullanıcının ürün arayabildiği, ürünleri favorilerine ekleyebildiği ve yalnızca favorilerini listeleyebildiği bir katalog oluştur. Özellikle son favoriyi çıkardığı anı düşün. Liste boşalsa bile kullanıcı filtreyi kapatıp tüm ürünlere geri dönebilmeli.

[CatalogPractice.kt](../app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt) → [CatalogWorkshop.kt](../app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt) · [Cevap anahtarı](03-catalog/solution.tr.md)
