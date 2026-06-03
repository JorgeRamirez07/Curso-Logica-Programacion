import java.util.ArrayList;

public class Valor_Referencia05 {
    //Muestra ejemplos de asignacion e variables por valor y por referencia segun el tipo de dato
    //Muestra ejemplos de funciones con variables que se les pasan por valor y por referencia
    // y como se comportan en cada caso en el momento de modificar su valor
    //Tipos de datos primitivos: int, double, boolean, char
    //Tipos de datos por referencia: String, Arrays, Objetos

    //Tipos de datos primitivos (por valor)
    public static void modificarPrimitivo(){
        int numero1 = 5;
        numero1 = numero1 + 10;
        int numero2 = numero1 + 15;
        System.out.println("Dentro de modificarPrimitivo: " + numero1);
        
        System.out.println("Numero2 despues de modificar numero1: " + numero2);
        numero1 = 50;
        System.out.println("Numero1 despues de reasignar valor: " + numero1);
    }
    //Tipos de datos por referencia (String)
    public static void modificarCadena(String texto){
        texto = texto + " Modificado";
        System.out.println("Dentro de modificarCadena: " + texto);
    }
    //Funciones de datos por rerefencia (Arrays)
    public static void modificarArraysList(ArrayList<String> lista){
        ArrayList<String> miLista = new ArrayList<>();
        ArrayList<String> miLista2 = new ArrayList<>();
        miLista.add("Elemento1");
        miLista.add("Elemento2");
        miLista2 = miLista;
        miLista2.add("Elemento3");
        System.out.println("ArrayList: " + miLista.toString());
        System.out.println("ArrayList numero 2: " + miLista2.toString());
        miLista.add("Nuevo Elemento");
        System.out.println("ArrayList despues de agregar nuevo elemento: " + miLista.toString());
        System.out.println("ArrayList  2 despues de agregar nuevo elemento al primero: " + miLista2.toString());
    }

    //Ejercicio Extra
    //Programa 1 que recibe dos parametros por valor definidos como variables anteriormente
    // y los intercambia
    
   
    public static void programaXValor(int a,int b){
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("Dentro de programaXValor: a = " + a + " b = " + b);

    }

    //Programa 2 que recibe dos parametros por referencia y los intercambia
    public static void programaXReferencia(ArrayList<Integer> lista1, ArrayList<Integer> lista2){

        lista1.add(1);
        lista1.add(3);
        lista1.add(5);
        lista1.add(7);
        lista1.add(9);

        lista2.add(2);
        lista2.add(4);
        lista2.add(6);
        lista2.add(8);

        System.out.println("Lista1: " + lista1 + " Lista2: " + lista2);
        ArrayList<Integer> ListaTemp = new ArrayList<Integer>();
        ListaTemp = lista1;
        lista1 = lista2;
        lista2 = ListaTemp;
        
        
        System.out.println("Nueva lista 1" + lista1 + "Nueva Lista 2" + lista2);
    }


    public static void main(String args []){

        modificarPrimitivo();
        modificarCadena("Hola Mundo");
        ArrayList<String> lista = new ArrayList<>();
        modificarArraysList(lista);

        //Ejercicio Extra
        int a = 10;
        int b = 20;
        System.out.println("Antes de programaXValor: a = " + a + " b = " + b);
        programaXValor(a,b);

        ArrayList<Integer> lista1 = new ArrayList<Integer>();
        ArrayList<Integer> lista2 = new ArrayList<Integer>();
        programaXReferencia(lista1, lista2);
        
    }
}
