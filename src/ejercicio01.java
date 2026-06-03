import java.util.ArrayList;
import java.util.Arrays;

public class ejercicio01 {

    // Crea ejemplos utilizando todos los tipos de operadores en Java
    public static void main(String[] args) {
        // Operadores Aritmeticos
        int a = 10;
        int b = 5;
        int aa = 5;
        int suma = a + b;
        int resta = a - b;
        int multiplicacion = a * b;
        int division = a / b;
        int modulo = a % b;
        
        System.out.println("Suma:  " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);
        System.out.println("Division: " + division);
        System.out.println("Modulo: " + modulo);

        // Operadores Racionales
        boolean boo = true;
        if (aa == b) {
            System.out.println(boo);
        }
        if (a != b) {
            System.out.println(boo);
        }
        if (a > b) {
            System.out.println(a + " es mayor que " + b);
        }
        if (a < b) {
            System.out.println(boo);
        }
        if (a >= b) {
            System.out.println(a + " es mayor o igual que " + b);
        }
        if (a <= b) {
            System.out.println(a + " es menor o igual que " + b);
        }

        // Operadores Logicos
        boolean x = true;
        boolean y = false;
        System.out.println("x AND y: " + (x && y));
        //Pide que al menos una de las dos sea verdadera
        System.out.println("x OR y: " + (x || y));
        System.out.println("NOT x: " + (!x));

        // Operadores de Asignacion
        int c = 10;
        c += 5; // c = c + 5
        System.out.println("c despues de += 5: " + c);
        c -= 3; // c = c - 3
        System.out.println("c despues de -= 3: " + c);
        c *= 2; // c = c * 2
        System.out.println("c despues de *= 2: " + c);
        c /= 4; // c = c / 4
        System.out.println("c despues de /= 4: " + c);
        c %= 3; // c = c % 3
        System.out.println("c despues de %= 3: " + c);

        // Operadores Unarios
        int d = 5;
        // Los arrays tienen tamaño fijo siempre
        // int[] miArray = new int[10];

        // Ciclo para mostrar los cambios en incremento
        ArrayList<Integer> miListaInc = new ArrayList<>();
        System.out.println("Valor original de d: " + d);
        for (d = 5; d < 10; d++) {
            // int resultado = d ;
            miListaInc.add(d);

        }
        System.out.println("Lista de valores de d en el ciclo creciente: " + miListaInc);

        // Ciclo para mostrar los cambios en decremento
        ArrayList<Integer> miListaDec = new ArrayList<>();
        for (d = 10; d > 2; d--) {
            // int resultado = d ;
            miListaDec.add(d);

        }
        System.out.println("Lista de valores de d en el ciclo decreciente: " + miListaDec);

       
        // Operadores bitwise
        int e = 5;  // En binario: 0101
        int f = 3;  // En binario: 0011
        System.out.println("e AND f: " + (e & f)); // Resultado: 1 (0001)
        System.out.println("e OR f: " + (e | f));  // Resultado: 7 (0111)
        System.out.println("e XOR f: " + (e ^ f)); // Resultado:    6 (0110)    
        System.out.println("NOT e: " + (~e));       // Resultado: -6 (1010 en complemento a dos)

        // Operadores condicionales(ternarios)
        int g = (a > b) ? a : b;
        // Si a es mayor que b, g toma el valor de a; de lo contrario, g toma el valor de b
        System.out.println("El mayor entre a y b es: " + g);


        // Operadores new(para crear objetos)
        String cadena = new String("Hola, Mundo!");
        System.out.println(cadena);

        //UTILIZANDO LAS OPERACIONES CON OPERADORES QUE TU QUIERAS.CREA EJEMPLOS QUE 
        //REPRESENTEN TODOS LOS TIPOS DE ESTRUCTURAS DE CONTROL QUE EXISTEN EN JAVA.


        //CONDICIONAL 
        //Estructura de control if-else
        int edad = 20;
        if (edad >= 18) {
            System.out.println("Eres mayor de edad.");
        } else {
            System.out.println("Eres menor de edad.");
        }
        //Estructura de control switch
        int dia = 3;
        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Día inválido");
        }
        //ITERATIVAS
        //Estructura de control for
        for (int i = 0; i < 5; i++) {
            System.out.println("Iteración número: " + i);
        }
        //Estructura de control while
        int contador = 0;
        while (contador < 5) {  
            System.out.println("Contador: " + contador);
            contador++;
        }   
        //Estructura de control do-while
        int cuenta = 0;
        do {
            System.out.println("Cuenta: " + cuenta);
            cuenta++;
        } while (cuenta < 5);

        //mANEJO DE Excepciones
        try {
            int resultado = a / 0; // Esto lanzará una excepción
        } catch (ArithmeticException e1) {
            System.out.println("Error: División por cero no permitida.");
        } finally {
            System.out.println("Bloque finally ejecutado.");
        }
        //EJERCICIO
        //Crea un programa que imprima porn consola todos los numeros comprendidos entre
        //10 y 55(incluidos),pares y que no son ni el 16 ni multiplos de 3.
        ArrayList<Integer> numerosValidos = new ArrayList<>();
        for (int numero = 10; numero <= 55; numero++){
            if(numero % 2 == 0 && numero !=16 && numero %3 !=0){
                numerosValidos.add(numero);
               
            }
            
        }
         System.out.println("Número par entre 10 y 55, excluyendo 16 y múltiplos de 3: " + numerosValidos);
    }
}
