//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Singleton.getInstance().op1(1,2,3);
      Singleton.getInstance().op1(3,4,5);


    }

//Autrs facons

//    public static void main(String[] args) {
//        Singleton sing = Singleton.getInstance();
//        sing.op1(1, 2, 3);
//        sing.op2(3, 4, 5);
//    }
}

