# Creare l'APK usando soltanto il telefono

Questo progetto contiene il codice sorgente, non un APK già installabile. Per generare l'APK senza PC si può usare GitHub Actions dal browser del telefono.

## Procedura
1. Scarica ed estrai `VideoWallpaperAndroid.zip` con il gestore file del telefono.
2. Crea un account gratuito su https://github.com/ (se non ne hai già uno) e accedi dal browser.
3. Crea un nuovo repository, per esempio `sfondo-video`, e impostalo su **Public** (necessario per usare GitHub Actions gratuitamente senza configurazioni aggiuntive in molti casi).
4. Dal repository scegli **Add file > Upload files** e carica tutti i file e le cartelle contenuti nella cartella `VideoWallpaperAndroid` estratta. Includi anche la cartella nascosta `.github/workflows` e il file `android.yml`. La struttura deve mostrare `app/`, `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties` e `.github/workflows/android.yml` direttamente nella radice del repository.
5. Premi **Commit changes**.
6. Apri la scheda **Actions** del repository. Apri il workflow **Build Android APK** e attendi che il controllo termini con il segno verde.
7. Apri l'esecuzione completata e, in fondo alla pagina, scarica l'elemento **Sfondo-Video-APK**. È un archivio ZIP: estrailo per ottenere `app-debug.apk`.
8. Tocca `app-debug.apk` dal gestore file e autorizza, se richiesto, l'installazione da quella sorgente. Installa l'app.
9. Apri **Sfondo Video** > **Scegli video** > seleziona il filmato > **Imposta come sfondo** e conferma nel selettore Android.

## Note
- La compilazione avviene sui server GitHub; non serve un computer, ma serve una connessione Internet e un account GitHub.
- Se il repository è privato o Actions è disattivato, la compilazione potrebbe non partire. Controlla **Settings > Actions > General** e abilita le azioni.
- Il progetto usa Android Gradle Plugin 8.6.1, Kotlin 2.0.21, Java 17 e compileSdk 35.
- Il video si seleziona dalla galleria dopo aver installato l'app; non è incorporato nell'APK.
