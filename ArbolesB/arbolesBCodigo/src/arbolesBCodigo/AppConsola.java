package arbolesBCodigo;
import java.util.Scanner;
public class AppConsola {
    static final String[] OPERACION = {"I", "I", "I", "I", "E", "E", "E", "E", "E", "E"};
    static final int[] CLAVE = {58, 47, 33, 57, 63, 58, 18, 79, 45, 28};
    static Nodo inicial(int ejercicio) {
        switch (ejercicio) {
            case 1: return nodo(new int[]{34, 71}, hoja(12, 19, 27), hoja(41, 53), hoja(76, 88, 93));
            case 2: return nodo(new int[]{36, 72}, hoja(11, 23), hoja(39, 44, 52, 65), hoja(78, 84, 97));
            case 3: return hoja(14, 27, 45, 62);
            case 4: return nodo(new int[]{48}, nodo(new int[]{13, 24, 36}, hoja(5, 9), hoja(16, 21), hoja(28, 31), hoja(39, 43)), nodo(new int[]{61, 70, 82, 91}, hoja(50, 53, 55, 59), hoja(64, 67), hoja(73, 79), hoja(85, 88), hoja(94, 98)));
            case 5: return nodo(new int[]{29, 54}, hoja(8, 17), hoja(35, 42), hoja(57, 63, 68, 86));
            case 6: return nodo(new int[]{40, 67}, hoja(3, 14, 19, 31), hoja(49, 58), hoja(72, 81));
            case 7: return nodo(new int[]{31, 62}, hoja(18, 25), hoja(37, 46, 55), hoja(69, 80));
            case 8: return nodo(new int[]{44, 70}, hoja(6, 15, 22, 38), hoja(51, 66), hoja(73, 79));
            case 9: return nodo(new int[]{45, 73}, hoja(10, 21), hoja(52, 56, 64), hoja(77, 90));
            case 10: return nodo(new int[]{50}, nodo(new int[]{20, 35}, hoja(7, 12), hoja(28, 32), hoja(41, 47)), nodo(new int[]{68, 83}, hoja(55, 60), hoja(71, 75), hoja(89, 96)));
            default: return new Nodo();
        }
    }
    static Nodo hoja(int... claves) {
        Nodo n = new Nodo();
        for (int c : claves) n.claves.add(c);
        return n;
    }
    static Nodo nodo(int[] claves, Nodo... hijos) {
        Nodo n = hoja(claves);
        for (Nodo h : hijos) n.hijos.add(h);
        return n;
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArbolB arbol = new ArbolB();
        int opcion = -1;
        do {
            System.out.println("\n1) Insertar  2) Eliminar  3) Buscar  4) Ejecutar ejercicio  5) Vaciar  0) Salir");
            System.out.print("Opción: ");
            if (!entrada.hasNextInt()) { System.out.println("Ingrese un número."); entrada.next(); continue; }
            opcion = entrada.nextInt();
            if (opcion >= 1 && opcion <= 3) {
                System.out.print("Clave: ");
                if (!entrada.hasNextInt()) { System.out.println("Clave inválida."); entrada.next(); continue; }
                int clave = entrada.nextInt();
                if (opcion == 3) {
                    Nodo n = arbol.buscar(arbol.raiz, clave);
                    System.out.println(n == null ? "No está" : "Encontrada en el nodo " + n.claves);
                } else {
                    if (opcion == 1) arbol.insertarEnArbol(clave);
                    else arbol.eliminarDelArbol(clave);
                    arbol.mostrar();
                }
            } else if (opcion == 4) {
                System.out.print("Número de ejercicio (1 a 10): ");
                if (!entrada.hasNextInt()) { entrada.next(); continue; }
                int e = entrada.nextInt();
                if (e >= 1 && e <= 10) ejecutar(arbol, e);
            } else if (opcion == 5) {
                arbol.raiz = new Nodo();
                arbol.mostrar();
            }
        } while (opcion != 0);
        entrada.close();
    }
    static void ejecutar(ArbolB arbol, int e) {
        arbol.raiz = inicial(e);
        System.out.println("--- Árbol inicial ---");
        arbol.mostrar();
        boolean inserta = OPERACION[e - 1].equals("I");
        System.out.println("--- " + (inserta ? "Insertar " : "Eliminar ") + CLAVE[e - 1] + " ---");
        if (inserta) arbol.insertarEnArbol(CLAVE[e - 1]);
        else arbol.eliminarDelArbol(CLAVE[e - 1]);
        arbol.mostrar();
    }
}
