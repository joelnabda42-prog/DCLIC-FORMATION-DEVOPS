# Charte de collaboration

## 1. Convention de nommage des branches

Chaque branche doit avoir un nom clair indiquant son objectif.

- `main` : branche principale contenant les versions validées.
- `feature/nom-fonctionnalite` : ajout d'une fonctionnalité ou d'un document.
- `fix/nom-correction` : correction d'une erreur.
- `docs/nom-document` : modification de la documentation.

## 2. Règles de rédaction des commits

Chaque commit doit :
- Avoir un message court, clair et descriptif.
- Décrire une seule modification cohérente.
- Commencer par un verbe à l'infinitif.
- Éviter les messages vagues comme « modification » ou « mise à jour ».

Exemples :
- `Ajouter la charte de collaboration`
- `Corriger le README du projet`
- `Documenter les règles de gestion des conflits`

## 3. Critères de revue des modifications

Avant d'accepter une modification, il faut vérifier :
- La conformité avec les consignes du projet.
- La clarté et la qualité du contenu.
- Le respect de la structure des dossiers.
- L'absence d'informations confidentielles.
- La cohérence des messages de commit.

## 4. Gestion des conflits

En cas de conflit :
1. Identifier les fichiers concernés avec `git status`.
2. Examiner les différences entre les versions.
3. Échanger avec les personnes concernées si nécessaire.
4. Corriger manuellement les conflits.
5. Vérifier le résultat, puis enregistrer la résolution avec un commit.

## 5. Definition of Done

Une modification est considérée comme terminée lorsque :
- Elle répond aux exigences définies.
- Les fichiers sont correctement organisés.
- Les vérifications nécessaires sont effectuées.
- Les modifications ont été relues et validées.
- Les commits sont clairs et cohérents.
- La modification est intégrée à la branche `main`.
- Le dépôt distant est synchronisé.

