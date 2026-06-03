public class ejercicio02 {
    // Funciones definidas por el usuario
    // Funcion simple
    public static void miFuncion() {
        System.out.println("Esta es una funcion definida por el usuario.");
    }

    // Funcion con parametros y retorno
    public static int suma(int x, int y) {
        int b = 10; // Variable local
        return x + y + b;

    }

    // Funcion con numero variable de argumentos
    // "..."" indica que puede recibir varios argumentos y se llama varargs
    public static void variableArgGreetings(String... names) {
        for (String name : names) {
            System.out.println("Hello, " + name + "!");
        }
    }

    // VARIABLES LOCAL Y GLOBAL
    static int globalVar = 20; // Variable global

    // Ejercicio Extra
    // Crea una funcion que reciba dos parametros String y retorne un numero entero
    // La funcion imprime todos los numeros del 1 al 100.Teniendo en cuenta que:
    // Si el numero es multiplo de 3,muestra la cadena de texto del primer parametro
    // Si el numero es multiplo de 5,muestra la cadena de texto del segundo
    // parametro
    // Si el numero es multiplo de ambos,muestra la concatenacion de ambos
    // parametros
    // La funcion retorna el numero de veces que se ha impreso una cadena de texto
    // en lugar del numero

    public static int ejercicioExtra(String str1, String str2) {
        int cuenta = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(str1 + str2);
                
            } else if (i % 3 == 0) {
                System.out.println(str1);
                
            } else if (i % 5 == 0) {
                System.out.println(str2);
                
            } else {
                System.out.println(i);
                cuenta++;
                
            }

        }
        return cuenta;
    }

    public static void main(String[] args) {
        // Llamando a las funciones
        miFuncion();
        System.out.println("La suma es: " + suma(5, 6));
        variableArgGreetings("Alice", "Bob", "Charlie");
        // Accediendo a la variable global
        System.out.println("Valor de la variable global: " + globalVar);
        // Llamando a la funcion del ejercicio extra
        System.out.println("Numero de veces que se imprimio una cadena: " + ejercicioExtra("Fizz", "Buzz"));

    }

}
