# MovieFinder

MovieFinder est une application Android qui permet de rechercher des films, de consulter leurs informations et de gérer une liste de favoris.

## Fonctionnalités

- Recherche de films par titre avec l'API OMDb.
- Consultation des affiches et des informations détaillées d'un film.
- Ajout et retrait de films des favoris.
- Conservation des favoris localement avec Room.

## Prérequis

- Android Studio et le SDK Android 37.
- Une clé API OMDb, disponible sur [omdbapi.com](https://www.omdbapi.com/apikey.aspx).

## Configuration

À la racine du projet, créez ou modifiez `local.properties` et ajoutez votre clé API :

```properties
OMDB_API_KEY=votre_cle_api
```

Ce fichier est ignoré par Git. Ne publiez pas votre clé API.

## Lancer l'application

Ouvrez le projet dans Android Studio, synchronisez Gradle, puis lancez la configuration `app` sur un émulateur ou un appareil Android (Android 7.0 / API 24 ou ultérieur).

Vous pouvez aussi construire l'application depuis la racine du projet :

```bash
./gradlew assembleDebug
```

L'APK de débogage est généré dans `app/build/outputs/apk/debug/`.

## Tests

```bash
./gradlew test
```

## Technologies

- Java et Android SDK
- Retrofit et Gson pour les appels à l'API OMDb
- Room pour le stockage local des favoris
- LiveData et ViewModel
- Glide pour le chargement des affiches
