<p align="center">
  <img src="docs/turkmesh_banner.jpg" alt="TurkMesh Banner" width="780" />
</p>

<h1 align="center">TurkMesh Android</h1>

<p align="center">
  <strong>Türkiye için %100 Türkçe, internet ve baz istasyonu olmadan çalışan açık kaynaklı LoRa Mesh haberleşme uygulaması</strong>
</p>

<p align="center">
  <a href="https://aytacsunar.github.io/turkmesh/"><img src="https://img.shields.io/badge/Web%20Sitesi-TurkMesh-c8102e?style=for-the-badge" alt="Web Sitesi" /></a>
  <a href="https://aytacsunar.github.io/turkmesh/gizlilik-politikasi.html"><img src="https://img.shields.io/badge/Gizlilik-Sıfır%20Takip-0f766e?style=for-the-badge" alt="Gizlilik" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/Lisans-GPL--3.0-1d4ed8?style=for-the-badge" alt="GPL-3.0" /></a>
  <img src="https://img.shields.io/badge/Frekans-EU__868%20%7C%20TA__Mesh-334155?style=for-the-badge" alt="EU_868 TA_Mesh" />
  <img src="https://img.shields.io/badge/Android-8.0%2B%20(API%2026%2B)-15803d?style=for-the-badge" alt="Android 8.0+" />
</p>

---

## TurkMesh Nedir?

**TurkMesh**, resmi açık kaynaklı [Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android) projesi üzerine Türkiye kullanıcıları ve acil durum / doğa / amatör telsiz toplulukları için özel olarak geliştirilmiş bir Android uygulamasıdır.

Telefonunuzu Bluetooth (BLE), USB veya Wi-Fi (TCP) üzerinden düşük maliyetli bir **LoRa (868 MHz SX1262 / SX1276)** telsiz modülüne bağlayarak **internet, GSM hattı veya baz istasyonu olmadan** kilometrelerce uzağa şifreli mesaj, konum ve acil durum çağrısı göndermenizi sağlar.

---

## Öne Çıkan Özellikler

| Özellik | Açıklama |
| :--- | :--- |
| **%100 Türkçe Arayüz** | 2.499 ana metin, 26 çoğul ifade, **651 radyo/cihaz ayar açıklaması** ve ana ekran widget'larının tamamı doğal Türkçeye çevrildi. |
| **Tek Tık `TA_Mesh` Kurulumu** | Ayarlar ekranındaki tek butonla bağlı cihaza **EU_868 + MEDIUM_FAST + Hop: 3 + Kanal 0: TA_Mesh** ayarlarını otomatik uygular (*Saf RF* veya *Gateway MQTT* seçimiyle). |
| **Tek Tuş `ACİL SOS`** | 2 aşamalı onay penceresiyle GPS koordinatınızı, pil yüzdenizi ve isteğe bağlı kısa notunuzu tek LoRa paketinde Kanal 0'dan tüm yakındaki düğümlere yayınlar. |
| **Çevrimdışı Kurulum Rehberi** | Uygulama içine gömülü **13 adım adım makale ve 13 bağlantı şeması** (uçak modunda / internetsiz sahada bile açılır). |
| **Sade Mod / Uzman Modu** | Varsayılan **Sade Mod** ile 11 aşırı teknik modül, Debug Panel, TAK ve DFU gizlenir; isteyenler tek anahtarla **Uzman Modu**'nu açabilir. |
| **Yan Yana Kurulum** | Paket kimliği `org.turkmesh.app` olduğu için telefonunuzdaki resmi Meshtastic uygulamasıyla çakışmadan birlikte kullanılabilir. |
| **Sıfır Takip & Reklam** | Hiçbir analitik, reklam veya bulut takip kodu içermez. Tüm veriler yalnızca kendi telefonunuzda saklanır. |

---

## Türkiye Standart Radyo Ayarları (`TA_Mesh`)

Uygulama içindeki **Tek Tık Türkiye Kurulumu** cihazınıza şu standart parametreleri otomatik yazar:

| Parametre | Değer | Açıklama |
| :--- | :--- | :--- |
| **Bölge (`Region`)** | `EU_868` | Türkiye / Avrupa 868 MHz lisanssız ISM bandı |
| **Modem Preset** | `MEDIUM_FAST` | Türkiye `TA_Mesh` topluluk standardı (yüksek kapasite + iyi menzil) |
| **Sıçrama (`Hop Limit`)** | `3` | Dengeli mesh yayılımı |
| **Kanal 0 Adı** | `TA_Mesh` | Açık topluluk kanalı (PSK: Boş) |
| **MQTT Uyumluluğu** | `ignore_mqtt = false`, `ok_to_mqtt = true` | Yerel ağ geçitleri üzerinden gelen paketleri görür |
| **Kanal 0 Uplink / Downlink** | **Saf RF:** Kapalı • **Gateway:** Açık | Taşınabilir / güneş enerjili cihazlar için *Saf RF* önerilir |

---

## Gömülü Çevrimdışı Kurulum Rehberi (13 Şema)

Uygulama içinde **Ayarlar → Kurulum Rehberi** butonuna basarak internet olmadan erişebileceğiniz rehberler:

1. **NodeMCU ESP-32S (BGZ5 / BGZ6) ↔ LTR28RSH8 / NTR08RSH8** *(9 kablo, +20 dBm, Wi-Fi/MQTT)*
2. **Pro Micro nRF52840 ↔ NTR08RSH8 (868 MHz)** *(~12 mA ultra düşük güç, tek pille 7–10 gün)*
3. **Pro Micro nRF52840 ↔ Seeed Wio-SX1262 (113010003)** *(1.8V TCXO, +22 dBm, RXEN pini dahil)*
4. **Pro Micro nRF52840 Gerçek Pil Ölçümü (2× 100kΩ)** *(ADC Pin `031`, `ADC Multiplier = 2.02`)*
5. **ESP32 + TP4056 + 18650 + MT3608 (5.0V) Mini UPS Besleme**
6. **ESP32-32D (38-Pin) ↔ NTR08RSH8 (Resmi DIY v1 Pinout)**
7. **ESP32 ↔ AI-Thinker Ra-02 (SX1278 — 433 MHz Bandı)**
8. **Ekonomik Balkon / Bahçe Solar nRF52840 İstasyonu** *(6V 2–3W panel + 2× 18650 → 15–18 gün güneşsiz)*
9. **365 Gün Kaya Gibi Çatı / Dağ Rölesi (nRF52840)** *(6V 5–6W + CN3791 MPPT + 4× 18650 → 30–35 gün güneşsiz)*
10. **ESP-32S 12V Solar İstasyonu** *(12V 10–20W panel + 10A PWM + 12V 7Ah akü + LM2596 5V Buck)*
11. **Tam Sistem Master Şeması** *(Hepsi bir arada çatı / saha istasyonu)*
12. **Rölesiz +20 dBm Güç & Brownout Koruma Katı**
13. **TP4056 + NE555 Sabah Güneş Reset (Watchdog) Devresi** *(Gece pilden 0 mA tüketim)*

---

## İndirme ve Kurulum

- **Web Sayfası:** https://aytacsunar.github.io/turkmesh/
- **GitHub Actions (APK / AAB):** [Actions Sekmesi](https://github.com/aytacsunar/turkmesh/actions)
- **Paket Kimliği:** `org.turkmesh.app`

### Android Cihaza Kurulum (APK)
1. En güncel **Release** veya **Debug** APK dosyasını indirin.
2. Android'de *"Bilinmeyen uygulamalara izin ver"* onayını verip kurun.
3. Uygulamayı açın, Bluetooth/USB ile LoRa cihazınızı bağlayın ve **Ayarlar → TA_Mesh Saf RF** butonuna basarak 10 saniyede ağa katılın.

---

## Son Güncellemeler (Sürüm Notları)

### `v1.0.0` — İlk Yayın Hazırlığı
- **Sade Mod / Uzman Modu:** Acemi kullanıcılar için karmaşık 11 niş modül, TAK Server, Debug Panel, DFU ve yedekleme araçları varsayılan olarak gizlendi; Ayarlar'daki **Uzman Modu** anahtarıyla istenildiğinde açılabiliyor.
- **Harita Temizliği:** Çalışmayan uygulama içi harita sekmesi, düğüm detayındaki gömülü harita ve konum geçmişi harita butonu kaldırıldı *(GPS koordinatları üzerinden telefondaki harita uygulamasına geçiş ve Pusula korundu)*.
- **%100 Türkçe Arayüz:** `strings.xml` (2.499 metin + 26 çoğul), `schema_strings.xml` (651 radyo/cihaz ayar açıklaması) ve ana ekran widget'larının tamamı Türkçeleştirildi.
- **Tek Tık `TA_Mesh` & `ACİL SOS`:** Ayarlar ekranına `EU_868 / MEDIUM_FAST / TA_Mesh` hızlı kurulumu (Saf RF & Gateway MQTT) ve 2 aşamalı onaylı GPS + pil yüzdeli Acil SOS yayını eklendi.
- **Gömülü Çevrimdışı Kurulum Rehberi:** 13 donanım bağlantı makalesi ve yüksek çözünürlüklü PNG şeması uygulamanın içine çevrimdışı olarak eklendi.
- **Marka, Web & Mağaza Varlıkları:** Özgün Ay-Yıldız Mesh uygulama ikonu (`372×310` büyütülmüş), `512×512` Play Store ikonu, `1024×500` özellik grafiği, GitHub Pages tanıtım sayfası ve Gizlilik Politikası yayına alındı.

---

## Yerel Derleme (Geliştiriciler İçin)

Gereksinimler: **JDK 21** ve **Android SDK 37.2**

```bash
# Test APK
./gradlew :androidApp:assembleFdroidDebug -Pmeshtastic.disableAbiSplits=true -Dorg.gradle.isolated-projects=false

# Release AAB + APK
./gradlew :androidApp:bundleFdroidRelease :androidApp:assembleFdroidRelease -Pmeshtastic.disableAbiSplits=true -Dorg.gradle.isolated-projects=false
```

---

## Gizlilik & Lisans

- **Gizlilik Politikası:** https://aytacsunar.github.io/turkmesh/gizlilik-politikasi.html
- **Lisans:** Bu proje resmi [Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android) kaynak kodu üzerine **GNU General Public License v3.0 (GPL-3.0)** kapsamında geliştirilmiştir. Detaylar için [LICENSE](LICENSE) dosyasına bakın.
- **İletişim & Geri Bildirim:** `aytacsunar@gmail.com` veya [GitHub Issues](https://github.com/aytacsunar/turkmesh/issues)
