# Procédure de mise à jour et de rollback – AgroAlert Docker

## 1. Objectif

Cette procédure explique comment passer d'une version de l'application à une autre et revenir à une version précédente en cas de problème.

## 2. Vérifier la version actuelle

Consulter le fichier .env :

APP_VERSION=1.1.0

## 3. Passer à la version 1.0.0

Modifier APP_VERSION dans .env :

APP_VERSION=1.0.0

Puis exécuter :

docker compose pull

docker compose up -d

Vérifier le déploiement :

docker compose ps

Ouvrir http://localhost:8082.

## 4. Revenir à la version 1.1.0

Modifier APP_VERSION dans .env :

APP_VERSION=1.1.0

Puis exécuter :

docker compose pull

docker compose up -d

## 5. Vérification

Consulter les journaux :

docker compose logs

Vérifier que l'application répond sur le port 8082.

## 6. Conclusion

Le versionnement des images Docker permet de maîtriser les mises à jour et de revenir rapidement à une version précédente en cas de dysfonctionnement.
