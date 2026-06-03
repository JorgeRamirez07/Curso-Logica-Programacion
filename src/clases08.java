import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class clases08 {
    // EJERCICIO
    // EXPLORA EL CONCEPTO DE CLASES Y CREA UN EJEMPLO QUE IMPRLEMENTE UN
    // INICIALIZADOR,
    // ATRIBUTOS Y UNA FUNCION QUE LOS IMPRIMA(TENIENDO EN CUENTA LAS POSIBILIDADES
    // DE TU LENGUAJE)
    // UNA VEZ IMPLEMENTADA,CREALA,ESTABLECE SUS PARAMETROS,MODIFICALOS E IMPRIMELOS
    // UTILIZANDO SU FUNCION

    public static class programador {
        // Atributos
        String nombre;
        String lenguaje;
        int edad; // en años

        public programador(String nombre, String lenguaje, int edad) {
            this.nombre = nombre;
            this.lenguaje = lenguaje;
            this.edad = edad;
        }

        // Funcion para imprimir los atributos
        public void imprimirInfo() {
            System.out.println("Nombre: " + nombre);
            System.out.println("Lenguaje de programacion: " + lenguaje);
            System.out.println("Edad: " + edad);

        }
        // EJERCICIO EXTRA
        // IMPLEMENTA DOS CLASES QUE REPRESENTEN LAS ESTRUCTURAS DE PILA Y
        // COLA(ESTUDIADOS EN EL EJERCICIO 7
        // DEBEN PODER INICIALIZARSE Y DISPONER DE OPERACIONES PARA
        // AÑADIR,ELIMINAR,RETORNAR EL NUMERO DE ELEMENTOS
        // E IMPRIMIR TODO SU CONTENIDO

        public static class Pila {
            private Stack<String> contenido;

            // Constructor sin parámetros para inicializarla vacía
            public Pila() {
                this.contenido = new Stack<>();

            }

            public void push(String elemento) {
                contenido.push(elemento);

            }

            public String pop() {
                if (contenido.isEmpty()) {
                    System.out.println("La pila esta vacia");
                    return null;
                }
                return contenido.pop();

            }

            public int count() {
                return contenido.size();

            }

            public void imprimir() {
                System.out.println("Contenido de la pila: " + contenido);

            }

            public void imprimirInverso() {
                // Empezamos en el último índice (size - 1) y bajamos hasta 0
                for (int i = contenido.size() - 1; i >= 0; i--) {
                    System.out.println(contenido.get(i));
                }
            }
        }

            public static class Cola {
                private Queue<String> contenido;

                public Cola() {
                    this.contenido = new LinkedList<>();
                }

                public void añadir(String elemento) {
                    contenido.add(elemento);
                }

                public String eliminar() {
                    if (contenido.isEmpty()) {
                        System.out.println("Error: La cola está vacía.");
                        return null;
                    }
                    return contenido.poll(); // poll elimina el primero en entrar
                }

                public int contar() {
                    return contenido.size();
                }

                public void imprimir() {
                    System.out.println("Cola actual (Frente al inicio): " + contenido);
                }
            }
        

        public static void main(String[] args) {
            // Crear una instancia de la clase programador
            // programador prog1 = new programador("Juan", "Java", 30);
            // Imprimir la informacion inicial
            // prog1.imprimirInfo();
            // Probar Pila
            Pila miPila = new Pila();
            miPila.push("Manzana");
            miPila.push("Banana");
            miPila.imprimir(); // Imprime: [Manzana, Banana]
            miPila.imprimirInverso();
            System.out.println("Total: " + miPila.count()); // Imprime: 2
            miPila.pop();
            miPila.imprimir(); // Imprime: [Manzana]
            System.out.println("Total: " + miPila.count()); // Imprime: 2

            // Probar Cola
            Cola miCola = new Cola();
            miCola.añadir("Primero");
            miCola.añadir("Segundo");
            miCola.eliminar();
            miCola.imprimir(); // Imprime: [Segundo]
        }
    }
}
