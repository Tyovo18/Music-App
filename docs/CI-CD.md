# 📱 MMI3 DWDI<br/>Développement Web et Dispositif Interactif

![logo-iut](misc/logo-iut.jpg)

# Intégration continue vs. livraison continue vs. déploiement continu

[![docs](https://img.shields.io/badge/documentation-github--actions-blue?logo=github&style=flat)](https://docs.github.com/fr/actions) [![docs](https://img.shields.io/badge/documentation-forgejo--actions-red?logo=forgejo&style=flat)](https://forgejo.org/docs/next/user/actions/)

<!-- TOC -->
* [Intégration continue vs. livraison continue vs. déploiement continu](#intégration-continue-vs-livraison-continue-vs-déploiement-continu)
  * [Quelles sont les différences entre l'intégration continue,<br/>la livraison continue et le déploiement continu (CI/CD) ?](#quelles-sont-les-différences-entre-lintégration-continuebrla-livraison-continue-et-le-déploiement-continu-cicd-)
    * [Intégration continue](#intégration-continue)
    * [Livraison continue](#livraison-continue)
    * [Déploiement continu](#déploiement-continu)
  * [Comment ces pratiques sont liées entre elles](#comment-ces-pratiques-sont-liées-entre-elles)
  * [Quels sont les avantages de chaque pratique ?](#quels-sont-les-avantages-de-chaque-pratique-)
    * [Intégration continue](#intégration-continue-1)
    * [Livraison continue](#livraison-continue-1)
    * [Déploiement continu](#déploiement-continu-1)
<!-- TOC -->

---

CI et CD sont deux acronymes fréquemment utilisés dans les pratiques de développement modernes et DevOps. CI signifie intégration continue,   
une pratique fondamentale de DevOps où les développeurs fusionnent fréquemment leurs modifications de code dans un dépôt central où s'exécutent  
des builds et des tests automatisés. Mais CD peut signifier soit livraison continue, soit déploiement continu.

## Quelles sont les différences entre l'intégration continue,<br/>la livraison continue et le déploiement continu (CI/CD) ?

### Intégration continue

Les développeurs pratiquant l'intégration continue fusionnent leurs modifications dans la branche principale aussi souvent que possible.  
Les modifications du développeur sont validées en créant un build et en exécutant des tests automatisés sur celui-ci.  
Ce faisant, vous évitez les défis d'intégration qui peuvent survenir lorsqu'on attend le jour de la mise en production pour fusionner les modifications dans la branche de release.

L'intégration continue met fortement l'accent sur l'automatisation des tests pour vérifier que l'application  
ne soit pas cassée chaque fois  que de nouveaux commits sont intégrés à la branche principale.

### Livraison continue

La livraison continue est une extension de l'intégration continue puisqu'elle déploie  automatiquement toutes les modifications de code dans un environnement de test et/ou de production après l'étape de build.

Cela signifie qu'en plus des tests automatisés, vous disposez d'un processus de release automatisé et vous pouvez déployer votre application à tout moment en cliquant sur un bouton.

En théorie, avec la livraison continue, vous pouvez décider de publier quotidiennement, hebdomadairement, toutes les deux semaines, ou selon ce qui convient à vos besoins commerciaux.  
Cependant, si vous voulez vraiment tirer profit de la livraison continue, vous devriez déployer en production le plus tôt possible pour vous assurer de publier de petits lots faciles à dépanner en cas de problème.

### Déploiement continu

Le déploiement continu va encore plus loin que la livraison continue. Avec cette pratique, chaque modification qui passe toutes les étapes de votre pipeline de production est publiée auprès de vos clients.  
Il n'y a pas d'intervention humaine, et seul un test échoué empêchera qu'une nouvelle modification soit déployée en production.

Le déploiement continu est un excellent moyen d'accélérer la boucle de feedback avec vos clients et de réduire la pression sur l'équipe car il n'y a plus de "jour de release".  
Les développeurs peuvent se concentrer sur la création de logiciels et ils voient leur travail mis en ligne quelques minutes après l'avoir terminé.

## Comment ces pratiques sont liées entre elles

Pour simplifier, l'intégration continue fait partie à la fois de la livraison continue et du déploiement continu.  
Et le déploiement continu est comme la livraison continue, sauf que les releases se produisent automatiquement.

![ci-cd-01.png](misc/ci-cd-01.png)

## Quels sont les avantages de chaque pratique ?

Nous avons expliqué la différence entre l'intégration continue, la livraison continue et le déploiement continu, mais nous n'avons pas encore examiné les raisons pour lesquelles vous les adopteriez.  
Il y a un coût évident à la mise en œuvre de chaque pratique, mais il est largement compensé par leurs avantages.

### Intégration continue

#### Ce dont vous avez besoin (coût)

- Votre équipe devra écrire des tests automatisés pour chaque nouvelle fonctionnalité, amélioration ou correction de bug.
- Vous avez besoin d'un serveur d'intégration continue qui peut surveiller le référentiel principal et exécuter les tests automatiquement pour chaque nouveau commit poussé.
- Les développeurs doivent fusionner leurs modifications aussi souvent que possible, au moins une fois par jour.

#### Ce que vous gagnez

- Moins de bugs sont envoyés en production car les régressions sont détectées tôt par les tests automatisés.
- La création de la release est facile car tous les problèmes d'intégration ont été résolus tôt.
- Moins de changements de contexte car les développeurs sont alertés dès qu'ils cassent le build et peuvent travailler à le réparer avant de passer à une autre tâche.
- Les coûts de test sont considérablement réduits – votre serveur CI peut exécuter des centaines de tests en quelques secondes.
- Votre équipe QA passe moins de temps à tester et peut se concentrer sur des améliorations significatives de la culture qualité.

### Livraison continue

#### Ce dont vous avez besoin (coût)

- Vous avez besoin d'une base solide en intégration continue et votre suite de tests doit couvrir suffisamment votre code.
- Les déploiements doivent être automatisés. Le déclenchement est encore manuel, mais une fois qu'un déploiement est lancé, il ne devrait pas y avoir besoin d'intervention humaine.
- Votre équipe devra probablement adopter les feature flags pour que les fonctionnalités incomplètes n'affectent pas les clients en production.

#### Ce que vous gagnez

- La complexité du déploiement de logiciels a été éliminée. Votre équipe n'a plus besoin de passer des jours à préparer une release.
- Vous pouvez publier plus souvent, accélérant ainsi la boucle de feedback avec vos clients.
- Il y a beaucoup moins de pression sur les décisions concernant les petits changements, ce qui encourage une itération plus rapide.

### Déploiement continu

#### Ce dont vous avez besoin (coût)

- Votre culture de test doit être à son meilleur. La qualité de votre suite de tests déterminera la qualité de vos releases.
- Votre processus de documentation devra suivre le rythme des déploiements.
- Les feature flags deviennent une partie inhérente du processus de publication des changements importants pour vous assurer de pouvoir coordonner avec d'autres départements (support, marketing, RP...).

#### Ce que vous gagnez

- Vous pouvez développer plus rapidement car il n'est pas nécessaire d'interrompre le développement pour les releases. Les pipelines de déploiement sont déclenchés automatiquement pour chaque modification.
- Les releases sont moins risquées et plus faciles à corriger en cas de problème car vous déployez de petits lots de modifications.
- Les clients voient un flux continu d'améliorations, et la qualité augmente chaque jour, au lieu de chaque mois, trimestre ou année.