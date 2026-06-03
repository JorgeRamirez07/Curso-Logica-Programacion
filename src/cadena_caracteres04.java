import java.util.Scanner;

public class cadena_caracteres04 {
    // Muestra ejemplos de todas las operaciones que puedes realizar con cadenas de
    // caracteres
    // Acceso a caracteres
    // individuales,subcadenas,longitud,concatenacion,repeticion,recorrido,conversion
    // a mayusculas y minusculas,
    // reemplazo,division,union,interpolacion,verificacion de prefijos y sufijos

    public static String CadenaTexto = "Hola Mundo";

    // Operaciones de manipulacion de cadenas de caracteres
    public static void accesoCaracteres(String CadenaTexto) {

        char caracter = CadenaTexto.charAt(0);
        System.out.println("Primer caracter: " + caracter);
    }

    public static void subcadenas(String CadenaTexto) {
        String subcadena = CadenaTexto.substring(0, 4);
        System.out.println("Subcadena (0-4): " + subcadena);
    }

    public static void ReemplazoCaracteres(String CadenaTexto) {
        String nuevaCadena = CadenaTexto.replace("Mundo", "JAVA");
        System.out.println("Cadena despues del reemplazo: " + nuevaCadena);
    }

    public static void Mayus(String CadenaTexto) {
        String mayusculas = CadenaTexto.toUpperCase();
        System.out.println("Cadena en mayusculas: " + mayusculas);
    }

    public static void Minus(String CadenaTexto) {
        String minusculas = CadenaTexto.toLowerCase();
        System.out.println("Cadena en minusculas: " + minusculas);
    }

    public static void espaciosEnBlanco(String CadenaTexto) {
        String cadenaConEspacios = "   Hola Mundo   ";
        String cadenaSinEspacios = cadenaConEspacios.trim();
        System.out.println("Cadena original: '" + cadenaConEspacios + "'");
        System.out.println("Cadena sin espacios: '" + cadenaSinEspacios + "'");
    }

    public static void longitud(String CadenaTexto) {
        int longitud = CadenaTexto.length();
        System.out.println("Longitud de la cadena: " + longitud);
    }

    public static void buscar(String CadenaTexto) {
        String contiene = CadenaTexto.indexOf("Mundo") != -1 ? "Si" : "No";
        int indice = CadenaTexto.indexOf("Mundo");
        int indice2 = CadenaTexto.indexOf("o", 3);
        System.out.println("La cadena contiene 'Mundo': " + contiene);
        System.out.println("Indice de 'Mundo': " + indice);
        System.out.println("Indice de 'n' a partir del indice 3: " + indice2);
    }

    // OPERACIONES DE COMPARACION
    public static void compararCadenas(String CadenaTexto) {
        String otraCadena = "HOLA MUNDO";
        boolean igual = CadenaTexto.equals(otraCadena);
        boolean igualIgnoreCase = CadenaTexto.equalsIgnoreCase(otraCadena);
        int comparacion = CadenaTexto.compareTo(otraCadena);
        System.out.println("Cadenas iguales: " + igual);
        System.out.println("Cadenas iguales (ignorando mayusculas/minusculas): " + igualIgnoreCase);
        System.out.println("Resultado de la comparacion lexicografica: " + comparacion);
        System.out.println("El resultado de 32 es la diferencia entre el valor ASCII de 'H' y 'h'");
    }

    // OPERACIONES DE CONVERSION Y COMPOSICION
    // CONCATENACION
    public static void concatenacion(String CadenaTexto) {
        String otraCadena = " - Bienvenidos a Java";
        String resultado = CadenaTexto.concat(otraCadena);
        System.out.println("Cadena despues de la concatenacion: " + resultado);
    }

    public static void conversiones(String CadenaTexto) {
        int numero = Integer.parseInt("123");
        int suma = numero + 100;
        String numeroCadena = Integer.toString(456);
        System.out.println("Conversion de cadena a numero: " + numero);
        System.out.println("Suma despues de la conversion: " + suma);
        System.out.println("Conversion de numero a cadena: " + numeroCadena);
    }

    public static void conversionArreglos(String CadenaTexto) {
        char[] caracteres = CadenaTexto.toCharArray();
        System.out.println("Conversion de cadena a arreglo de caracteres:");
        for (char c : caracteres) {
            System.out.println(c);
        }
    }

    // EJERCICIO EXTRA
    // CREA UN PROGRAMA QUE ANALICE DOS PALABRAS DIFERENTES Y REALICE
    // COMPROBACIONEES PARA
    // DESCUBRIR SI SON:

    // PALINDROMOS
    // PALABRA QUE SE LEE IGUAL DE IZQUIERDA A DERECHA QUE DE DERECHA A IZQUIERDA
    public static boolean esPalindromo(String palabra) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa una palabra para verificar si es palindromo:");
        String palabraInput = scanner.nextLine();
        String palabraInvertida = new StringBuilder(palabraInput).reverse().toString();
        if (palabraInput.equalsIgnoreCase(palabraInvertida)) {
            System.out.println("La palabra es un palindromo.");
            return true;
        } else {
            System.out.println("La palabra no es un palindromo.");
            return false;
        }
    }

    // ANAGRAMAS
    public static void Anagramas(String palabra1, String palabra2) {
        String s1 = palabra1.toLowerCase().replaceAll("\\s", "");
        String s2 = palabra2.toLowerCase().replaceAll("\\s", "");

        // Comprobar si tienen la misma longitud
        if (s1.length() != s2.length()) {
            System.out.println("No son anagramas.");
            return;
        }
        // Convertir a arreglos de caracteres y ordenar
        char[] arreglo1 = s1.toCharArray();
        char[] arreglo2 = s2.toCharArray();

        // Ordenar los arreglos
        java.util.Arrays.sort(arreglo1);
        java.util.Arrays.sort(arreglo2);

        // Comparar los arreglos ordenados
        if (java.util.Arrays.equals(arreglo1, arreglo2)) {
            System.out.println("Son anagramas.");
        } else {
            System.out.println("No son anagramas.");
        }
        // TODO
    }

    // ISOGRAMAS
    // PALABRA EN LA QUE NINGUNA LETRA SE REPITE
    public static void esIsograma(String palabra) {
        char[] caracteres = palabra.toLowerCase().toCharArray();
        for (int i = 0; i < caracteres.length; i++) {
            for (int j = i + 1; j < caracteres.length; j++) {
                if (caracteres[i] == caracteres[j]) {
                    System.out.println("No es un isograma.");
                    return;
                } else {
                    System.out.println("Es un isograma.");
                    return;
                }
            }
        }
        // TODO
    }

    public static void main(String[] args) {
        accesoCaracteres(CadenaTexto);
        subcadenas(CadenaTexto);
        ReemplazoCaracteres(CadenaTexto);
        Mayus(CadenaTexto);
        Minus(CadenaTexto);
        espaciosEnBlanco(CadenaTexto);
        longitud(CadenaTexto);
        buscar(CadenaTexto);
        System.out.println("-----Operaciones de comparacion-----");
        compararCadenas(CadenaTexto);
        System.out.println("-----Operaciones de conversion y composicion-----");
        concatenacion(CadenaTexto);
        conversiones(CadenaTexto);
        conversionArreglos(CadenaTexto);
        System.out.println("-----Ejercicio Extra-----");
        esPalindromo(CadenaTexto);
        Anagramas("Roma", "Amor");
        esIsograma("Hola");

    }
}
