public class FichierTXT implements ElementFichier {

    private final String nom;
    private final String type;

    public FichierTXT(String nom) {
        this.nom = nom;
        this.type = "TXT";
    }

    @Override
    public void decrire() {
        System.out.println("Nom : " + nom + " | Type : " + type);
    }
}