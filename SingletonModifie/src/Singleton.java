public class Singleton {

    private static Singleton instance = null;
    //D'autres attributs classiques et non static

    private String valeur;

    public Singleton() {
        super();
    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public void op1(int a, int b) {
        this.valeur = "bonjour";
    }

    public void op2(int a, int b) {   }
}
