# Deney ve hata ayıklama rehberi

[Öğrenme yolları](paths.md) · [English](../en/debugging.md)

Önce başlangıç değerini yaz. Tek bir işlem yap ve beklediğin sonuçla ekranda gördüğünü karşılaştır. Aşağıdaki deneyler, aynı belirtiye yol açabilecek farklı nedenleri ayırt etmene yardımcı olur.

| Gözlem | Ayırt edici deney | Kodda bakılacak yer |
|---|---|---|
| Alanın değeri değişiyor ama ekrandaki sayı aynı kalıyor. | Sıradan alana iki kez, gözlemlenen değere bir kez yaz. Son dokunuşta etiketler 2 ve 1 oluyorsa sıradan nesne saklanmış, ancak o alana yapılan ilk iki yazma ekranı güncellememiştir. | [05a · Saklamak ve gözlemlemek](02-composition.md#lesson-05a) |
| Üst sayaç gizleyip gösterince sıfırlanıyor. | Üstü 3, altı 1 yap. Yalnızca üst çağrıyı kaldır. Alt hâlâ 1 ise tüm ekran sıfırlanmamıştır. Korunacak değeri koşulun üstünde saklamayı dene. | [04b · Çağrının ömrü](02-composition.md#lesson-04b) |
| Rozet doğru yerde ama kartın kenarı tıklanmıyor. | İki örnekte önce merkeze, sonra renkli kenara dokun. Yalnız kenarda fark varsa clickable ile padding sırasını değiştir ve sonucu tekrar ölç. | [07c · Modifier sırası](04-layout.md#lesson-07c) |
| Ters çevrilen listede yanlış ürün açık. | Notebook kartını aç, listeyi ters çevir. Sırasıyla konumu ve ürün kimliğini kaydet. Aynı işlemi iki sürümde çalıştır. | [08a · Konum](05-lists.md#lesson-08a) → [08b · Ürün kimliği](05-lists.md#lesson-08b) |
| Son favori kaldırılınca kullanıcı boş listeden çıkamıyor. | Arama alanını temizleyip filtreyi kapat. Üç ürün geri gelirse kaynak liste korunmuştur. Filtreyi kapatamıyorsan filtre satırının yalnızca sonuç varken gösterilip gösterilmediğine bak. | [Katalog ödevi](../../homework/03-catalog/README.tr.md) |
| Aynı metin ekranda kalıyor ama Logcat satırları değişiyor. | Ebeveyni aynı liste nesnesiyle iki kez, aynı içerikli yeni nesneyle iki kez yenile. İlk çizim kaydını ayrı tut. Rapor atlama olasılığını, SideEffect kaydı o çalıştırmada uygulanmış işi gösterir. | [10a · Derleyici ve Logcat](07-runtime.md#lesson-10a) |

**Bir denemenin sonucu.** 10b dersinde başlangıçtaki stok 10’dur. Taslakta iki birim eklediğinde taslağın içinde 12 okursun. Dışarıdaki kod `apply()` çağrısından önce 10, sonra 12 okur. İkinci denemede sırasıyla 14, 12 ve 14 görmelisin. Bu üç okumayı kodda bulup hangi değerin nerede görünür olduğunu kontrol et. [Snapshot deneyi](07-runtime.md#lesson-10b)
