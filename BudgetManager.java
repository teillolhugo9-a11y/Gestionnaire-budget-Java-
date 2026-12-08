import java.util.ArrayList;
import java.util.List;

public class BudgetManager {
    private List<Transaction> transactions;

    public BudgetManager() {
        this.transactions = new ArrayList<>();
    }

    public void ajouterTransaction(Transaction t) {
        transactions.add(t);
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public double getTotalRevenus() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getType().equals("revenu")) {
                total += t.getMontant();
            }
        }
        return total;
    }

    public double getTotalDepenses() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getType().equals("depense")) {
                total += t.getMontant();
            }
        }
        return total;
    }

    public double getSolde() {
        return getTotalRevenus() - getTotalDepenses();
    }
}
