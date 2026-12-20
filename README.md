# Lab 18 — ConfigMaps et Secrets sur Kubernetes

## Déployer l’application Spring Boot

![Déploiement initial de Spring Boot dans VS Code](captures/l18-02-initial.png)

Le Pod Spring Boot démarre dans le namespace `lab18` avec une image construite avec Podman.

## Créer et utiliser les ConfigMaps

![Création des ConfigMaps depuis la commande et le manifeste](captures/l18-03-config.png)

Deux ConfigMaps enregistrent le message et l’environnement par ligne de commande et par manifeste YAML.

![Configuration injectée comme variables d’environnement](captures/l18-04-env.png)

Le Pod reçoit les valeurs de `APP_MESSAGE` et `APP_ENVIRONMENT` depuis le ConfigMap.

![Fichier de configuration monté dans le Pod](captures/l18-05-file.png)

Le ConfigMap fournit le fichier `/config/application.properties` au conteneur.

## Fournir les identifiants et tester MariaDB

![Création des Secrets par commande et par manifeste YAML](captures/l18-06-secrets.png)

Les deux Secrets contiennent les clés `username` et `password`. Le manifeste généré avec les valeurs encodées en Base64 reste local.

![Déploiements Spring Boot et MariaDB avec références au Secret](captures/l18-07-injection.png)

Le Deployment fournit les identifiants à Spring Boot par des références au Secret. MariaDB est accessible dans le namespace via `mysql-service`.

![Connexion JDBC à MariaDB vérifiée dans Chrome](captures/l18-08-db.png)

La réponse de `/database` confirme la connexion à la base `demo`.

## Modifier la configuration sans reconstruire l’image

![Mise à jour du ConfigMap et redémarrage du Deployment](captures/l18-09-restart.png)

Le Deployment redémarre après la modification du ConfigMap. L’identifiant de l’image reste le même.

![Message du ConfigMap mis à jour dans Chrome](captures/l18-10-message.png)

La réponse de `/hello` affiche la nouvelle valeur après le redémarrage.
