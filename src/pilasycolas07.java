import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class pilasycolas07 {
    // EJERCICIO
    // IMPLEMENTA Los MECANISMOS DE INTRODUCCION Y RECUPERACION DE ELEMENTOS PROPIOS
    // DE LAS PILAS(STACKS - LIFO) Y COLAS(QUEUES - FIFO)
    // UTILIZANDO UNA ESTRUCTURA DE ARRAY O LISTA(DEPENDIENDO DE LAS POSIBILIDADES
    // DEL LENGUAJE).

    // PILA: ESTRUCTURA DE DATOS QUE SIGUE EL PRINCIPIO LIFO (ULTIMO EN ENTRAR,
    // PRIMERO EN SALIR)
    public static void Pila() {
        Stack<String> pila = new Stack<>();
        // Introduccion de elementos en la pila
        pila.push("Manazana");
        pila.push("Banana");
        pila.push("Cereza");
        System.out.println("Pila inicial: " + pila);

        // Recuperacion de elementos de la pila
        String elemento = pila.pop(); //
        System.out.println(elemento);
        System.out.println("Pila despues de hacer pop: " + pila);
        String cima = pila.peek(); //
        System.out.println("Despues de hacer peek: " + cima);

    }

    public static void Cola() {
        Queue<String> cola = new LinkedList<>();
        // Introduccion de elementos en la cola
        cola.add("Perro");
        cola.add("Gato");
        cola.add("Pajaro");
        cola.add("Pato");
        System.out.println("Cola inicial: " + cola);
        // Recuperacion de elementos de la cola
        String primero = cola.poll(); //
        String siguiente = cola.peek();
        System.out.println("Elemento eliminado de la cola: " + primero);
        System.out.println("Cola despues de hacer poll: " + cola);
        System.out.println("Siguiente elemento en la cola: " + siguiente);

    }
    // JERCICIO EXTRA
    // UTILIZANDO LA IMPLEMENTACION DE PILA Y CADENAS DE TEXTO,SIMULA EL MECANISMO
    // ADELANTE/ATRAS DE UN NAVEGADOR WEB
    // CREA UN PROGRAMA EN EL QUE PUEDAS NAVEGAR A UNA PAGINA O INDICARLE QUE TE
    // QUIERES DESPLAZAR ADELANTE O ATRAS,MOSTRANDO EN CADA
    // CASO EL NOMBRE DE LA WEB.
    // LAS PALABRAS "ADELANTE", "ATRAS" DESENCADENAN ESTA ACCION, EL RESTO SE
    // INTERPRETA COMO EL NOMBRE DE UNA NUEVA WEB.

    public static void NavegadorWeb() {
        Stack<String> stack = new Stack<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Introduce una nueva web o 'ADELANTE'/'ATRAS/'SALIR': ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("salir")) {
                System.out.println("Saliendo del navegador...");

            } else if (input.equalsIgnoreCase("adelante")) {
                break;
            } else if (input.equalsIgnoreCase("atras")) {
                if (stack.size() > 0) {
                    stack.pop();

                } else {
                    System.out.println("No hay paginas anteriores en el historial.");
                }

            } else {
                stack.push(input);
                System.out.println("Navegando a: " + input);
                System.out.println("Historial de navegacion: " + stack);
            }
            // Mostrar la pagina actual
            if (stack.size() > 0) {
                // stack.peek() es igual a stack[len(stack)-1] en Py
                System.out.println("Has navagado a: " + stack.peek() + ".");
            } else {
                System.out.println("No hay paginas en el historial.");
            }
        }
    }

    // UTILIZANDO LA IMPLEMENTACION DE COLA Y CADENAS DE TEXTO,SIMULA EL MECANISMO
    // DE UNA IMPRESORA COMPARTIDA QUE RECIBE DOCUMENTOS
    // Y LOS IMPRIME CUANDO ASI LE INDICA.
    // LA PALABRA "IMPRIMIR" IMPRIME UN ELEMENTO DE LA COLA,EL RESTO DE PALABRAS SE
    // INTERPRETAN COMO NOMBRES DE DOCUMENTOS.

    public static void impresora() {

        Queue<String> cola = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Introduce un nuevo documento o 'IMPRIMIR'/'SALIR': ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("salir")) {
                System.out.println("Saliendo de la impresora...");
                break;
            } else if (input.equalsIgnoreCase("Imprimir")) {
                if (cola.size() > 0) {
                System.out.println("Imprimienndo documento: " + cola.poll());
                }
            } else {
                cola.add(input);
            }
            System.out.println("Cola de Impresion: " + cola);
            // Imprimir el siguiente documento
        }
    }

    public static void main(String[] args) {
        // Pila();
        // Cola();
        // NavegadorWeb();
        impresora();
    }
}
