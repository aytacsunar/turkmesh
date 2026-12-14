<p align="center">
  <img src="docs/turkmesh_banner.jpg" alt="TurkMesh Logo" width="760" />
</p>

<h1 align="center">TurkMesh Android</h1>
<p align="center">
  <strong>Türkiye için %100 Türkçe, çevrimdışı LoRa Mesh haberleşme uygulaması (Meshtastic GPL-3.0 tabanlı)</strong>
</p>

---

## Öne Çıkan Özellikler
- **%100 Türkçe Arayüz:** 2.500+ metin ve çoğul ifadenin tamamı doğal Türkçeye çevrildi.
- **Tek Tık Türkiye (`TA_Mesh`) Kurulumu:** Bağlı nRF52840 / ESP32 cihazına tek dokunuşla `EU_868`, `MEDIUM_FAST`, `Hop: 3` ve `Kanal 0: TA_Mesh` ayarlarını uygular (*Saf RF* ve *Gateway MQTT* modları).
- **Tek Tuş `ACİL SOS`:** 2 aşamalı onay penceresiyle GPS koordinatı, pil yüzdesi ve isteğe bağlı kısa notu Kanal 0'dan tek LoRa paketinde yayınlar.
- **Çevrimdışı Kurulum Rehberi (13 Makale + 13 Şema):** Pro Micro nRF52840, NodeMCU ESP-32S, solar balkon ve 365 gün çatı rölesi şemaları internetsiz olarak uygulamanın içinde gömülüdür.
- **Yan Yana Kurulum:** Paket kimliği `org.turkmesh.app` olduğu için resmi Meshtastic uygulamasıyla çakışmadan aynı telefonda çalışır.

## APK İndirme & Derleme
Her commit sonrasında **GitHub Actions → Build TurkMesh Android APK** akışı Google Play gerektirmeyen **F-Droid / OpenStreetMap** uyumlu APK'yı otomatik üretir.

## Lisans
Bu proje resmi [Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android) kaynak kodu üzerine **GNU General Public License v3.0 (GPL-3.0)** kapsamında geliştirilmiştir.
