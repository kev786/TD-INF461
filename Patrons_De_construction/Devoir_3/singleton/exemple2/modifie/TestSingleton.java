package exemple2.modifie;

public class TestSingleton {
    public static void main(String[] args) {
        int som = Singleton.getInstance().Somme(2, 5);
        System.out.println("la somme est: " + som);

        int prod = Singleton.getInstance().Produit(2, 5);
        System.out.println("le produit est: " + prod);

        // une instance est deja en cours
        Singleton s1 = Singleton.getInstance(8, 3);
        s1.affiche();

        Singleton s2 = Singleton.getInstance(16, 19);
        s2.affiche();

        System.out.println("Meme instance ? " + (s1 == s2));
    }
}