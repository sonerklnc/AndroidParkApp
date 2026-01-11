# 🅿️ İSPARK Otopark Uygulaması

Modern ve kullanıcı dostu bir Android uygulaması ile İstanbul'daki İSPARK otoparklarının anlık doluluk oranlarını ve boş kapasite bilgilerini görüntüleyin.

## 📱 Özellikler

- **Anlık Otopark Bilgileri**: Tüm İSPARK otoparklarının güncel doluluk oranlarını görüntüleyin
- **Detaylı Bilgi**: Her otopark için kapasite, boş yer, çalışma saatleri ve tarife bilgileri
- **Arama ve Filtreleme**: Otopark adı, ilçe veya park tipine göre arama yapın
- **Modern UI/UX**: Jetpack Compose ile geliştirilmiş şık ve modern arayüz
- **Renkli Durum Göstergeleri**: 
  - 🟢 Yeşil: %50'den fazla boş yer
  - 🟠 Turuncu: %20-50 arası boş yer
  - 🔴 Kırmızı: %20'den az boş yer
- **Canlı Veriler**: İBB API'sinden gerçek zamanlı veri çekimi
- **Kullanıcı Dostu Tasarım**: Sade ve anlaşılır bilgi sunumu

## 🛠️ Teknolojiler

- **Kotlin**: Programlama dili
- **Jetpack Compose**: Modern UI framework
- **Material Design 3**: Modern tasarım sistemi
- **Retrofit**: HTTP client ve API entegrasyonu
- **Gson**: JSON parsing
- **Coroutines & Flow**: Asenkron işlemler
- **ViewModel**: MVVM mimarisi
- **Navigation Compose**: Ekran geçişleri
- **OkHttp**: HTTP logging ve interceptor

## 📖 Kullanım

1. **Ana Ekran**: Uygulama açıldığında tüm İSPARK otoparklarının listesi görüntülenir
2. **Arama**: Üst kısımdaki arama çubuğunu kullanarak otopark arayabilirsiniz
3. **Filtreleme**: Sağ üstteki filtre ikonu ile ilçeye göre filtreleme yapabilirsiniz
4. **Yenileme**: Sağ üstteki yenile ikonu ile verileri güncelleyebilirsiniz
5. **Durum İndikatörleri**: Her kartın sağındaki renkli badge ile boş yer sayısını ve durumu görüntüleyin

## 🔌 API Bilgisi

Uygulama İstanbul Büyükşehir Belediyesi'nin açık API'sini kullanmaktadır:

- **Base URL**: `https://api.ibb.gov.tr/`
- **Otopark Listesi**: `GET /ispark/Park`
- **Otopark Detayı**: `GET /ispark/ParkDetay?id={parkId}`

Daha fazla bilgi için: [İBB Açık Veri Portalı](https://data.ibb.gov.tr/)

## 📦 Proje Yapısı

```
app/
├── src/main/
│   ├── java/com/example/parkappandroid/
│   │   ├── data/
│   │   │   ├── api/          # API servisleri
│   │   │   ├── model/        # Veri modelleri
│   │   │   └── repository/   # Veri katmanı
│   │   ├── ui/
│   │   │   ├── components/   # UI bileşenleri
│   │   │   ├── screens/      # Ekranlar
│   │   │   ├── theme/        # Tema ve renkler
│   │   │   └── viewmodel/    # ViewModel'ler
│   │   ├── navigation/       # Navigation yapısı
│   │   └── MainActivity.kt   # Ana aktivite
│   └── res/                  # Kaynaklar
```

## 🎨 Ekran Görüntüleri

_Uygulama ekran görüntüleri eklenecek_

## 🔒 İzinler

Uygulama aşağıdaki izinleri kullanır:

- `INTERNET`: API'den veri çekmek için
- `ACCESS_NETWORK_STATE`: Ağ durumunu kontrol etmek için

## 📄 Lisans

Bu proje [MIT Lisansı](LICENSE) altında lisanslanmıştır.

## 👤 Yazar

**Senin Adın**

- GitHub: [@kullanici-adi](https://github.com/kullanici-adi)

## 🤝 Katkıda Bulunma

1. Fork edin
2. Feature branch oluşturun (`git checkout -b feature/amazing-feature`)
3. Değişikliklerinizi commit edin (`git commit -m 'Add some amazing feature'`)
4. Branch'inizi push edin (`git push origin feature/amazing-feature`)
5. Pull Request oluşturun

## ⭐ Yıldız Verin

Bu projeyi beğendiyseniz, yıldız vermeyi unutmayın! ⭐

## 📝 Notlar

- Uygulama İBB'nin açık API'sini kullanmaktadır
- Veriler gerçek zamanlı olarak güncellenmektedir
- İnternet bağlantısı gereklidir
- Uygulama İstanbul'daki İSPARK otoparklarını göstermektedir

## 🐛 Bilinen Sorunlar

Henüz bilinen bir sorun yoktur. Sorun bulursanız [Issues](https://github.com/kullanici-adi/ParkAppAndroid/issues) bölümünden bildirebilirsiniz.

## 📞 İletişim

Sorularınız için issue açabilir veya e-posta gönderebilirsiniz.

---

⭐ Bu projeyi beğendiyseniz yıldız vermeyi unutmayın!



<img width="298" height="661" alt="image" src="https://github.com/user-attachments/assets/3529663c-25a2-40b6-ae86-1cc60bb2c127" />
