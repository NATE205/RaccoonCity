# RaccoonCity Games

Application Android développée avec Kotlin, Jetpack Compose et Material 3.

## Thème
Application sur les jeux vidéo.

## Fonctionnalités
- Liste de jeux persistée avec Room
- CRUD complet :
    - Ajouter
    - Lire
    - Modifier (favori)
    - Supprimer
- Filtre "Favoris seulement"
- Architecture MVVM :
    - DAO
    - Repository
    - ViewModel
    - UI Compose
- DataStore pour sauvegarder :
    - le thème sombre
    - le filtre favoris
- Tests unitaires du Repository

## Jeux utilisés
- Halo Reach
- Elden Ring
- Dark Souls 3
- Expedition 33
- Dying Light
- Helldivers

## Lancer le projet
1. Cloner le dépôt GitHub
2. Ouvrir dans Android Studio
3. Laisser Gradle se synchroniser
4. Cliquer sur Run

## Emplacement des options
- Switch du thème : dans l'écran principal
- Filtre favoris : dans l'écran principal

## Tests
Les tests unitaires se trouvent dans :
`app/src/test/java/com/example/raccooncity`

## Auteur
Nathan Daigle