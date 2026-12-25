# Procédure de déploiement – AgroAlert Docker

## 1. Prérequis

- Windows 11
- Docker Desktop installé et démarré
- Docker Compose disponible
- Accès à Internet

## 2. Récupération du projet

Ouvrir PowerShell et se placer dans le dossier projet-docker.

## 3. Configuration

Vérifier le fichier .env :

APP_VERSION=1.1.0
APP_PORT=8082
APP_NAME=agroalert-compose

Le fichier .env.example sert de modèle de configuration.

## 4. Récupération de l'image

Pour télécharger la version 1.1.0 :

docker pull isska/agroalert-php:1.1.0

## 5. Démarrage

Exécuter :

docker compose up -d

## 6. Vérification

Vérifier le conteneur :

docker compose ps

Ouvrir dans un navigateur :

http://localhost:8082

## 7. Arrêt

Pour arrêter et supprimer le conteneur et le réseau du projet :

docker compose down

## 8. Conclusion

Cette procédure permet de déployer l'application AgroAlert à partir de son image Docker publiée sur Docker Hub.
