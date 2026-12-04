INTERVAL TIMER – ANDROID PROJEKAT

Ovo je Android Studio projekat koji pakuje postojeći tajmer u Android aplikaciju.

Šta je uključeno:
- postojeći izgled i funkcije tajmera;
- Android WebView sa uključenim JavaScript-om i localStorage čuvanjem podešavanja;
- nativno Android zaključavanje ekrana uključenim dok je sesija aktivna (uključujući pauzu), uz gašenje pri Reset svega;
- dozvola za vibraciju.

KAKO NAPRAVITI APK:
1. Instaliraj Android Studio na Windows računar.
2. Raspakuj ZIP.
3. U Android Studio izaberi File > Open i otvori folder IntervalTimerAndroid.
4. Sačekaj Gradle Sync i instalaciju traženih Android SDK komponenti ako ih Android Studio zatraži.
5. Izaberi Build > Build Bundle(s) / APK(s) > Build APK(s).
6. APK će biti u app/build/outputs/apk/debug/app-debug.apk.

Za instalaciju na telefon prebaci app-debug.apk na telefon i otvori ga. Android može tražiti dozvolu za instalaciju aplikacija iz tog izvora.

Napomena: Ovo je početni debug APK projekat. Pre objavljivanja u prodavnici treba napraviti potpisani release APK/AAB.
