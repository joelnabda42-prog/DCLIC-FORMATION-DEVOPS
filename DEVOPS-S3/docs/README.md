# Projet S3 – Docker et conteneurisation

## 1. Présentation

Projet réalisé dans le cadre de la formation DevOps D-CLIC.

Objectif : conteneuriser une application PHP avec Apache, gérer ses versions, utiliser Docker Compose et publier les images sur Docker Hub.

## 2. Technologies

- Docker Desktop
- Docker Engine
- Docker Compose
- PHP 8.2
- Apache
- Windows 11 et WSL2
- Docker Hub

## 3. Fichiers du projet

- index.php : page d'accueil.
- info.php : informations PHP.
- health.php : contrôle de santé.
- Dockerfile : construction de l'image.
- compose.yaml : orchestration.
- .env : variables de configuration.
- .env.example : modèle de configuration.
- .dockerignore : fichiers exclus.

## 4. Images publiées

- isska/agroalert-php:1.0.0
- isska/agroalert-php:1.1.0

Dépôt Docker Hub :
https://hub.docker.com/r/isska/agroalert-php

## 5. Démarrage

Depuis le dossier projet-docker :

docker compose up -d

Application :
http://localhost:8082

## 6. Vérification

docker compose ps

docker compose logs

docker compose config

## 7. Mise à jour et rollback

Modifier APP_VERSION dans le fichier .env.

Pour utiliser la version 1.0.0 :
APP_VERSION=1.0.0

Pour utiliser la version 1.1.0 :
APP_VERSION=1.1.0

Appliquer le changement avec :
docker compose up -d

## 8. Publication

docker push isska/agroalert-php:1.0.0

docker push isska/agroalert-php:1.1.0

## 9. Conclusion

Cette activité a permis de pratiquer la construction d'images Docker, la gestion des conteneurs, Docker Compose, les volumes, le versionnement et la publication sur Docker Hub.
