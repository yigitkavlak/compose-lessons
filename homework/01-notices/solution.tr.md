# İki teslimat kartı · Çözüm

[← Ödeve dön](README.tr.md) · [English](solution.md)

[NoticeSolution.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticeSolution.kt) · [02s ▶](../../.run/02s-NoticeSolution.run.xml)

NoticeSolution iki ayrı Notice çağırır. Ortak Card ve Column başlığın konumunu belirler. content() ilk çağrıda bir Text, ikinci çağrıda iki Text ekler. Eğer iki kartta da aynı gövde görünüyorsa gövdeyi ortak fonksiyonda sabit yazıp yazmadığını kontrol et. Sadece başlıklar görünüyorsa içerik parametresini tanımlamış ama çağırmamış olabilirsin.

## Emülatörde karşılaştır

İki kartın başlıkları Pickup ve Delivery olmalı. Her kartta başlık gövdeden önce görünmeli. İkinci gövde iki satırdan oluşmalı. Sadece Delivery çağrısındaki hatırlatmayı değiştirince Pickup aynı kalmalı.

![İkinci kartta gün ve hatırlatma ayrı satırlarda.](../../screenshots/notice-cards.png)

İkinci kartta gün ve hatırlatma ayrı satırlarda.
