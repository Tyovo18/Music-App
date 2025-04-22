# 📱 MMI3 DWDI<br/>Développement Web et Dispositif Interactif

![logo-iut](misc/logo-iut.jpg)

# Introduction de Git

<!-- TOC -->
* [Git merge](#git-merge)
* [Git flow](#git-flow)
* [Pull Request](#pull-request)
<!-- TOC -->

---
## Git merge

Git merge combine plusieurs séquences de commits en un historique unifié. Dans les cas d'utilisation les plus fréquents, git merge sert à fusionner deux branches.
git merge prend deux pointeurs de commit, généralement les têtes de branche, et trouvera un commit de base commun entre eux.
Une fois que Git a trouvé un commit de base commun, il crée un nouveau "commit de fusion" qui combine les modifications issues de chaque historique.

Supposons que nous ayons une nouvelle branche feature créée à partir de la branche main. Nous souhaitons maintenant fusionner cette branche feature dans main.

![git-merge-01](misc/git-merge-01.png)

Lancer cette commande fusionne la branche spécifiée feature dans la branche actuelle (supposons qu'il s'agisse de main). Git détermine automatiquement l'algorithme de merge (expliqué plus loin).

![git-merge-02](misc/git-merge-02.png)

Les commits de fusion se distinguent des autres commits par le fait qu'ils ont deux commits parents. Lors de la création d'un commit de merge, Git tente de fusionner automatiquement les historiques distincts.
Si Git rencontre une donnée qui a été modifiée dans les deux historiques, il ne pourra pas les combiner automatiquement. Ce scénario correspond à un conflit de contrôle de version et Git nécessite alors une intervention de l'utilisateur pour pouvoir continuer.

## Git flow

Chaque nouvelle fonctionnalité doit avoir sa propre branche, qui peut être poussée sur le dépôt central à des fins de sauvegarde et de collaboration.
Cependant, au lieu de dériver de la branche `main`, les branches de fonctionnalité utilisent `develop` comme branche parente. Lorsqu'une fonctionnalité est terminée,
elle est fusionnée dans `develop`. Les fonctionnalités ne doivent jamais interagir directement avec `main`.

![git-flow](misc/git-flow.svg)

Il convient de noter que l'association des branches feature et de la branche `develop` constitue, pour l'essentiel, le workflow Feature Branch. Mais le workflow Gitflow ne s'arrête pas là.

En général, les branches feature sont créées à partir de la branche `develop` la plus récente.

## Pull Request

Les pull requests sont un mécanisme qui permet à un développeur d'informer les membres de son équipe qu'il a terminé une fonctionnalité. Une fois que sa branche de fonctionnalité est prête, le développeur crée une pull request.
Cela indique à toutes les personnes concernées qu'elles doivent réviser le code et le fusionner dans la branche principale.

Cependant, une pull request est bien plus qu'une simple notification : c'est un espace dédié à la discussion autour de la fonctionnalité proposée.
En cas de problème avec les modifications, les coéquipiers peuvent laisser des commentaires dans la pull request, voire peaufiner la fonctionnalité en poussant des commits supplémentaires.
Toute cette activité est suivie directement au sein de la pull request.

Lorsque vous ouvrez une pull request, vous demandez simplement qu'un autre développeur (par exemple, le mainteneur du projet) récupère une branche de votre dépôt pour l'intégrer dans le sien.
Cela signifie que vous devez fournir 4 informations pour ouvrir une pull request : le dépôt source, la branche source, le dépôt de destination et la branche de destination.

![pull-request](misc/pull-request.svg)
