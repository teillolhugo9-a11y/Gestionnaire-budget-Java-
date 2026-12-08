import java.io.*;
import java.util.List;

public class StorageManager {
    private static final String FICHIER = "transactions.csv";

    public static void sauvegarder(List<Transaction> transactions) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FICHIER))) {
            for (Transaction t : transactions) {
                writer.println(t.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    public static void charger(BudgetManager manager) {
        File file = new File(FICHIER);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                String[] parts = ligne.split(";", 4);
                if (parts.length == 4) {
                    manager.ajouterTransaction(
                        new Transaction(parts[0], Double.parseDouble(parts[1]), parts[2], parts[3])
                    );
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erreur lors du chargement : " + e.getMessage());
        }
    }
}
