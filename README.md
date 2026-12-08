# Gestionnaire de Budget Personnel (Java)

## Contexte du projet
Ce projet a été réalisé dans le cadre du module **Culture Numérique 3** (Cycle Ingénieur 2A - EPF Campus de Cachan) afin d'appliquer les principes de gestion de versions avec Git et GitHub sur un projet orienté objet en Java.

## Architecture des sources (`src/`)
- `src/Transaction.java` : Modèle représentant une opération financière (revenu ou dépense).
- `src/BudgetManager.java` : Logique métier de stockage en mémoire et calcul des totaux et du solde.
- `src/StorageManager.java` : Persistance des données par lecture et écriture dans un fichier CSV local (`transactions.csv`).
- `src/Main.java` : Interface console interactive permettant de piloter l'application.

## Comment ouvrir et exécuter le projet

### Méthode 1 : Depuis un terminal (ligne de commande)
1. Cloner le dépôt :
   ```bash
   git clone [https://github.com/teillolhugo9-a11y/Gestionnaire-budget-Java-.git](https://github.com/teillolhugo9-a11y/Gestionnaire-budget-Java-.git)
   cd Gestionnaire-budget-Java-

javac src/*.java


mkdir -p src
git mv *.java src/ 2>/dev/null || true

cat << 'EOF' > README.md
# Gestionnaire de Budget Personnel (Java)

## Contexte du projet
Ce projet a ete realise dans le cadre du module Culture Numerique 3 (Cycle Ingenieur 2A - EPF Campus de Cachan) afin d'appliquer les principes de gestion de versions avec Git et GitHub sur un projet oriente objet en Java.

## Architecture des sources (src/)
- src/Transaction.java : Modele representant une operation financiere (revenu ou depense).
- src/BudgetManager.java : Logique metier de stockage en memoire et calcul des totaux et du solde.
- src/StorageManager.java : Persistance des donnees par lecture et ecriture dans un fichier CSV local (transactions.csv).
- src/Main.java : Interface console interactive permettant de piloter l'application.

## Comment ouvrir et executer le projet
1. Cloner le depot : git clone [https://github.com/teillolhugo9-a11y/Gestionnaire-budget-Java-.git](https://github.com/teillolhugo9-a11y/Gestionnaire-budget-Java-.git)
2. Se placer dans le dossier : cd Gestionnaire-budget-Java-
3. Compiler les sources : javac src/*.java
4. Lancer le programme : java -cp src Main
