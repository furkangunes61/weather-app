# 🌤️ Weather App

**Spring Boot** ile geliştirilmiş, [OpenWeatherMap](https://openweathermap.org/) API'sinden anlık hava durumu verisi çeken RESTful bir hava durumu uygulamasıdır.

## ✨ Özellikler

- 🔍 **Şehir bazlı hava durumu sorgulama** — Şehir adına göre güncel hava durumu bilgisi
- 🌡️ **Detaylı hava bilgisi** — Sıcaklık, hissedilen sıcaklık, nem, rüzgar hızı ve açıklama
- 🇹🇷 **Türkçe dil desteği** — Hava durumu açıklamaları Türkçe olarak döner
- ⚠️ **Hata yönetimi** — Geçersiz şehir adları için özel exception ve uygun HTTP durum kodları
- 📐 **Temiz mimari** — Controller → Service → Client katmanlı yapı

## 🛠️ Kullanılan Teknolojiler

| Teknoloji | Versiyon | Açıklama |
|---|---|---|
| Java | 17 | Programlama dili |
| Spring Boot | 4.0.2 | Uygulama framework'ü |
| Spring Web MVC | — | REST API katmanı |
| Lombok | — | Tekrarlayan kod azaltımı |
| Maven | — | Build ve bağımlılık yönetimi |
| OpenWeatherMap API | 2.5 | Harici hava durumu veri kaynağı |

## 📁 Proje Yapısı

```
src/main/java/com/furkangunes/weatherapp/
├── WeatherAppApplication.java         # Spring Boot giriş noktası
├── config/
│   └── AppConfig.java                 # RestTemplate bean tanımı
├── controller/
│   └── WeatherController.java         # REST endpoint tanımları
├── service/
│   ├── WeatherService.java            # Servis arayüzü
│   └── impl/
│       └── WeatherServiceImpl.java    # İş mantığı implementasyonu
├── client/
│   └── WeatherApiClient.java          # OpenWeatherMap API istemcisi
├── dto/
│   ├── WeatherResponse.java           # Sadeleştirilmiş yanıt DTO'su
│   └── OpenWeatherResponse.java       # Ham API yanıt eşlemesi
└── exception/
    ├── CityNotFoundException.java     # Özel 404 exception
    └── GlobalExceptionHandler.java    # Global hata yöneticisi
```

## 🚀 Kurulum

### Gereksinimler

- **Java 17** veya üzeri
- **Maven 3.8+**
- **OpenWeatherMap API anahtarı** — [Ücretsiz edinin](https://home.openweathermap.org/api_keys)

### Adımlar

1. **Projeyi klonlayın**

   ```bash
   git clone https://github.com/furkangunes61/weather-app.git
   cd weather-app
   ```

2. **API anahtarınızı ortam değişkeni olarak ayarlayın**

   ```bash
   # Linux / macOS
   export WEATHER_API_KEY=api_anahtariniz

   # Windows (PowerShell)
   $env:WEATHER_API_KEY="api_anahtariniz"
   ```

3. **Uygulamayı çalıştırın**

   ```bash
   ./mvnw spring-boot:run
   ```

   Sunucu `http://localhost:8080` adresinde başlayacaktır.

## 📡 API Kullanımı

### Şehre Göre Hava Durumu Sorgulama

```
GET /api/weather?city={sehirAdi}
```

| Parametre | Tip | Zorunlu | Açıklama |
|---|---|---|---|
| `city` | `string` | ✅ | Şehir adı (örn: `Istanbul`) |

#### ✅ Başarılı Yanıt (200 OK)

```json
{
  "city": "Istanbul",
  "temperature": 12.5,
  "feelsLike": 10.3,
  "humidity": 72,
  "windSpeed": 5.14,
  "description": "parçalı bulutlu"
}
```

| Alan | Tip | Açıklama |
|---|---|---|
| `city` | `string` | Şehir adı |
| `temperature` | `double` | Güncel sıcaklık (°C) |
| `feelsLike` | `double` | Hissedilen sıcaklık (°C) |
| `humidity` | `int` | Nem oranı (%) |
| `windSpeed` | `double` | Rüzgar hızı (m/s) |
| `description` | `string` | Hava durumu açıklaması (Türkçe) |

#### ❌ Hata Yanıtı (404 Not Found)

```
Ankara şehri bulunamadı.
```

Belirtilen şehir bulunamadığında döner.

## 🧪 Örnek Kullanım

```bash
# cURL
curl "http://localhost:8080/api/weather?city=Istanbul"

# HTTPie
http GET localhost:8080/api/weather city==Istanbul
```
