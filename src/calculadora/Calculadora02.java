//En este archivo lo que haremos es usar un swiitch para poder elegir una operacion y se ejecute con valores ya establecidos 
package calculadora;
public class Calculadora02 {

    public static void main(String[] args) {
        int a = 0, b = 0;
        double c;
        //llamado de metodos 
        menu();
        opciones();
        suma();
        resta();
        multiplicacion();
        division();
    }

    public static void menu() {// impresion del menu
        System.out.println("MENÙ");
        System.out.println("1.SUMA");
        System.out.println("2.RESTA");
        System.out.println("3.MULTIPLICACIÒN");
        System.out.println("4.DIVISION");
        System.out.println("5.Salir");

    }

    public static void opciones() { // aqui implementamos un swich para que con un valor asiganado a la variable "opc" se le haga el llamado al metodo "suma", para que posteriormente se diriga al metodo suma y cumpla su funcion de realizar una operacion con los valores que ya se le asignaron posteriormente.
        System.out.println("OPCIONES");
        int opc = 1; //se le agina el valor 1 para llamar el metodo suma
        switch (opc) {
            case 1:
                suma(); //en este caso solo se llama el metodo suma por lo que el programa terminara en cuanto muestre los resultados de este metodo
                break;
            case 2:
                resta();
                break;
            case 3:
                multiplicacion();
                break;
            case 4:
                division();
                break;
            case 5:
                System.out.println("salir");//en este caso no es un metodo, pero lo inmplemento en caso de que el valor asignado sea 5 y me muestre el fin del programa
                ;
                break;

        }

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

    public static void multiplicacion() { //implemente ahora una operacion, primero declare dos variables, para posteriormente se ejecute y se llame el metodo
        System.out.println("multiplicacion");
        int a = 15, b = 7;
        System.out.println(a * b);
    }

    public static void division() { //implemente ahora una operacion, primero declare dos variables, para posteriormente se ejecute y se llame el metodo
        System.out.println("division");
        double a = 10, b = 2; // se usa el tipo de valor "double" para que la operacion nos de un valor con decimales y exacto
        System.out.println(a / b);
    }

}
