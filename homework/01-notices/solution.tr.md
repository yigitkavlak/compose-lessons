# İki teslimat kartı · Çözüm

[← Ödeve dön](README.tr.md) · [English](solution.md)

[NoticeSolution.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticeSolution.kt) · [02s ▶](../../.run/02s-NoticeSolution.run.xml)

`NoticeSolution` aynı `Notice` fonksiyonunu iki kez çağırır. Başlık her iki kartta da aynı yerde görünür. `content()` çağrısı ilk kartta bir, ikinci kartta iki metin satırı ekler. İki kartın içeriği aynıysa metni yanlışlıkla ortak fonksiyona yazmış olabilirsin. Yalnızca başlıklar görünüyorsa `content()` çağrısını kontrol et.

## Emülatörde karşılaştır

İlk kartın başlığı **Pickup**, ikincininki **Delivery** olmalı. İçerik her kartta başlığın altında görünmeli. İkinci kartın içeriği iki satır olmalı. Yalnızca teslimat hatırlatmasını değiştirdiğinde ilk kart aynı kalmalı.

![İkinci kartta gün ve hatırlatma ayrı satırlarda.](../../screenshots/notice-cards.png)

İkinci kartta gün ve hatırlatma ayrı satırlarda.
