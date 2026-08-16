package calculadora;

import CALCULADORA01.newpackage.Operaciones; //Aqui se importo todo el paquete de la calculadora01 porque se necesito hacer esto para que el archivo operaciones se pueda enlazar en el folder de calculadora
import java.util.Scanner;

public class Calculadora10 {

    public static void main(String[] args) {
        int opc = 0;
        do { //este ciclo lo usamos para que no se repita el proceso si se escoje salir
// estos dos metodos los escribimos porque son los que estoy usando 
            Operaciones.menu(); // Aqui le agregamos el nombre del archivo "OPERACIONES" porque mandamos el metodo menu al archivo operaciones, entonces para llamarlo escribimos el nombre del archivo yu de la clase. En este caso es "Operaciones.menu();"
            opc = Operaciones.opciones(); // 
        } while (opc != 5); //en este ciclo lo que se implemento  fue una sentencia para que si el usuario ingresa un valor diferente a 5 este seguira su ciclo, pero si ingresa 5 se rompera el ciclo

    }

}
