# TextSeek

TextSeek is an Android app that finds words in whatever you point your camera at. Tell it what
to look for, and it outlines each match on the camera screen as you move the phone. Text recognition
runs on the device, so images never leave your phone.

|                                           Group Search                                            |                                               Quick Search                                               |
|:-------------------------------------------------------------------------------------------------:|:--------------------------------------------------------------------------------------------------------:|
| <img src="./store-assets/screen-recording-group.gif" alt="Demo GIF - Group Search" width="300" /> | <img src="./store-assets/screen-recording-quick-search.gif" alt="Demo GIF - Quick Search" width="300" /> |

## What it's good for

TextSeek helps when you're looking for one thing in a lot of text, for example:

- A book title or author on a crowded shelf
- Your name on a seating chart, class list, or results board
- A street or shop name on signs as you walk past
- A product name on a store shelf
- A label on a stack of boxes, folders, or binders

Recognition can miss or misread words in dim light, small print, or unusual fonts, so a word
without a highlight may still be there.

## Features

- Save searches you use often and sort them into groups, each with its own highlight color.
  Turning a group on runs all of its searches at once.
- Start a Quick Search from the camera screen for a one-off search you don't want to save.
- Searches ignore case unless you make them case-sensitive, and they match anywhere in a line,
  so `art` also finds `start`.
- Reads one script at a time: Latin, Chinese, Devanagari, Japanese, or Korean. You pick the script
  during setup and can change it in Settings.
- The flashlight and zoom help with dim or distant text.
- Export your settings to a backup file and import them onto another phone.

## Install

### Obtainium

<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/ascolith/TextSeek"><img src="designs/badges/badge_obtainium.png" alt="Get it on Obtainium" height="80"></a>

The badge opens [Obtainium](https://github.com/ImranR98/Obtainium) with TextSeek ready to add,
and Obtainium then keeps it updated.

### APK from GitHub Releases

1. On your phone, open the [latest release](https://github.com/ascolith/TextSeek/releases/latest).
2. Under **Assets**, tap `TextSeek-v<version>.apk` to download it.
3. Open the downloaded file. If Android asks, allow your browser or file manager to install
   unknown apps, then tap **Install**.

An APK installed this way doesn't update itself. To update, install the newer APK from the latest
release over the old one. Your settings are kept.

### Verify the signing certificate

Release APKs are signed with this certificate. Check it with
[AppVerifier](https://github.com/soupslurpr/AppVerifier), or with
`apksigner verify --print-certs <apk>` from the Android SDK build-tools. The package name and
SHA-256 fingerprint are:

```
com.ascolith.textseek
7A:60:5D:15:81:00:A7:C9:CF:46:1B:7C:7F:4A:FD:4D:14:AB:4A:DE:DA:A7:C1:50:E7:55:28:99:7F:60:23:6C
```

## Support

<a href='https://ko-fi.com/T6G62BIJGM' target='_blank'><img height='36' style='border:0px;height:36px;' src='https://storage.ko-fi.com/cdn/kofi6.png?v=6' border='0' alt='Support TextSeek on Ko-fi' /></a>