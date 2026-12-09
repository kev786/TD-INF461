public class FichierPDF implements ElementFichier {

    private final String nom;
    private final String type;

    public FichierPDF(String nom) {
        this.nom = nom;
        this.type = "PDF";
    }

    @Override
    public void decrire() {
        System.out.println("Nom : " + nom + " | Type : " + type);
    }
}