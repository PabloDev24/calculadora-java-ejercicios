package calculadora;

public class Calculadora01 {

    public static void main(String[] args) {
        int a = 0, b = 0; //esta declaracon de variables por ahora no se van a usar 
        double c;
        //esta llamada de metodos nos ayuda a facilitar el proceso de la ejecucion de programa, ya que solo va utilizar los que ocupemos y no todos al mismo tiempo, pero en este caso se llamaran todos los metodos
        menu();
        opciones();
        suma();
        resta();
        multiplicacion();
        division();
    }

    public static void menu() {
        System.out.println("MENÙ");
        System.out.println("1.SUMA");
        System.out.println("2.RESTA");
        System.out.println("3.MULTIPLICACIÒN");
        System.out.println("4.DIVISION");
        System.out.println("5.Salir");

    }

    public static void opciones() {
        System.out.println("OPCIONES");
    }

    public static void suma() { //implemente ahora una operacion, primero declare dos variables, para posteriormente se ejecute y se llame el metodo
        System.out.println("suma");
        int a = 6, b = 10;
        System.out.println(a + b);
    }

    public static void resta() { //implemente ahora una operacion, primero declare dos variables, para posteriormente se ejecute y se llame el metodo
        System.out.println("resta");
        int a = 15, b = 7;
        System.out.println(a - b);
    }

    public static void multiplicacion() {//implemente ahora una operacion, primero declare dos variables, para posteriormente se ejecute y se llame el metodo
        System.out.println("multiplicacion");
        int a = 15, b = 7;
        System.out.println(a * b);
    }

    public static void division() { //implemente ahora una operacion, primero declare dos variables, para posteriormente se ejecute y se llame el metodo
        System.out.println("division");
        double a = 10, b = 2;
        System.out.println(a / b);
    }

}
