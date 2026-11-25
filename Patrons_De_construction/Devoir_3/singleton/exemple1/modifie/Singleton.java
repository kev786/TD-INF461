package exemple1.modifie;

public final class Singleton {
    private static Singleton instance = null;
    //D'autres attribut 
    private String attribut1;
    private int attribut2;
    private double attribut3;  // <-ajout

    // Constructeur de l'objet
    private Singleton(){
        //presence d'un constructeur prive 
        super();
    }

    //Methode renvoyant une instance de la class Singleton
    public static Singleton getInstace(){
        if (instance == null) {
            instance = new Singleton();
        }
        return  instance;
    }

    //D'autre methode classiques
    public void op1(int x, int y, int z){
        this.attribut1 = "bonjou";
    }

    public void op2(int x, int y, int z){
        this.attribut2 = x + y + z;
    }

    public void op3(int x, int y, int z){ // <- ajout
        this.attribut3 = (x + y + z) / 3.0;
    }

    public void afficher(){ // <- ajout
        System.out.println("attribut1 =" + attribut1 + ", attribut2 =" + attribut2
            + ", attribut3 = " + attribut3
        );
    }
}
