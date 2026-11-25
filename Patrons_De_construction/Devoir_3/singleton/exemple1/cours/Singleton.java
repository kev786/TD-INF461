package exemple1.cours;

public final class Singleton {
    private static Singleton instance = null;
    //D'autres attribut 
    private String attribut1;
    private int attribut2;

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
    }
}
