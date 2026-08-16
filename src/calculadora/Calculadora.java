package calculadora;

public class Calculadora {

    public static void main(String[] args) { //esta es la clase principal, la cual  al ejecutar el programa sera el primero en funcionar
        //Aqui declaramos variables para poder usarlas
      int a = 0, b = 0;
        double c;
        //En esta seccion se llama llamada de metodos los cuales no van a tener un parametro el cual nos facilita a la hora de crear diferentes procesos sin saturas un solo metodo el  principal
        menu();
        opciones();
        suma();
        resta();
        multiplicacion();
        division();
    }
    public static void menu(){ //este es un metodo que no tiene parametros, aqui se usa simplemente para imprimir el nombre menu
    System.out.println("MENU");
    
    }
    public static void opciones(){//este metodo que me va mostrar un menu para mas adelante agregar algo para que podamos escojer uno 
    System.out.println("OPCIONES");
    System.out.println("1.SUMA");
    System.out.println("2.RESTA");
    System.out.println("3.MULTIPLICACIÒN");
    System.out.println("4.DIVISION");
    }
    public static void suma(){// en este metodo vamos a implementar una suma, aqui solo se llama este metodo para que nos muestre el mensaje de suma
    
    System.out.println("suma");
    }
    public static void resta(){ // en este metodo vamos a implementar una resta, aqui solo se llama este metodo para que nos muestre el mensaje de resta
    
    System.out.println("resta");
    }
     public static void multiplicacion(){ // en este metodo vamos a implementar una multiplicacion, aqui solo se llama este metodo para que nos muestre el mensaje de multiplicar
    
    System.out.println("multiplicacion");
    }
      public static void division(){ // en este metodo vamos a implementar una division, aqui solo se llama este metodo para que nos muestre el mensaje de division
    
    System.out.println("division");
    }
}
