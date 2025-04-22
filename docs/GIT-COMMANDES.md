# 📱 MMI3 DWDI<br/>Développement Web et Dispositif Interactif

![logo-iut](misc/logo-iut.jpg)

# Commandes de base de Git
[![docs](https://img.shields.io/badge/documentation-git--scm.com/docs-red?logo=git&style=flat)](https://git-scm.com/docs/)

<!-- TOC -->
* [Configuration du projet](#configuration-du-projet)
  * [Récupérer un projet existant](#récupérer-un-projet-existant)
  * [Créer un nouveau projet :](#créer-un-nouveau-projet--)
  * [Ajouter une url d'un dépôt distant](#ajouter-une-url-dun-dépôt-distant)
  * [Configuration des identifiants](#configuration-des-identifiants)
  * [Configurer l'auteur pour les commits](#configurer-lauteur-pour-les-commits)
  * [Exclure des fichiers du suivi](#exclure-des-fichiers-du-suivi)
* [Gestion du projet](#gestion-du-projet)
  * [Créer et manipuler les branches](#créer-et-manipuler-les-branches)
  * [Ajouter un commit](#ajouter-un-commit)
* [Vérifier l'historique](#vérifier-lhistorique)
* [Push des commits](#push-des-commits)
* [Pull des commits](#pull-des-commits)
* [Merger une branche](#merger-une-branche)
<!-- TOC -->

---
## Configuration du projet

### Récupérer un projet existant
`$ git clone <url>`

Remplacer **\<url\>** par celle du projet que vous souhaitez cloner.

---
### Créer un nouveau projet : 

`$ git init`

Cela configure git pour le projet dans le dossier actuel mais cela n'ajoute pas automatiquement l'url d'un dépôt distant.  
Il n'y a pas besoin d'éxécuter cette commande si vous avez récupéré le projet en le clonant.

---
### Ajouter une url d'un dépôt distant

`$ git remote set-url <url>`  

Vous pouvez aussi modifier l'url actuelle du dépôt distant avec cette commande.  

---
### Configuration des identifiants

Les commandes `$ git config` vont sauvegarder les configurations dans le ficiher `.git/config` du projet.

Enregistrer votre username pour éviter d'avoir à l'écrire à chaque commande authentifiée (pull, push, etc.) :  
  `$ git config credential.username <username>`

---
Pour stocker le mot de passe, il faut passer par un moyen plus sécurisé afin d'éviter de le garder en clair. Pour cela, on utilise un [credential helper](https://git-scm.com/doc/credential-helpers) :  
`$ git config credential.helper <helper>`

Des helpers populaires sont :  
Linux : `libsecret` • macOS : `osxkeychain` • Windows : `wincred`

⚠️ Le mot de passe sera chiffré pour l'utilisateur courant de l'OS. Ne pas le faire sur des comptes partagés.

### Configurer l'auteur pour les commits

  `$ git config user.name <Prénom Nom>`  
  `$ git config user.email <email>`

---
### Exclure des fichiers du suivi

Un fichier `.gitignore` permet de déclarer les fichiers et dossiers à exclure du contrôle de version dans le dossier courant.  
On déclare un élement par ligne. [Voir la documentation pour le format](https://git-scm.com/docs/gitignore/fr#_format_des_motifs).

---
## Gestion du projet

### Créer et manipuler les branches

- Créer une branche : `$ git branch <nom-de-branche>`  
  Cela crée une branche mais ne vous place pas automatiquement sur cette nouvelle branche.  
  Option `-d` pour supprimer : `$ git branch -d <nom-de-branche>`  
  Option `-m` pour renommer : `$ git branch -m <ancienne-branche> <nouvelle-branche>`


- Changer de branche : `$ git checkout <nom-de-branche>`  
  Vous pouvez créer une branche et vous placer sur celle-ci en une seule commande avec l'option `-b` :  
  `$ git checkout -b <nom-de-branche>`

---
### Ajouter un commit

- Voir les fichiers modifiés : `$ git status`  
  Cela vous montrera les fichiers qui ont été modifiés depuis le dernier commit :

![git-commands-01.png](misc/git-commands-01.png)

- Ajouter les modifications à l'index : `$ git add <specification-de-chemin>`  
  Le chemin `.` est valable pour ajouter toutes les modifications.

![git-commands-01.png](misc/git-commands-02.png)

- Enregistrer le commit : `$ git commit`  
  Cela ouvre l'éditeur de texte pour ajouter le message de commit  
  Il faut accorder de l'importance à la qualité des messages de commit.  
  Se référer à https://www.conventionalcommits.org/fr/v1.0.0/ pour produire des messages de commits conventionnels.

![git-commands-01.png](misc/git-commands-03.png)

On peut modifier le commit précédent avec l'option `--amend` :
`$ git commit --amend`

---
## Vérifier l'historique

Il est souvent utile de consulter l'historique des commits : `$ git log`

![git-commands-01.png](misc/git-commands-04.png)

Pour voir les diffs, on utilise l'option `-p` : `$ git log -p`

![git-commands-05.png](misc/git-commands-05.png)

---
## Push des commits

Pour envoyer des modifications sur le dépôt distant : `$ git push`  

La première fois que vous pushez depuis une branche locale, il faudra configurer le suivi de la branche correspondante sur le dépôt distant :   
`$ git push -u origin <nom-de-branche>`

Vous n'avez plus besoin de cette option pour les push successifs.

---
## Pull des commits

Pour récupérer des modifications depuis le dépôt distant : `$ git pull`  
Cela incorpore les changement du dépôt distant dans la branche courante. 

---
## Merger une branche

Pour fusionner une branche dans la branche actuelle : `$ git merge <nom-de-branche>`  

Par défaut, git merge en `fast forward`, ce qui signifique que lorsque c'est possible (pas de nouveaux commits sur la branche sur laquelle on merge), git ne va pas créer un commit de merge.  
Il va simplement ajouter tous les commits de la branche à merger à la suite de la branche principale.  
Cela a comme désavantage de perdre les informations historiques de l'existence de la branche.

L'option `--no-ff` est souvent utilisée afin de toujours ajouter un commit de merge :  
`$ git merge --no-ff <nom-de-branche>`.

![git-commands-06.png](misc/git-commands-06.png)
