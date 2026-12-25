# Procédure de diagnostic – AgroAlert Docker

## 1. Vérifier Docker

Exécuter :

docker version

Cette commande permet de vérifier le client et le moteur Docker.

## 2. Vérifier les conteneurs

Exécuter :

docker compose ps

Cette commande affiche l'état des services.

## 3. Consulter les journaux

Exécuter :

docker compose logs

Pour suivre les journaux en temps réel :

docker compose logs -f

## 4. Vérifier la configuration

Exécuter :

docker compose config

Cette commande permet de détecter les erreurs de configuration YAML et de vérifier les variables d'environnement.

## 5. Vérifier les ports

Exécuter :

docker port agroalert-compose

Le port attendu est 8082 vers le port 80 du conteneur.

## 6. Tester l'application

Ouvrir :

http://localhost:8082

Pour tester le contrôle de santé :

http://localhost:8082/health.php

Le résultat attendu est OK.

## 7. Redémarrer le service

Exécuter :

docker compose restart

## 8. Conclusion

Ces commandes permettent d'identifier les problèmes courants liés au moteur Docker, au conteneur, aux ports et à l'application PHP.
