# FakeVolSpotify

A simple Xposed module (`com.fakevol.spotify`) that spoofs the media volume reported to **Spotify** to **~70%** while your actual system volume stays muted (`0`) or low (`1`).

## How It Works
Hooks read-only volume APIs only inside `com.spotify.music`:
- `AudioManager.getStreamVolume`
- `AudioManager.isStreamMute`
- `Intent.getIntExtra` (`EXTRA_VOLUME_STREAM_VALUE`)
- `Settings.System.getInt` (`volume_music*`)

It **never** changes your real system volume.

## Requirements
- Android 8.0+ (API 26+)
- Root + **Vector** or **LSPosed** (Xposed API 82 support)

## Usage
1. Install the APK from **Releases**.
2. Enable **FakeVolSpotify** in Vector/LSPosed.
3. Select only **Spotify (`com.spotify.music`)** in scope.
4. Force stop and reopen Spotify.

## License
MIT License

---

# FakeVolSpotify (Türkçe)

Telefonun gerçek sesi kapalı (`0`) veya kısık (`1`) iken **Spotify**'a medya sesini **~%70** olarak bildiren basit bir Xposed modülü (`com.fakevol.spotify`).

## Nasıl Çalışır?
Sadece `com.spotify.music` içinde okuma amaçlı ses metotlarını kancalar (`getStreamVolume`, `isStreamMute`, `getIntExtra`, `Settings.System.getInt`). Gerçek sistem sesini **asla** değiştirmez.

## Gereksinimler
- Android 8.0+ (API 26+)
- Root + **Vector** veya **LSPosed** (Xposed API 82 desteği)

## Kurulum
1. **Releases** bölümünden APK'yı indirip kur.
2. Vector/LSPosed içinden **FakeVolSpotify** modülünü aktif et.
3. Kapsamdan sadece **Spotify (`com.spotify.music`)** uygulamasını seç.
4. Spotify'ı zorla durdurup yeniden aç.

## Lisans
MIT Lisansı
