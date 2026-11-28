# Sfondo Video — progetto Android

App Android essenziale in Kotlin: permette di scegliere un file video dalla galleria e di aprire il selettore ufficiale degli sfondi animati di Android. Il video viene riprodotto in loop, senza audio.

## Aprire e creare l'APK
1. Installa Android Studio.
2. Apri la cartella `VideoWallpaperAndroid` con **Open**.
3. Attendi la sincronizzazione Gradle e installa l'eventuale Android SDK richiesto (compileSdk 35).
4. Collega un telefono Android con debug USB attivo oppure crea un emulatore.
5. Seleziona **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. Installa l'APK generato. Apri **Sfondo Video**, premi **Scegli video**, seleziona un MP4 e poi **Imposta come sfondo**.

## Note
- Richiede Android 6.0 (API 23) o successivo.
- Il selettore Android permette di scegliere dove applicare lo sfondo; la disponibilità della schermata di blocco dipende dal produttore e dalla versione Android.
- Il video è silenziato e ripetuto in loop.
- Il file video non è incluso nell'app: si sceglie dalla galleria ogni volta che si desidera cambiarlo.
