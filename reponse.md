# Réponses TP

## Séance 1
## - Q1
La balise `<activity>` dans `AndroidManifest.xml` qui contient `MAIN` et `LAUNCHER`.

##  - Q2
- `minSdk` (24) : version Android minimum[.
- `targetSdk` : version Android visée.
- `compileSdk` : version du SDK utilisée pour compiler.

##  - Q3
Les icônes de l'application selon la densité d'écran (`mdpi`, `hdpi`, `xhdpi`, `xxhdpi`, `xxxhdpi`).
## Séance 3 — Cycle de vie (Atelier 3.1)

| Action | Callbacks observés |
| :--- | :--- |
| Lancement de l'application | `onCreate` → `onStart` → `onResume` |
| Bouton Home | `onPause` → `onStop` |
| Retour à l'application depuis les applications récentes | `onRestart` → `onStart` → `onResume` |
| Bouton Retour | `onPause` → `onStop` → `onDestroy` |
| Rotation de l'écran | `onPause` → `onStop` → `onDestroy` → `onCreate` → `onStart` → `onResume` |


