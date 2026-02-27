# UAssetGUI Mobile Mimari Tasarımı

## Amaç
Bu tasarım, masaüstü UAssetGUI'nin güçlü UAsset/UEXP okuma-düzenleme deneyimini mobil platformlara taşımak için hazırlanmıştır. Uygulama adı **UAssetGUI**'dir ve uygulamaya erişim yalnızca panel tabanlı **key doğrulama** ile sağlanır.

## Platform Stratejisi (Tam Platformlar Arası)
- **UI Katmanı:** Android (XML tabanlı ekranlar) + iOS eşleniği (aynı domain/use-case katmanı).
- **Paylaşılan çekirdek:** C# `UAssetEditor` kütüphanesi native bridge (gRPC/FFI) ile mobil çekirdeğe bağlanır.
- **Dosya modeli:** `.uasset` + `.uexp` çift dosya zorunluluğu.

## Modüler Ekranlar
1. **LoginActivity / activity_login.xml**
   - Key giriş alanı
   - Panel doğrulama butonu
   - Doğrulama olmadan uygulama modülleri kilitli
2. **MainActivity / activity_main.xml**
   - Proje listesi
   - Dosya seti ekleme (UAsset + UEXP birlikte)
   - Senkronizasyon, yedekleme, şifreleme, geçmiş
3. **EditorActivity / activity_editor.xml**
   - Satır numaralı editör
   - Syntax highlight
   - Undo/Redo
   - Version snapshot geçmişi
   - Canlı önizleme paneli

## Güvenlik ve Giriş
- Uygulama açılışında token yoksa sadece login ekranı erişilebilir.
- Kullanıcı yalnızca **key** girer.
- Key, `panel.com.tr` benzeri bir endpoint'e gönderilerek doğrulanır.
- Başarılı doğrulama sonrası kısa süreli erişim bileti güvenli depoya yazılır.
- Key başarısızsa uygulama ana akışı açılmaz.

## UAsset + UEXP Bağımlılık Kuralları
- UAsset tek başına açılamaz.
- UEXP tek başına açılamaz.
- `AssetPairValidator` ile çift dosya doğrulaması yapılır.
- Editör, `AssetSession` içinde iki dosyayı birlikte yönetir.

## Premium Özellik Paketi
- Dinamik karanlık/beyaz tema
- Mor/parlak mavi/kırmızı/beyaz marka paleti
- Çoklu proje workspace
- Şifreli yerel depolama (AES-GCM)
- Bulut senkronizasyonu (çatışma çözümü + sürüm numarası)
- Snapshot bazlı sürüm kontrolü
- Gelişmiş dosya geçmişi (kullanıcı, zaman, diff özeti)

## Teknik Katmanlar
- `auth`: key doğrulama, session yönetimi
- `main`: proje ve dosya seti yönetimi
- `editor`: parse, edit, highlight, undo/redo, live preview
- `sync`: yedekleme/senkron
- `security`: encryption/decryption
- `data`: repository + local/remote datasource

## API Örnekleri
- `POST /api/mobile/key/verify` `{ "key": "XXXX-XXXX" }`
- `GET /api/mobile/session/status`
- `POST /api/mobile/sync/push`
- `POST /api/mobile/sync/pull`

## UX İlkeleri
- Kritik eylemlerde doğrulama + geri alma
- Her kayıt sonrası diff özeti
- Uzun süren işlemlerde progress + iptal
- Kaydırma alanları, açılır menüler, modern motion animasyonları

## Not
Bu doküman, üretim geçişi için temel mimariyi ve ekran ayrımını hazırlar. Kotlin/Swift implementasyonları aynı domain sözleşmesini takip ederek birebir davranış üretir.
