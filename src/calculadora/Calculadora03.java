package calculadora;
// Se debe de importar esta biblioteca para utilizart el teclado

import java.util.Scanner;
//esta es la clase 
public class Calculadora03 {

    public static void main(String[] args) {
        int opc = 0;
        do { //este ciclo lo usamos para que no se repita el proceso si se escoje salir
// estos dos metodos los escribimos porque son los que estoy usando 
            menu(); // Este va llamar el metodo menu que esta mas abajo
            opc = opciones(); // Este va llamar al metodo opciones el cual usaremos, es un parametro de salida
        } while (opc != 5); //en este ciclo lo que se implemento  fue una sentencia para que si el usuario ingresa un valor diferente a 5 este seguira su ciclo, pero si ingresa 5 se rompera el ciclo

    }

    public static void menu() {
        //Este es el menu, lo que estoy haciendo es imprimir un menu para que usuario vea sus opciones
        System.out.println("MENÙ");
        System.out.println("1.SUMA");
        System.out.println("2.RESTA");
        System.out.println("3.MULTIPLICACIÒN");
        System.out.println("4.DIVISION");
        System.out.println("5.Salir");

    }

    public static int opciones() { //se cambia la variable void a int para que se convierta en un parametro de salida
        int opc = 0, a = 0, b = 0;
        //Aqui imprimo opcion para posteriormente escribir una opcion
        System.out.println("OPCIONES");
        //Aqui declaramos el escaner para poder usarlo posteriormente con el nombre de "scanner"
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresar el numero de operacion deseada");
        opc = scanner.nextInt(); 
        if (opc >= 1 & opc <= 4) { //utilice el if para que se cumpla una sentencia en el cual se pueda llamar solo los metodos suma, resta, multiplicacion y division, y si el valor ingresado es 5 se rompe y no llama ningun metodo 
            System.out.println("Ingresar un valor"); //se ingresa un valor
            a = scanner.nextInt();
            System.out.println("ingresae un valor"); //se ingresa un valor
            b = scanner.nextInt();
        }
        switch (opc) { //aqui en este sitwch se corre dependiendo del valor asignado a la variabe "opc"
            case 1:
                suma(a, b); //parametros de entrada
                break;
            case 2:
                resta(a, b);//parametros de entrada
                break;
            case 3:
                multiplicacion(a, b); //parametros de entrada
                break;
            case 4:
                division(a, b); //parametros de entrada
                break;
            case 5:
                System.out.println("salir"); //si el caso es este, se rompera y se saldra el programa
                ;
                break;

        }
        return opc; //necesitamos que nos devuelva opciones en el principio
    }
    //estos son parametros de entrada para que se puedan ejectuar

    public static void suma(int a, int b) { //se implementan variables para que se usen en la operacion
        System.out.println("suma:");
        // int a = 6, b = 10;
        System.out.println(a + b); 
    }

    public static void resta(int a, int b) { //se implementan variables para que se usen en la operacion
        System.out.println("resta:");

        System.out.println(a - b);
    }

    public static void multiplicacion(int a, int b) { //se implementan variables para que se usen en la operacion 
        System.out.println("multiplicacion:");

        System.out.println(a * b);
    }

    public static void division(float a, float b) { //se implementan variables para que se usen en la operacion
        System.out.println("division:");

        System.out.println(a / b);
    }

}
