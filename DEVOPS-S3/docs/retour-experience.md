# Retour d'expérience – Activité S3 Docker

La réalisation de cette activité S3 m'a permis de découvrir et de mettre en pratique les principes fondamentaux de la conteneurisation avec Docker. L'objectif était de déployer une application PHP avec Apache dans un environnement isolé et reproductible.

J'ai commencé par installer Docker Desktop sous Windows avec WSL2, puis j'ai vérifié le fonctionnement du moteur Docker à l'aide de l'image Hello World. J'ai ensuite créé un Dockerfile basé sur PHP 8.2 avec Apache afin de construire les images de mon application AgroAlert.

La gestion des versions 1.0.0 et 1.1.0 m'a permis de comprendre l'importance du versionnement et la possibilité de revenir à une version antérieure en cas de problème. J'ai également appris à utiliser Docker Compose, les variables d'environnement du fichier .env et le fichier .env.example pour simplifier la configuration du déploiement.

Le test du Bind Mount a été particulièrement instructif. Il m'a permis de constater que les modifications réalisées sur les fichiers locaux peuvent apparaître immédiatement dans le conteneur sans reconstruire l'image.

J'ai rencontré quelques difficultés lors de la configuration de Docker et de la rédaction des fichiers Compose. Leur résolution m'a permis de mieux comprendre les commandes Docker, la consultation des journaux et l'inspection des conteneurs.

Enfin, j'ai publié les deux versions de mon image sur Docker Hub. Cette activité m'a permis de renforcer mes compétences en conteneurisation, en déploiement et en gestion des versions. Ces acquis seront utiles dans mes futurs projets de développement et de DevOps.
