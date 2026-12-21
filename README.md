# Tempo Saat 1.0 (örnek)

Kotlin ile hazırlanmış, çevrimdışı ve hesapsız bir Android saat uygulaması örneği.

## Özellikler
- Alarm ekleme (Android kesin alarm izni ister)
- Kronometre başlatma, duraklatma ve sıfırlama
- Uygulama açıkken çalışan geri sayım sayacı

Uygulama ağ izni veya izleme SDK'sı kullanmaz. Android Studio kullanmadan APK üretmek için `.github/workflows/build-apk.yml` GitHub Actions iş akışı eklendi. GitHub'da proje deposuna yüklendikten sonra Actions sekmesinden **Build Android APK → Run workflow** çalıştırılır. Tamamlanınca işin sayfasındaki **Artifacts** bölümünden `TempoSaat-debug-apk` indirilir.
