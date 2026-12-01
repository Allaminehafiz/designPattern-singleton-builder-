public class Singleton {

    private static Singleton instance = null;
    //D'autres attributs classiques et non static

    private String attribut1;
    private String attribut2;

    public Singleton() {
        super();
    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public void op1(int x, int y, int z) {
        this.attribut1 = "bonjour";
    }

    public void op2(int x, int y, int z) {   }
}
