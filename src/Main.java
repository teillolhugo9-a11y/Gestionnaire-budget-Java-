import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BudgetManager manager = new BudgetManager();
        StorageManager.charger(manager);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- GESTIONNAIRE DE BUDGET (JAVA) ---");
            System.out.println("1. Ajouter un revenu");
            System.out.println("2. Ajouter une depense");
            System.out.println("3. Afficher le bilan");
            System.out.println("4. Afficher l'historique");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine().trim();

            if (choix.equals("1") || choix.equals("2")) {
                String type = choix.equals("1") ? "revenu" : "depense";
                System.out.print("Montant (EUR) : ");
                double montant;
                try {
                    montant = Double.parseDouble(scanner.nextLine().replace(",", "."));
                    if (montant <= 0) {
                        System.out.println("Le montant doit etre positif.");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Montant invalide.");
                    continue;
                }

                System.out.print("Categorie : ");
                String categorie = scanner.nextLine();
                System.out.print("Description : ");
                String description = scanner.nextLine();

                manager.ajouterTransaction(new Transaction(type, montant, categorie, description));
                StorageManager.sauvegarder(manager.getTransactions());
                System.out.println("Operation enregistree.");

            } else if (choix.equals("3")) {
                System.out.printf("\nRevenus : +%.2f EUR | Depenses : -%.2f EUR | Solde : %.2f EUR\n",
                        manager.getTotalRevenus(), manager.getTotalDepenses(), manager.getSolde());

            } else if (choix.equals("4")) {
                System.out.println("\n--- HISTORIQUE ---");
                if (manager.getTransactions().isEmpty()) {
                    System.out.println("Aucune transaction enregistree.");
                } else {
                    int i = 1;
                    for (Transaction t : manager.getTransactions()) {
                        System.out.println(i++ + ". " + t);
                    }
                }

            } else if (choix.equals("5")) {
                System.out.println("Fermeture du programme.");
                break;
            } else {
                System.out.println("Option invalide.");
            }
        }
        scanner.close();
    }
}
