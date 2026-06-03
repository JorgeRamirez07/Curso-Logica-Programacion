
//Muestra ejemplos de creacion de todas las estructuras soportadas en java 
//Utilizar operaciones de insercion,borrado,actualizacion y ordenacion 
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

public class ejercicio03 {

    // Arrays, Listas, Conjuntos y Mapas
    public static void ejemploArray() {
        System.out.println("Ejemplo con Array:");
        int[] array = { 5, 2, 8, 1, 3 };
        System.out.println("Array inicial:");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Ordenacion del array
        java.util.Arrays.sort(array);
        System.out.println("Array ordenado:");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Ejemplo con ArrayList
    public static void ejemploArrayList() {
        System.out.println("\nEjemplo con ArrayList:");

        java.util.ArrayList<String> arrayList = new java.util.ArrayList<>();
        arrayList.addAll(java.util.Arrays.asList("papaya", "kiwi", "melon"));
        System.out.println("ArrayList inicial: " + arrayList);
        // Insercion de elementos
        arrayList.add("Manzana");
        arrayList.add("Banana");
        arrayList.add("Cereza");
        System.out.println("ArrayList inicial: " + arrayList);
        // Borrado de un elemento
        arrayList.remove("Banana");
        System.out.println("ArrayList despues de borrar Banana: " + arrayList);
        // Actualizacion de un elemento
        arrayList.set(0, "Mango");
        System.out.println("ArrayList despues de actualizar Manzana a Mango: " + arrayList);
        // Ordenacion del ArrayList
        java.util.Collections.sort(arrayList);
        System.out.println("ArrayList ordenado: " + arrayList);
    }

    // Ejemplo con HashSet
    public static void ejemploHashSet() {
        java.util.HashSet<String> hashSet = new java.util.HashSet<>();

        System.out.println("\nEjemplo con HashSet:");
        // Insercion de elementos
        hashSet.add("Rojo");
        hashSet.add("Verde");
        hashSet.add("Azul");
        System.out.println("HashSet inicial: " + hashSet);
        // Borrado de un elemento
        hashSet.remove("Verde");
        System.out.println("HashSet despues de borrar Verde: " + hashSet);
        // Actualizacion de un elemento (no es posible directamente en HashSet, se
        // simula con borrado e insercion)
        hashSet.add("Amarillo");
        System.out.println("HashSet despues de agregar Amarillo: " + hashSet);
        // Ordenacion del HashSet (convertido a lista para ordenar)
        java.util.List<String> sortedList = new java.util.ArrayList<>(hashSet);
        java.util.Collections.sort(sortedList);
        System.out.println("HashSet ordenado (convertido a lista): " + sortedList);
    }

    // Ejemplo con Mapas
    public static void ejemploMapa() {
        System.out.println("\nEjemplo con Mapa:");
        java.util.HashMap<String, Integer> edades = new HashMap<>();
        edades.put("Juan", 25);
        edades.put("María", 30);
        edades.put("Pedro", 22);
        System.out.println("HashMap inicial: " + edades);
        System.out.println(edades.get("María"));

        // Borrado de un elemento
        edades.remove("Pedro");
        System.out.println("HashMap despues de borrar Pedro: " + edades);

        // Actualizacion de un elemento
        edades.put("Juan", 26);
        System.out.println("HashMap despues de actualizar edad de Juan a 26: " + edades);

        // No es posible ordenar un HashMap directamente, pero se puede ordenar por
        // claves o valores
        System.out.println("HashMap ordenado por claves:");
        edades.keySet().stream().sorted().forEach(key -> System.out.println(key + ": " + edades.get(key)));

        int[][] matriz = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        System.out.println(matriz[1][1]);// Imprime 5

    }

    // Ejercicio Extra
    // Crear una agenda de contactos por terminal.
    static class Contacto {
        String nombre;
        String telefono;

        Contacto(String nombre, String telefono) {
            this.nombre = nombre;
            this.telefono = telefono;
        }
    }

    public static void ejemploAgenda() {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Contacto> agenda = new ArrayList<>();
        System.out.println("Bienvenido a tu agenda de contactos");

        // Menu de opciones
        boolean continuar = true;
        while (continuar) {
            System.out.println("\nIngresa la operacion a realizar:");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Actualizar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Mostrar todos");
            System.out.println("6. Salir");

            int variable = scanner.nextInt();
            scanner.nextLine();

            switch (variable) {
                case 1:
                    System.out.println("Vamos a agregar un contacto");
                    agregarContacto(agenda);

                    break;
                case 2:
                    System.out.println("Ingrese el contacto a buscar:");
                    boolean encontrado = false;
                    String buscar = scanner.nextLine();
                    for (int i = 0; i < agenda.size(); i++) {
                        if (agenda.get(i).nombre.equalsIgnoreCase(buscar)) {
                            encontrado = true;
                            System.out.println(
                                    "Contacto encontrado: " + agenda.get(i).nombre + " - " + agenda.get(i).telefono);
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Contacto no encontrado");
                    }

                    break;
                case 3:
                    System.out.println("Ingrese el contacto a actualizar:");
                    buscar = scanner.nextLine();
                    for (int i = 0; i < agenda.size(); i++) {
                        if (agenda.get(i).nombre.equalsIgnoreCase(buscar)) {
                            System.out.println(
                                    "Contacto encontrado: " + agenda.get(i).nombre + " - " + agenda.get(i).telefono);
                            System.out.println("Ingrese el nuevo nombre:");
                            String nuevoNombre = scanner.nextLine();
                            System.out.println("Ingrese el nuevo telefono:");
                            String nuevoTelefono = scanner.nextLine();
                            while (!esTelefonoValido(nuevoTelefono)) {
                                System.out.println("Telefono invalido, ingresa un telefono valido:");

                            }
                            agenda.get(i).nombre = nuevoNombre;
                            agenda.get(i).telefono = nuevoTelefono;
                            System.out.println("Contacto actualizado");
                        }
                    }

                    break;
                case 4:
                    System.out.println("Ingrese el contacto a eliminar:");
                    buscar = scanner.nextLine();
                    for (int i = 0; i < agenda.size(); i++) {
                        if (agenda.get(i).nombre.equalsIgnoreCase(buscar)) {
                            agenda.remove(i);
                            System.out.println("Contacto eliminado");
                        }
                    }
                    break;
                case 5:
                    System.out.println("Mostrando todos los contactos:");
                    for (int i = 0; i < agenda.size(); i++) {
                        System.out.println(agenda.get(i).nombre + " - " + agenda.get(i).telefono);
                    }
                    break;
                default:
                    // Código a ejecutar si no hay coincidencias
            }
        }

    }

    public static void agregarContacto(ArrayList<Contacto> agenda) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Vamos a agregar un contacto");
        System.out.println("Ingresa tu nombre:");
        String nombre = scanner.nextLine();
        System.out.println("Ingresa tu telefono:");
        String telefono = scanner.nextLine();
        while (!esTelefonoValido(telefono)) {
            System.out.println("Telefono invalido, ingresa un telefono valido:");
            telefono = scanner.nextLine();

        }

        agenda.add(new Contacto(nombre, telefono));
    }

    public static boolean esTelefonoValido(String telefono) {
        if (telefono.length() == 0 || telefono.length() > 10) {
            return false;
        }

        for (int i = 0; i < telefono.length(); i++) {
            if (!Character.isDigit(telefono.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        // Llamada al ejemplo de array
        ejemploArray();

        // Llamada al ejemplo de ArrayList
        ejemploArrayList();

        // Llamada al ejemplo de HashSet
        ejemploHashSet();

        // Llamada al ejemplo de Mapa
        ejemploMapa();
        // Llamada al ejemplo de Agenda
        ejemploAgenda();

    }
}
