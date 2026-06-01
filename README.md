Exercice JAVA - BankManager

Description

Ce projet est une application Java simple qui simule la gestion de différents types de comptes bancaires à travers le concept d’héritage.

On y retrouve une classe de base `BankAccount` et trois classes filles :

* CheckingAccount (compte courant)
* SavingsAccount (compte épargne)
* COD (certificat de dépôt)

Chaque type de compte hérite des attributs de base et peut avoir des caractéristiques spécifiques.


Structure du projet

Classe BankAccount

Classe mère représentant un compte bancaire générique.

Attributs :

* account : numéro du compte
* balance : solde du compte


Classe CheckingAccount

Hérite de BankAccount.

Attribut supplémentaire :

* limit : limite de découvert du compte courant


Classe SavingsAccount

Hérite de BankAccount.

Attribut supplémentaire :

* limit : (utilisé ici pour simplification pédagogique)


Classe COD

Hérite de BankAccount.

Attribut supplémentaire :

* limit : (utilisé ici pour simplification pédagogique)

Fonctionnement

Dans la classe Main, le programme :

1. Crée des instances des trois types de comptes
2. Affiche leurs informations (numéro, solde, limite)
3. Modifie les valeurs des comptes
4. Réaffiche les nouvelles informations


Objectifs pédagogiques

* Comprendre l’héritage en Java (`extends`)
* Utiliser les constructeurs et `super()`
* Manipuler des objets et leurs attributs
* Afficher et modifier les données d’un objet



Exemple d’exécution


Compte courant: Numéro du compte: 6847407791, Solde du compte: 200000.0, Limite: 2000000.0
Compte épargne: Numéro du compte: 3756546443, Solde du compte: 650000.0, Limite: 5000000.0
Certificat de dépôt: Numéro du compte: 4561237890, Solde du compte: 200000.0, Limite: 2000000.0


## Auteur
Yeo Germain