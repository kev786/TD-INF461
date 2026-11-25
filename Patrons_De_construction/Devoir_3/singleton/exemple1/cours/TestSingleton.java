package exemple1.cours;

public class TestSingleton {
    public static void main(String[] args) {
        //utilisation possible
        Singleton.getInstace().op1(1, 2, 3);
        Singleton.getInstace().op2(3, 4, 5);

        //autre facon
        Singleton singl = Singleton.getInstace();
        singl.op1(1, 2 , 3);
        singl.op2(3, 4, 5);
    }
}
