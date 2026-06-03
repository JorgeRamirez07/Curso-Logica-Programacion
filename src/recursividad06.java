public class recursividad06 {
    // Entender el concepto de recursividad creando una funcion recursiva que
    // imprima
    // numeros del 100 al 0

    public static void cuentaAtras(int numero) {
        // Caso base (cuando debe detenerse)
        if (numero < 0) {
            return;
        }

        // Imprime el número actual
        System.out.println(numero);

        // Llamada recursiva (línea AGREGADA)
        cuentaAtras(numero - 1); // <-- llamada a sí misma
    }

    // EXTRA
    // UTILIZA EL CONCEPTO DE RECURSIVIDAD PARA:
    // CALCULAR EL FACTORIAL DE UN NUMERO CONCRETO(LA FUNCION RECIBE ESE NUMERO)

    public static int factorial(int numerof) {
        if (numerof < 0) {
            System.out.println("El factorial no está definido para números negativos.");
            return -1; // Indicador de error
        }
        if (numerof == 0 || numerof == 1) {
            System.out.println("Entrando: factorial(" + numerof + ")");
            System.out.println("Saliendo: factorial(" + numerof + ") = 1");

            return 1;
        }

        int result = numerof * factorial(numerof - 1);
        System.out.println("Saliendo: factorial(" + numerof + ") = " + result);
        return result;

    }

    // Restar -2 al parametro
    // cuenta = numerof - 1;
    // System.out.println("Numero factorial"+ " " + numerof + " X " + (numerof-1));
    // Multiplicador el contador* parametro

    // suma = cuenta * numerof;
    // int factor = suma * (cuenta-1);
    // System.out.println("Resultado acumulado Numero factorial " + numerof + " X "
    // + (numerof-1)+ " = " + suma);
    // System.out.println("Resultado acumulado " + suma + " X " + (cuenta-1)+ " = "
    // + factor);
    // System.out.println("Resultado acumulado2 " + factor + " X " + (cuenta-2)+ " =
    // " + factor);

    // System.out.println("Resultado Total " + factor);
    // System.out.println("Numero Factorial" + " " + (cuenta-2));
    // factorial(cuenta);

    // int suma = 0;
    // factorial(suma+numerof);
    // System.out.println(numerof);
    // System.out.println("El factorial del numero es"+ numerof);

    // CALCULAR EL VALOR DE UN ELEMENTO CONCRETO(SEGUN SU POSICION)EN LA
    // SUCESION DE FIBONACCI(LA FUNCION RECIBE LA POSICION)
    public static int fibonacci(int n) {
        // Caso base
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;

        }

        int resultado = fibonacci(n - 1) + fibonacci(n - 2);

        System.out.println("Fibonacci de " + n + " es " + resultado);

        return resultado;
    }

    public static void main(String[] args) {
        // cuentaAtras(100);
        // System.out.println("Numero Factorial Inicial 10");
        factorial(10);
        System.out.println(fibonacci(7));
    }
}
