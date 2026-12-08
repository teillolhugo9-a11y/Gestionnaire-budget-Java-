# Gestionnaire de Budget Personnel (Java)

## 1. Contexte du projet
Ce projet a été réalisé dans le cadre du module **Culture Numérique 3** (Cycle Ingénieur 2A — EPF Campus de Cachan). Il vise à mettre en pratique la gestion de versions décentralisée avec Git et GitHub tout au long du cycle de développement d'une application logicielle.

## 2. Objectifs
- Concevoir une application autonome permettant de suivre ses finances personnelles (revenus, dépenses et solde) depuis un terminal.
- Structurer le code selon les principes de la Programmation Orientée Objet (séparation entre modèle, logique métier, persistance et interface utilisateur).
- Suivre l'évolution du projet avec Git (commits atomiques, fichier `.gitignore`, documentation claire et publication d'une version figée).

## 3. Fonctionnalités réalisées
- **Ajout d'opérations financières :** enregistrement de revenus et de dépenses avec montant, catégorie et description.
- **Calcul automatique du bilan :** affichage en temps réel du total des revenus, du total des dépenses et du solde net.
- **Consultation de l'historique :** affichage formaté de l'ensemble des transactions enregistrées.
- **Persistance locale :** sauvegarde automatique des opérations dans un fichier `transactions.csv` et rechargement automatique au lancement du programme.
- **Contrôle des saisies :** gestion des erreurs de format numérique et blocage des montants négatifs ou nuls.

## 4. Technologies utilisées
- **Langage :** Java (JDK — Programmation Orientée Objet, collections `ArrayList`, entrées/sorties `java.io`).
- **Stockage des données :** Fichier texte structuré au format CSV (`transactions.csv`).
- **Gestion de versions et hébergement :** Git (Git Bash) et GitHub (dépôt public, `README.md`, `.gitignore`, Release `v1.0`).
- **Environnements de développement :** Apache NetBeans IDE et GitHub Codespaces.

## 5. Architecture des sources (`src/`) et exécution
- `src/Transaction.java` : Modèle de données d'une transaction.
- `src/BudgetManager.java` :  calcul du bilan.
- `src/StorageManager.java` : Lecture et écriture dans `transactions.csv`.
- `src/Main.java` : Menu console interactif.

### Commandes d'exécution
```bash
git clone [https://github.com/teillolhugo9-a11y/Gestionnaire-budget-Java-.git](https://github.com/teillolhugo9-a11y/Gestionnaire-budget-Java-.git)
cd Gestionnaire-budget-Java-
javac src/*.java
java -cp src Main
