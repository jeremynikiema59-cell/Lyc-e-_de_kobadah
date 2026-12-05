# Suivi Dépenses 🍃

Application Android de gestion de dépenses personnelles, 100 % hors ligne.

## Fonctionnalités

- Ajout d'une dépense : description, montant (€), catégorie (Alimentation, Transport, Logement, Loisirs, Santé, Autre)
- Liste des dépenses avec emoji de catégorie, date et montant
- Suppression d'une dépense en un clic
- Total global ou filtré sur le mois en cours (bouton « Ce mois / Tout »)
- Sauvegarde locale persistante via Room (SQLite)
- Interface Jetpack Compose, thème clair/sombre automatique

## Stack technique

- Kotlin 2.0 + Jetpack Compose (Material 3)
- Architecture MVVM (ViewModel + StateFlow)
- Room 2.6 (DAO + Flow réactif), KSP
- Gradle avec version catalog (`gradle/libs.versions.toml`)
- minSdk 26 / targetSdk 34

## Compiler et lancer

1. Ouvrir le dossier dans Android Studio (Ladybug ou plus récent).
2. Laisser Gradle synchroniser (téléchargement automatique des dépendances).
3. `Run ▶` sur un appareil ou émulateur Android 8.0+.

En ligne de commande :

```bash
./gradlew assembleDebug
```

## Structure

```
app/src/main/java/com/example/suividepenses/
├── MainActivity.kt          # UI Compose (écran, dialogues, cartes)
├── data/
│   ├── Expense.kt           # Entité Room
│   ├── Category.kt          # Catégories avec emoji
│   ├── ExpenseDao.kt        # Requêtes + Flow
│   └── AppDatabase.kt       # Base SQLite singleton
└── ui/
    ├── ExpenseViewModel.kt  # État + actions (MVVM)
    └── theme/Theme.kt       # Couleurs clair/sombre
```
