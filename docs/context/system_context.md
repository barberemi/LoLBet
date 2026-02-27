# Contexte Système - LoLBet

## Description du Projet
LoLBet est une application Android de paris sportifs sur League of Legends. L'application permet aux utilisateurs de :
- Parcourir les matchs en direct
- Placer des paris sur les résultats
- Suivre l'historique des paris
- Consulter les statistiques des équipes

## Stack Technique
- **Langage principal**: Kotlin
- **Framework**: Android SDK (Jetpack Compose/Views)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Persistence**: Room Database (SQLite)
- **Networking**: Retrofit
- **Dependency Injection**: Hilt
- **Build System**: Gradle (KTS)

## Structure du Projet
```
app/
├── src/main/java/
│   ├── data/          # Couche données (repositories, DAO, models)
│   ├── domain/        # Cas d'usage et règles métier
│   ├── ui/            # Composants UI (Activities, Fragments, Composable)
│   └── di/            # Modules d'injection de dépendances
├── src/main/res/      # Ressources (layouts, drawables, strings)
└── AndroidManifest.xml
```

## Conventions de Code

### Nommage
- **Classes**: PascalCase (ex: `MatchRepository`)
- **Variables**: camelCase (ex: `currentBetAmount`)
- **Fonctions**: camelCase avec verbe (ex: `placeBet()`, `fetchMatches()`)
- **Ressources**: snake_case avec préfixe (ex: `btn_place_bet`, `ic_team_logo`)

### Architecture
- **Single Activity** avec Navigation Component
- **ViewModel** par écran/feature
- **Repository pattern** pour l'accès aux données
- **UseCases** pour la logique métier complexe

### Gestion des États
- Utilisation de `StateFlow`/`SharedFlow` pour les états réactifs
- Pattern sealed classes pour les états de chargement:
  ```kotlin
  sealed class Resource<T>(val data: T? = null, val message: String? = null) {
      class Success<T>(data: T) : Resource<T>(data)
      class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
      class Loading<T> : Resource<T>()
  }
  ```

## Dépendances Principales

```gradle
// Version catalog in gradle/libs.versions.toml
[versions]
kotlin = "1.9.0"
androidGradlePlugin = "8.1.0"
coreKtx = "1.10.1"
composeBom = "2023.08.00"
lifecycle = "2.6.1"
activityCompose = "1.7.2"
hilt = "2.48"
retrofit = "2.9.0"
room = "2.5.2"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
androidx-lifecycle = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
compose-ui = { group = "androidx.compose.ui", name = "ui" }
compose-ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
compose-ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
compose-ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
compose-material3 = { group = "androidx.compose.material3", name = "material3" }
hilt-android = { group = "com.google.dagger", name = "hilt-android", version.ref = "hilt" }
hilt-compiler = { group = "com.google.dagger", name = "hilt-compiler", version.ref = "hilt" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
retrofit-gson = { group = "com.squareup.retrofit2", name = "converter-gson", version.ref = "retrofit" }
room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
room-ktx = { group = "androidx.room", name = "room-ktx", version.ref = "room" }
room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "room" }
```

## Configuration du Projet

### Fichiers Importants
- `build.gradle.kts` (niveau projet) - Configuration globale
- `app/build.gradle.kts` (niveau module) - Dépendances et build
- `gradle/libs.versions.toml` - Catalogue des versions
- `local.properties` - Configuration locale (SDK paths, clés API)

### Variables d'Environnement
Les clés sensibles sont stockées dans `local.properties` et accessibles via:
```properties
# local.properties
API_BASE_URL="https://api.example.com/v1"
DEBUG_LOGGING=true
```

## Workflow de Développement

### Branching Strategy
- `main` : Branche de production (stable)
- `develop` : Branche de développement (features en cours)
- `feature/*` : Fonctionnalités spécifiques
- `bugfix/*` : Corrections de bugs
- `release/*` : Préparation des releases

### Processus de Merge
1. Créer une branche depuis `develop`
2. Implémenter la fonctionnalité/fix
3. Créer une Pull Request vers `develop`
4. Review de code obligatoire
5. Merge après approbation

### Conventions de Commit
Utilisation de [Conventional Commits](https://www.conventionalcommits.org/):
- `feat`: Nouvelle fonctionnalité
- `fix`: Correction de bug
- `docs`: Documentation
- `style`: Formattage, missing semi-colons, etc
- `refactor`: Refactoring de code
- `perf`: Amélioration de performance
- `test`: Ajout/modification de tests
- `chore`: Changements de build, dépendances

Exemple: `feat: add live match betting functionality`

## Points d'Attention

### Problèmes Connus
- [ ] La recherche de matchs peut être lente avec plus de 100 résultats
- [ ] L'interface des paris en direct nécessite une optimisation pour les petits écrans
- [ ] Les tests d'intégration pour le module de paiement ne sont pas encore implémentés

### Décisions Techniques Importantes
1. **Jetpack Compose**: Choisi pour l'UI moderne et déclarative
2. **Room Database**: Pour la persistence locale des paris et préférences
3. **Hilt**: Pour l'injection de dépendances simplifiée
4. **Single Activity**: Architecture recommandée par Google pour la navigation

### Dettes Techniques
- Refactorer le module de calcul des cotes (actuellement dans le ViewModel)
- Implémenter un cache propre pour les données des matchs
- Ajouter des tests unitaires pour les UseCases
- Migrer les anciens Fragments vers Compose

## Ressources Externes
- [Android Developer Documentation](https://developer.android.com/docs)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Hilt Documentation](https://dagger.dev/hilt/)

---
*Dernière mise à jour: 2023-11-15*
*Maintenu par: [Ton Nom]*
