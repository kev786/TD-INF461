package exemple1.modifie;

public class TestSingleton {
    public static void main(String[] args) {
        //utilisation possible
        Singleton.getInstace().op1(1, 2, 3);
        Singleton.getInstace().op2(3, 4, 5);
        Singleton.getInstace().op3(5, 6, 7);

        //autre facon
        Singleton singl = Singleton.getInstace();
        singl.afficher();
    }
}
