# 📱 MMI3 DWDI<br/>Développement Web et Dispositif Interactif

![logo-iut](misc/logo-iut.jpg)

# TP - Évaluation

---

## Récupération de la branche :

```shell
# mise à jour du dépot upstream
git fetch upstream
# création de votre branche 
git checkout -b feature/nom_de_ma_branche
# récupérer la branche upstream de la feature morceaux similaires dans votre nouvelle branche locale. 
# Elle contient la documentation et des modifications sur la couche UI
git pull upstream assignment/album_similar_tracks --rebase
# Résoudre les conflits, puis :
git push -u origin feature/nom_de_ma_branche
```

## Ajouter la fonctionnalité des morceaux similaires

- En mettant en pratique ce que vous avez appris en développant la fonctionnalité de mise en favoris, vous devez maintenant ajouter une nouvelle fonctionnalité.
- La fonctionnalité que vous devez construire est la récupération des morceaux (tracks) similaires à un morceau (track) donné.
- Pour cela, vous utiliserez un autre point d'entée (endpoint) d'API de Last.fm : https://www.last.fm/api/show/track.getSimilar  
  qui s'intègre de la même manière que les points d'entrées existants dans le projet.

Voici l'objectif du projet :

![evaluation-01](misc/evaluation-01.png)

Le branchement à l'interface n'est pas pris en compte dans l'évaluation.

## Déroulé de d'évaluation

### Critères d'évaluation
1. Vous devez suivre les principes de la [Clean Architecture](docs/CLEAN-ARCHITECTURE.md)
   - Respecter les couches domain / data / datasource / feature
   - Bien ajouter tous les composants nécessaires dans les bonnes couches.
2. Vous devez plannifier le plus exhaustivement et précisément possible les tâches à faire.  
   Vous pouvez modifier votre gestion de projet pendant le développement.
2. Vous devez respecter un [Git Flow](docs/GIT-INTRODUCTION.md) avec une/des branche(s) feature qui sera(ont) fusionnée(s) dans la branche principale.
3. Les commits doivent permettre de bien comprendre l'historique des modifications :
   - Chaque commit doit correspondre à un ensemble de changements cohérents dans un périmètre clair.
   - Les messages de commit doivent être descriptifs :
      - La première ligne est le titre du commit. Elle doit être simple mais descriptive et faire moins de 50 caractères.
      - Les lignes suivantes peuvent faire jusqu'à 72 caractères mais il n'y a pas de nombre limite de lignes.
4. Vous devez ouvrir des Pull Requests (Demandes d'Ajout) pour chaque modification apportée sur la branche principale.
5. Le branchement à l'interface n'est pas pris en compte dans l'évaluation.
6. Les erreurs de compilations, les erreurs de syntaxes, etc. ne sont pas pénalisantes.  
   Faites au mieux pour la justesse du le code mais ne perdez pas votre temps. Vous pouvez écrire du code faux, du pseudo-code, etc.  
   L'important étant que l'on comprenne votre intention et que cela s'intègre le plus possible avec le reste du code.

### Plannification

1. Ouvrir l'onglet Projets :

![evaluation-05](misc/evaluation-05.png)

2. Créer un nouveau projet

![evaluation-06](misc/evaluation-06.png)

3. Modifier les colonnes pour avoir la configuration suivante : TODO / IN-REVIEW / DONE

4. Créer de nouveaux tickets dans votre Kanban pour plannifier votre travail

![evaluation-06](misc/evaluation-07.png)

Vous pouvez ajouter, modifier, déplacer des tickets pendant toute la durée du développement.

### Précisions et conseils sur le Développement

1. Vous n'êtes pas obligés de faire une seule branche feature. 
   Vous faire plusieurs étapes (ex: une branche `feature/album_similar_tracks_v1` qui est mergée dans `main` puis une branche `v2`, etc.)
1. Vous devez ajouter le nom de l'artiste dans le modèle `Track` car on souhaite afficher une liste avec le nom du morceau et le nom de l'artiste.  
   Actuellement, notre modèle `Track` n'a que le nom du morceau et la durée.  
   Regardez bien comment est faite l'API. Dans le modèle `TrackApiModel`, vous devrez ajouter un nouveau modèle `ArtistApiModel` avec une propriété `name` à l'intérieur.
2. Vous devez appeler le point d'entrée API fourni dans la documentation et récupérer une réponse avec succès.
3. Le nouveau usecase que vous allez rajouter doit filter les morceaux pour exclure un artiste. Prendre exemple sur le usecase `GetAlbumListUseCase` qui filtre sur les images.  
   Le code doit ressembler à ça :  
   ```kotlin
   tracks.filter { it.artistName != "Bob Marley" }
   ```
4. Vous devez ajouter des tests unitaires pour le nouveau `UseCase` que vous allez créer.
   - Un test standard pour vérifier qu'on obtient la liste à partir d'un Fake repository
   - Un test supplémentaire pour vérifier que le filtre sur le nom de l'artiste fonctionne correctement.
5. Ces nouveaux tests doivent êtres validés par la CI au moment d'une Pull Request.
6. Vous devez faire valider la Pull Request par l'enseignant.
7. Vous pouvez ouvrir la Pull Request à n'importe quel moment et demander des retours.

### Vérification

1. Vous devez ajouter un nouveau workflow à la CI qui peut être déclenché manuellement.  
   Ce workflow va assembler le package de l'application, créer un [tag git](https://git-scm.com/docs/git-tag/fr) et déployer une nouvelle release.  
   La documentation du déclencheur de l'action se trouve ici : https://docs.github.com/fr/actions/writing-workflows/choosing-when-your-workflow-runs/events-that-trigger-workflows#workflow_dispatch

![evaluation-02](misc/evaluation-02.png)

2. Vous devez définir les inputs suivants pour ce workflow qui seront entrés directement dans l'interface :  
   - Le nom/numéro de la version que vous allez déployer
   - Les release notes associées à cette version du produit
3. Vous devez ensuite utiliser l'action [![action-checkout](https://img.shields.io/badge/action-checkout@v4-red?logo=forgejo&style=flat)](https://code.forgejo.org/actions/forgejo-release)  pour récupérer projet 
4. Puis, vous définissez une step du job qui va assembler le package de l'application et créer un fichier `.aab` avec la commande suivante :  
 
`./gradlew :app:bundleRelease` 

Le fichier sera créé à l'emplacement suivant : `app/build/outputs/bundle/release`

5. Vous devez ensuite utiliser l'action [![action-forgejo-release](https://img.shields.io/badge/action-forgejo--release@v2.6.0-red?logo=forgejo&style=flat)](https://code.forgejo.org/actions/forgejo-release) 
6. Le workflow manuel ne sera visible sur l'interface seulement lorsque vous l'aurez fusionné dans la branche principale (`main`)
7. Une fois la branche fusionnée, allez dans l'onglet Actions et lancer le workflow. Vous devez faire la release à partir de la branche `main`.

![evaluation-02](misc/evaluation-03.png)

7. Pour vérifier que le job a bien créé la release, vous devez aller dans l'onglet Publications (Releases) :

![evaluation-02](misc/evaluation-04.png)

Fécilication, vous venez de mettre en place un système de déploiement automatisé 🥳
