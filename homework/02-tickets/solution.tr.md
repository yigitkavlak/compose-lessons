# Dar ekranda bilet seçici · Çözüm

[← Ödeve dön](README.tr.md) · [English](solution.md)

[TicketSolution.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketSolution.kt) · [07s ▶](../../.run/07s-TicketSolution.run.xml)

`TicketSolution` bilet sayısını `rememberSaveable` ile saklar ve toplam tutarı `quantity * 12` işlemiyle hesaplar. `TicketRow` sayıyı gösterir. Kullanıcı bir düğmeye bastığında `onQuantityChange` ile yeni sayıyı bildirir. Bir bilette **Less**, dört bilette **More** devre dışı kalır. `weight` başlığa kalan genişliği ayırır. `maxLines` ve `TextOverflow.Ellipsis` uzun başlığın tek satırda kısaltılmasını sağlar. Toplamı da ayrı bir değişkende saklasaydın her işlemde iki değeri birden güncellemen gerekirdi.

## Emülatörde karşılaştır

Başlangıçta bir bilet ve 12 kredi görünmeli. **Less** düğmesi devre dışı olmalı. **More** düğmesine üç kez basınca dört bilet ve 48 kredi görünmeli, **More** devre dışı kalmalı. Cihazı döndürdüğünde dört bilet hâlâ seçili olmalı. **Less** düğmesine bir kez basınca toplam 36 krediye düşmeli. Dar önizlemede başlık kısalsa da iki düğmenin yazısı okunabilmeli.

![Dört bilet seçildiğinde toplam 48 kredidir ve More düğmesi devre dışı kalır.](../../screenshots/ticket-selector.png)

Dört bilet seçildiğinde toplam 48 kredidir ve **More** düğmesi devre dışı kalır.
