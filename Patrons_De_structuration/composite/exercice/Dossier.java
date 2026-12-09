import java.util.ArrayList;
import java.util.List;

public class Dossier implements ElementFichier {

    private final String nom;
    private final String type;
    private final List<ElementFichier> elements = new ArrayList<>();

    public Dossier(String nom) {
        this.nom = nom;
        this.type = "DOSSIER";
    }

    // Ajouter un élément
    public void ajouter(ElementFichier element) {
        elements.add(element);
    }

    // Supprimer un élément
    public boolean supprimer(ElementFichier element) {
        return elements.remove(element);
    }

    // Obtenir le ième élément
    public ElementFichier obtenir(int index) {
        return elements.get(index);
    }

    // Décrire le dossier et son contenu
    @Override
    public void decrire() {

        System.out.println("Nom : " + nom + " | Type : " + type);

        for (ElementFichier element : elements) {
            System.out.print("   ");
            element.decrire();
        }
    }
}