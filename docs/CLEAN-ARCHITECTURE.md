# 📱 MMI3 DWDI<br/>Développement Web et Dispositif Interactif

![logo-iut](misc/logo-iut.jpg)

# Clean Architecture

---
En décomposant un problème en sous-problèmes plus petits et plus faciles à résoudre, on peut réduire la complexité de la conception et
de la maintenance d'un grand système. Chaque module est un bloc de construction indépendant ayant un objectif clair. On peut
considérer chaque fonctionnalité comme un composant réutilisable, l'équivalent d'un [microservice](https://fr.wikipedia.org/wiki/Microservices) ou d'une bibliothèque privée.

L'approche modulaire de la base de code offre plusieurs avantages :
- réutilisabilité - permet le partage de code et la création de multiples applications à partir de la même base. Les applications devraient être une somme de leurs fonctionnalités, où celles-ci sont organisées en modules distincts.
- [separation des responsabilités](https://fr.wikipedia.org/wiki/S%C3%A9paration_des_pr%C3%A9occupations) - chaque module possède une API claire.
  Les classes liées aux fonctionnalités résident dans des modules différents et ne peuvent être référencées sans dépendance explicite entre modules. Nous
  contrôlons strictement ce qui est exposé aux autres parties de votre base de code.
- les fonctionnalités peuvent être développées en parallèle, par exemple par différentes équipes
- chaque fonctionnalité peut être développée de manière isolée, indépendamment des autres fonctionnalités
- temps de compilation plus rapide

Ce diagramme présente les dépendances entre les couches et les composants du projet.

![clean-archi](misc/clean-archi.png)
