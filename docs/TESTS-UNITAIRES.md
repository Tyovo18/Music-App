# 📱 MMI3 DWDI <br/>Développement Web et Dispositif Interactif

![logo-iut](misc/logo-iut.jpg)

# Tests Unitaires

---
## Les avantages des tests

Les tests font partie intégrante du processus de développement d'applications. En exécutant régulièrement des tests sur votre application,  
vous pouvez vérifier le bon fonctionnement de celle-ci, son comportement fonctionnel et son utilisabilité avant de la rendre publique.

Vous pouvez tester manuellement votre application en y naviguant. Vous pourriez utiliser différents appareils et émulateurs,   
modifier la langue du système, et tenter de générer toutes les erreurs utilisateur ou de parcourir l'ensemble des parcours utilisateur.

Cependant, les tests manuels sont difficilement transposables à grande échelle et il est facile de passer à côté de régressions dans le comportement de votre application.  

Les tests automatisés, quant à eux, impliquent l'utilisation d'outils qui effectuent les tests à votre place.  
Cette approche est plus rapide, plus reproductible et fournit généralement des retours plus exploitables sur votre application, et ce, plus tôt dans le processus de développement.

---
## Tests unitaires essentiels

Conformément aux bonnes pratiques, vous devriez vous assurer d'utiliser des tests unitaires dans les cas suivants :

- **[Couche Feature]** : Tests unitaires tels les **ViewModels**. 
- **[Couche Data]** : Tests unitaires pour les **Repositories** et les **UseCases**. La majeure partie de la couche data doit être indépendante de la plateforme.  
  Cela permet aux tests doubles de remplacer les modules de base de données et les sources de données distantes lors des tests.
- Tests unitaires pour les **classes utilitaires**, telles que celles dédiées à la manipulation de chaînes de caractères et aux opérations mathématiques.

---
## Tester les cas limites

Les tests unitaires doivent se concentrer à la fois sur les cas normaux et les cas limites. Les cas limites sont des scénarios peu courants que les testeurs humains et les tests plus larges risquent de ne pas intercepter. En voici quelques exemples :

- Opérations mathématiques utilisant des nombres négatifs, zéro et des conditions de limites dans les boucles. 
- Toutes les erreurs de connexion réseau possibles. 
- Données corrompues, comme un JSON malformé. 
- Simulation d'un stockage plein lors de l'enregistrement dans un fichier. 
- Objet recréé au milieu d'un processus (comme une activité lors de la rotation de l'appareil).

---
## Tests unitaires à éviter

Certains tests unitaires devraient être évités en raison de leur faible valeur ajoutée.

Les tests qui vérifient le bon fonctionnement d'un framework ou d'une bibliothèque, et non votre propre code n'ont pas grand intérêt.

---
# Utilisation des test doubles

Lorsque vous testez un élément ou un système d'éléments, vous le faites de manière isolée.  
Par exemple, pour tester un UseCase, il n'est pas nécessaire de démarrer un émulateur / navigateur et de lancer une interface utilisateur, car il ne dépend pas (ou ne devrait pas dépendre) du framework de la plateforme.

Cependant, l'élément testé peut dépendre d'autres composants pour fonctionner. Par exemple, un UseCase peut dépendre d'un Repository pour fonctionner.

Lorsque vous devez fournir une dépendance à un élément testé, une pratique courante consiste à créer une test double (ou test object).  
Les test doubles sont des objets qui ressemblent aux composants de votre application et se comportent comme tels, mais ils sont créés dans vos tests pour fournir un comportement ou des données spécifiques.  
Leurs principaux avantages sont qu'ils rendent vos tests plus rapides et plus simples.

# Types de doublures de test

Il existe différents types de doublures de test : Fake, Mock, Stub, Dummy, Spy, Shadow, etc. 

Nous allons seulement nous intéresser aux Fakes pour le moment :

Un Fake est un test double qui dispose d'une implémentation « fonctionnelle » de la classe, mais celle-ci est conçue de manière à être adaptée aux tests et non à la production. <br/>Exemple : une base de données en mémoire.                                                                                                                                                                                             |

---
# Exemple d'utilisation d'un Fake

Supposons que vous vouliez tester unitairement un UseCase. Ce dernier dépend d'une interface, appelons-la UserRepository, et expose le nom du premier utilisateur.  
Vous pouvez créer un fake en implémentant l'interface de repository et en lui faisant retourner des données connues.


```kotlin
object FakeUserRepository : UserRepository {
    fun getUsers() = listOf(UserAlice, UserBob)

    val userAlice = User("Alice")
    val userBob = User("Bob")
}
```
Ce UserRepository factice n'a pas besoin de dépendre des sources de données locales et distantes qu'utiliserait la version de production.  
Son fichier est placé dans l'ensemble des sources de test et ne sera pas livré avec l'application finale.

![unit-testing-01.png](misc/unit-testing-01.png)

---
Le test suivant vérifie que le usecase expose correctement le premier nom d'utilisateur.

```kotlin
@Test
fun useCaseA_loadsUsers_showsFirstUser() {
    // Given (un usecase avec des fausses données de repository)
    val useCase = UseCaseFirstUserName(FakeUserRepository) // Lance le chargement de données à l'initialisation

    // When (on déclenche le usecase)
    val firstUserName = useCase.invoke()
  
    // Then (on vérifie que les données exposées sont valides)
    assertEquals(firstUserName, UserAlice.name)
}

```
