import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArbolBMas arbol = new ArbolBMas(4);
        Pruebas.ejecutarPruebas();

        int opcion;

        do {
            System.out.println("\n1. Insertar");
            System.out.println("2. Buscar");
            System.out.println("3. Eliminar");
            System.out.println("4. Recorrer rango");
            System.out.println("5. Imprimir");
            System.out.println("0. Salir");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Llave: ");
                    int llave = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Dato: ");
                    String dato = sc.nextLine();
                    arbol.insertar(llave, dato);
                    break;

                case 2:
                    System.out.print("Llave: ");
                    System.out.println(arbol.buscar(sc.nextInt()));
                    break;

                case 3:
                    System.out.print("Llave: ");
                    arbol.eliminar(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Inicio: ");
                    int inicio = sc.nextInt();
                    System.out.print("Cantidad: ");
                    int n = sc.nextInt();
                    arbol.recorrerRango(inicio, n);
                    break;

                case 5:
                    arbol.imprimirArbol();
                    break;
            }

        } while (opcion != 0);
    }
}