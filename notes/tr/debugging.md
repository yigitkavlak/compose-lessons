# Deney ve hata ayıklama rehberi

[Öğrenme yolları](paths.md) · [English](../en/debugging.md)

Bir tahmini küçük bir deneyle sına. Başlangıç değerini yaz, tek bir işlem yap, beklediğin ve gördüğün sonucu yan yana kaydet. Aşağıdaki örneklerde her işlem iki olası açıklamayı ayırır.

| Gözlem | Ayırt edici deney | Kodda bakılacak yer |
|---|---|---|
| Alan değişiyor, ekrandaki sayı bekliyor. | İki kez normal alana, bir kez izlenen değere yaz. Son dokunuşta iki sayı birlikte 2 ve 1 oluyorsa nesne korunmuştur ama ilk iki yazma ekranı uyarmamıştır. | [05a · Hatırlanan nesne ve gözlemlenen okuma](02-composition.md#lesson-05a) |
| Üst sayaç gizleyip gösterince sıfırlanıyor. | Üstü 3, altı 1 yap. Yalnızca üst çağrıyı kaldır. Alt hâlâ 1 ise tüm ekran sıfırlanmamıştır. Korunacak değeri koşulun üstünde saklamayı dene. | [04b · Çağrının ömrü](02-composition.md#lesson-04b) |
| Rozet doğru yerde ama kartın kenarı tıklanmıyor. | İki örnekte önce merkeze, sonra renkli kenara dokun. Yalnız kenarda fark varsa clickable ile padding sırasını değiştir ve sonucu tekrar ölç. | [07c · Modifier sırası](04-layout.md#lesson-07c) |
| Ters çevrilen listede yanlış ürün açık. | Notebook'u aç, listeyi ters çevir. Sırasıyla konumu ve ürün kimliğini kaydet. Aynı işlemi iki sürümde çalıştır. | [08a · Konum](05-lists.md#lesson-08a) → [08b · Ürün kimliği](05-lists.md#lesson-08b) |
| Son favoriyi kaldırınca kullanıcı boş ekranda kalıyor. | Sorguyu temizle, filtreyi kapat. Üç ürün dönüyorsa kaynak veri sağlamdır. Filtreye erişilemiyorsa filtre satırının boşluk koşuluna dahil edilip edilmediğine bak. | [Katalog ödevi](../../homework/03-catalog/README.tr.md) |
| Aynı metin ekranda kalıyor ama Logcat satırları değişiyor. | Ebeveyni aynı liste nesnesiyle iki kez, aynı içerikli yeni nesneyle iki kez yenile. İlk çizim kaydını ayrı tut. Rapor atlama olasılığını, SideEffect kaydı o çalıştırmada uygulanmış işi gösterir. | [10a · Derleyici ve Logcat](07-runtime.md#lesson-10a) |

**Çözümlü deney kaydı.** 10b'de başlangıç stoğu 10. İşlem taslak içinde 2 eklemek. İç okuma 12, apply öncesi dış okuma 10, apply sonrası dış okuma 12. Aynı deneyi bir kez daha yaparsan beklenen sıra 14, 12, 14 olur. Her okumayı kaynakta işaretle. Böylece “UI eski değeri gösteriyor” gözlemini hangi bağlamın hangi değeri gördüğüne indirgersin. [Snapshot deneyi](07-runtime.md#lesson-10b)
