# Questions de validation – Activité DevOps S2

**Thème : Automatiser la qualité – Construire un pipeline CI avec Jenkins**

## 1. Quel est le rôle du répertoire JENKINS_HOME ?

Le répertoire JENKINS_HOME est le dossier principal dans lequel Jenkins stocke ses données. Il contient notamment les configurations des jobs, les plugins installés, les historiques des builds, les journaux et les informations nécessaires au fonctionnement de Jenkins.

Il permet donc de conserver les données et la configuration de Jenkins entre les redémarrages.

## 2. Pourquoi faut-il vérifier la compatibilité entre Jenkins et Java ?

Jenkins est une application qui fonctionne avec Java. Il faut donc utiliser une version de Java compatible avec la version de Jenkins installée.

Une version incompatible peut empêcher Jenkins de démarrer ou provoquer des erreurs de fonctionnement.

Dans notre environnement, Jenkins fonctionne avec Java 25.

## 3. Quelle est la différence entre le Java qui exécute Jenkins et celui qui compile le projet ?

Le Java qui exécute Jenkins sert à faire fonctionner le serveur Jenkins lui-même.

Le Java utilisé pour compiler le projet sert à construire et exécuter le code source de l'application.

Ces deux environnements peuvent utiliser des versions différentes, à condition que chacune soit compatible avec les outils et le projet concernés.

## 4. Pourquoi ne faut-il pas enregistrer les identifiants en clair dans Jenkins ?

Les identifiants peuvent donner accès à des dépôts de code, des serveurs ou d'autres ressources sensibles.

Les enregistrer directement dans les scripts ou les fichiers de configuration expose ces informations à des personnes non autorisées.

Il est préférable d'utiliser le gestionnaire de credentials de Jenkins pour stocker et protéger les informations sensibles.

## 5. Quel est le rôle du plugin Maven Integration ?

Le plugin Maven Integration permet de créer et de configurer des jobs Jenkins de type Projet Maven.

Il facilite l'exécution des commandes Maven, notamment la compilation et les tests d'un projet Java.

Dans notre activité, nous avons constaté un problème de compatibilité lors de son utilisation. Nous avons alors mis en place un pipeline Jenkins utilisant directement Maven pour exécuter les tests avec succès.

## 6. Quelle information permet de relier un build à une version précise du dépôt Git ?

Le hash du commit Git permet d'identifier précisément la version du code utilisée lors d'un build.

Il est unique pour chaque commit et permet de retrouver les modifications intégrées dans le dépôt.

Dans notre pipeline, Jenkins affiche notamment le hash du commit récupéré depuis la branche main.

## 7. Quelle est la différence entre un build planifié et la détection d'un commit ?

Un build planifié s'exécute à des heures ou à des intervalles définis, même si aucun changement n'a été effectué dans le dépôt.

La détection d'un commit consiste à vérifier si le dépôt Git a reçu de nouvelles modifications. Jenkins peut alors déclencher automatiquement un build.

Dans notre activité, nous avons configuré Poll SCM avec la fréquence `H/5 * * * *`, afin que Jenkins vérifie périodiquement les changements du dépôt.

## 8. Quelles informations faut-il consulter en priorité lorsqu'un build échoue ?

Il faut consulter en priorité :

- La console de sortie du build Jenkins.
- Le message d'erreur précis.
- Les étapes du pipeline ayant échoué.
- Les informations relatives au dépôt Git et au commit récupéré.
- Les résultats des tests Maven.
- Les journaux de compilation et les éventuelles erreurs de dépendances.

Ces informations permettent d'identifier la cause de l'échec et de corriger le problème.

---

**Conclusion :** Ces questions permettent de comprendre les principaux éléments nécessaires à la mise en place et au suivi d'une intégration continue avec Jenkins, Git et Maven.
