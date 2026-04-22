Application de gestion des rendez-vous hospitaliers
I.	Description
Application desktop développée en Java permettant de gérer les rendez-vous d’un centre hospitalier.
	Ce projet propose une interface graphique intuitive pour :
	planifier des rendez-vous
	gérer les patients
	administrer les utilisateurs
	suivre les consultations
II.	Objectifs
Implémenter une application CRUD complète en Java
	Manipuler une base de données MySQL
	Gérer des rôles utilisateurs (admin / utilisateur)
	Concevoir une interface graphique avec Swing
III.	Fonctionnalités principales
	Authentification
Connexion sécurisée avec mot de passe hashé (SHA-256)
Gestion des rôles :
Admin → accès à tous les rendez-vous→ accès aux rendez-vous du jour→ accès à la liste des utilisateurs et peut la modifier
Utilisateur → accès aux rendez-vous du jour→ accès à tous les rendez-vous
	Gestion des rendez-vous
Ajouter un rendez-vous
Modifier directement dans le tableau
Supprimer / annuler un rendez-vous
Filtrer les rendez-vous (nom, service, médecin…)
	Gestion des utilisateurs
Ajouter un utilisateur
Supprimer un utilisateur
Visualiser la liste des utilisateurs
	Recherche dynamique
Filtrage en temps réel dans les tableaux
Recherche multi-colonnes
IV.	Technologies utilisées
	Java (Swing)
	MySQL
	JDBC
	SHA-256 (sécurité des mots de passe)
V.	Structure du projet
Connexion.java → gestion de l’authentification
Liste_rdv.java → affichage des rendez-vous (utilisateur)
All_rdv.java → gestion complète (admin)
Ajouter_rdv.java → ajout de rendez-vous
Adduser.java → gestion des utilisateurs
ConnexionBdd.java → connexion à la base de données
VI.	Installation
Cloner le projet
Créer une base de données MySQL nommée gestion_rdv
Configurer les identifiants dans : ConnexionBdd.java
Exécuter Connexion.java
VII.	Améliorations possibles
Validation des champs (date, téléphone…)
Interface plus moderne (JavaFX)
Gestion avancée des erreurs
Export des données (Excel – déjà partiellement implémenté)
Architecture MVC plus stricte
VIII.	Ce que j’ai appris
Développement d’interfaces graphiques avec Swing
Interaction Java ↔ MySQL (JDBC)
Gestion d’événements et mise à jour dynamique des données
Implémentation d’un système d’authentification
IX.  Capture
perçu
[Connexion](images/connexion.png)
[Liste_RDV](images/liste_rdv.png)
[All_rdv](images/all_rdv.png.png)
[Ajouter_rdv](images/ajouter_rdv.png)
[Adduser](images/adduser_user.png.png)