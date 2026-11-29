# TextSeek

## Install

### Obtainium

<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/ascolith/TextSeek"><img src="designs/badges/badge_obtainium.png" alt="Get it on Obtainium" height="80"></a>

The badge opens [Obtainium](https://github.com/ImranR98/Obtainium) with TextSeek ready to add,
and Obtainium then keeps it updated.

### APK from GitHub Releases

1. On your phone, open the [latest release](https://github.com/ascolith/TextSeek/releases/latest).
2. Under **Assets**, tap `TextSeek-<version>.apk` to download it.
3. Open the downloaded file. If Android asks, allow your browser or file manager to install
   unknown apps, then tap **Install**.

An APK installed this way doesn't update itself. To update, install the newer APK from the latest
release over the old one. Your settings are kept.

### Verify the signing certificate

Release APKs are signed with this certificate. Check it with
[AppVerifier](https://github.com/soupslurpr/AppVerifier), or with
`apksigner verify --print-certs <apk>` from the Android SDK build-tools:

```
com.ascolith.textseek
7A:60:5D:15:81:00:A7:C9:CF:46:1B:7C:7F:4A:FD:4D:14:AB:4A:DE:DA:A7:C1:50:E7:55:28:99:7F:60:23:6C
```
