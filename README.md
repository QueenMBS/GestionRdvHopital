\# Application de gestion des rendez-vous hospitaliers



\## Description



Application desktop développée en Java permettant de gérer les rendez-vous d’un centre hospitalier.

\- Ce projet propose une interface graphique intuitive pour :

\- planifier des rendez-vous

\- gérer les patients

\- administrer les utilisateurs

\- suivre les consultations

&#x20; 

\## Objectifs



\- Implémenter une application CRUD complète en Java

\- Manipuler une base de données MySQL

\- Gérer des rôles utilisateurs (admin / utilisateur)

\- Concevoir une interface graphique avec Swing

&#x20; 

\## Fonctionnalités principales

\### Authentification

Connexion sécurisée avec mot de passe hashé (SHA-256)

Gestion des rôles :

\- Admin → accès à tous les rendez-vous→ accès aux rendez-vous du jour→ accès à la liste des utilisateurs et peut la modifier

\- Utilisateur → accès aux rendez-vous du jour→ accès à tous les rendez-vous

\### Gestion des rendez-vous

\- Ajouter un rendez-vous

\- Modifier directement dans le tableau

\- Supprimer / annuler un rendez-vous

\- Filtrer les rendez-vous (nom, service, médecin…)

\### Gestion des utilisateurs

\- Ajouter un utilisateur

\- Supprimer un utilisateur

\- Visualiser la liste des utilisateurs

\- Recherche dynamique

\- Filtrage en temps réel dans les tableaux

\- Recherche multi-colonnes

\## Technologies utilisées

\- Java (Swing)

\- MySQL

\- JDBC

\- SHA-256 (sécurité des mots de passe)

\## Structure du projet

\- Connexion.java → gestion de l’authentification

\- Liste\_rdv.java → affichage des rendez-vous (utilisateur)

\- All\_rdv.java → gestion complète (admin)

\- Ajouter\_rdv.java → ajout de rendez-vous

\- Adduser.java → gestion des utilisateurs

\- ConnexionBdd.java → connexion à la base de données

\## Installation

Cloner le projet



Créer une base de données MySQL nommée gestion\_rdv



Configurer les identifiants dans : ConnexionBdd.java



Exécuter Connexion.java



\## Améliorations possibles

Validation des champs (date, téléphone…)



Interface plus moderne (JavaFX)



Gestion avancée des erreurs



Export des données (Excel – déjà partiellement implémenté)



Architecture MVC plus stricte



\## Ce que j’ai appris

Développement d’interfaces graphiques avec Swing



Interaction Java ↔ MySQL (JDBC)



Gestion d’événements et mise à jour dynamique des données



Implémentation d’un système d’authentification

\## Capture

\[Connexion](images/connexion.png)



\[Liste\_RDV](images/liste\_rdv.png)



\[All\_rdv](images/all\_rdv.png.png)



\[Ajouter\_rdv](images/ajouter\_rdv.png)



\[Adduser](images/adduser\_user.png.png)

