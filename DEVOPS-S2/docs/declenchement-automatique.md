# Déclenchement automatique du pipeline CI

## 1. Introduction

Le déclenchement automatique permet à Jenkins de lancer un pipeline lorsqu'une modification est détectée dans un dépôt de code source. Cela permet de vérifier rapidement les changements apportés au projet.

## 2. Différence entre Build périodique et Poll SCM

### Build périodique (Build periodically)

Cette option permet de programmer l'exécution d'un job Jenkins à des intervalles réguliers ou à des heures précises.

Le build est exécuté selon le calendrier défini, même si aucune modification n'a été apportée au dépôt Git.

### Scrutation SCM (Poll SCM)

Cette option permet à Jenkins de vérifier périodiquement si de nouvelles modifications ont été envoyées dans le dépôt Git.

Lorsqu'un changement est détecté, Jenkins déclenche automatiquement le pipeline.

Contrairement au build périodique, Poll SCM ne lance pas systématiquement un build lorsqu'aucun changement n'est détecté.

## 3. Configuration réalisée dans notre projet

Dans le job Jenkins `AgroDevOps-S2-Pipeline`, nous avons activé l'option Poll SCM avec la programmation suivante :

```
H/5 * * * *
```

Cette expression indique à Jenkins de vérifier périodiquement le dépôt Git, environ toutes les cinq minutes.

Le dépôt utilisé est :

https://github.com/joelnabda42-prog/DCLIC-FORMATION-DEVOPS.git

La branche surveillée est `main`.

## 4. Test du déclenchement automatique

Pour vérifier le fonctionnement, nous avons effectué les opérations suivantes :

1. Modification du fichier `App.java`.
2. Ajout du fichier modifié à Git avec `git add`.
3. Création d'un commit avec `git commit`.
4. Envoi de la modification vers GitHub avec `git push`.
5. Détection automatique de la modification par Jenkins.
6. Récupération du nouveau commit et exécution du pipeline.
7. Vérification de la compilation et des tests Maven.

La console Jenkins a confirmé le déclenchement à la suite d'un changement dans le dépôt de code.

Le pipeline a ensuite terminé avec succès et les tests ont été validés.

## 5. Conclusion

Poll SCM permet de maintenir un contrôle régulier sur les modifications du dépôt Git. Grâce à ce mécanisme, chaque changement envoyé sur la branche surveillée peut être vérifié automatiquement par Jenkins. Cela facilite la détection rapide des erreurs et améliore la qualité du code.
