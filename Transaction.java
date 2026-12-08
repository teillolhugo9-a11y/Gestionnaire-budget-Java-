public class Transaction {
    private String type;
    private double montant;
    private String categorie;
    private String description;

    public Transaction(String type, double montant, String categorie, String description) {
        this.type = type;
        this.montant = montant;
        this.categorie = categorie;
        this.description = description;
    }

    public String getType() { return type; }
    public double getMontant() { return montant; }
    public String getCategorie() { return categorie; }
    public String getDescription() { return description; }

    public String toCSV() {
        return type + ";" + montant + ";" + categorie + ";" + description;
    }

    @Override
    public String toString() {
        String signe = type.equals("revenu") ? "+" : "-";
        return "[" + categorie + "] " + description + " : " + signe + String.format("%.2f", montant) + " EUR";
    }
}
