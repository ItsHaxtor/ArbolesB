package arbolesBCodigo;
import java.util.ArrayList;
public class ArbolB {
    static final int M = 5, MIN = 2;
    Nodo raiz = new Nodo();
    Nodo buscar(Nodo n, int c) {
        if (n == null) return null;
        int i = 0;
        while (i < n.claves.size() && c > n.claves.get(i)) i++;
        if (i < n.claves.size() && c == n.claves.get(i)) return n;
        return n.esHoja() ? null : buscar(n.hijos.get(i), c);
    }
    void insertarEnArbol(int c) {
        if (buscar(raiz, c) != null) { System.out.println("Clave repetida: " + c); return; }
        insertar(raiz, c);
        if (raiz.claves.size() >= M) {
            Nodo nueva = new Nodo();
            nueva.hijos.add(raiz);
            dividirHijo(nueva, 0, M / 2);
            raiz = nueva;
        }
    }
    void insertar(Nodo n, int c) {
        int i = 0;
        while (i < n.claves.size() && c > n.claves.get(i)) i++;
        if (n.esHoja()) { n.claves.add(i, c); return; }
        insertar(n.hijos.get(i), c);
        if (n.hijos.get(i).claves.size() >= M) dividirHijo(n, i, M / 2);
    }
    void dividirHijo(Nodo p, int i, int m) {
        Nodo original = p.hijos.get(i);
        ArrayList<Integer> antes = new ArrayList<>(original.claves);
        int mediana = original.claves.get(m);
        Nodo derecho = new Nodo();
        derecho.claves.addAll(original.claves.subList(m + 1, original.claves.size()));
        original.claves.subList(m, original.claves.size()).clear();
        if (!original.esHoja()) {
            derecho.hijos.addAll(original.hijos.subList(m + 1, original.hijos.size()));
            original.hijos.subList(m + 1, original.hijos.size()).clear();
        }
        p.claves.add(i, mediana);
        p.hijos.add(i + 1, derecho);
        System.out.println("División de " + antes + ": sube " + mediana);
    }
    void eliminarDelArbol(int c) {
        if (buscar(raiz, c) == null) { System.out.println("Clave inexistente: " + c); return; }
        eliminar(raiz, c);
        if (raiz.claves.isEmpty() && !raiz.esHoja()) {
            raiz = raiz.hijos.get(0);
            System.out.println("La raíz queda sin claves: el árbol baja un nivel");
        }
    }
    void eliminar(Nodo n, int c) {
        int i = 0;
        while (i < n.claves.size() && c > n.claves.get(i)) i++;
        if (i < n.claves.size() && n.claves.get(i) == c) {
            if (n.esHoja()) { n.claves.remove(i); return; }
            Nodo sucesor = n.hijos.get(i + 1);
            while (!sucesor.esHoja()) sucesor = sucesor.hijos.get(0);
            int reemplazo = sucesor.claves.get(0);
            System.out.println("Sucesor de " + c + ": " + reemplazo);
            n.claves.set(i, reemplazo);
            eliminar(n.hijos.get(i + 1), reemplazo);
            if (n.hijos.get(i + 1).claves.size() < MIN) arreglar(n, i + 1);
        } else if (!n.esHoja()) {
            eliminar(n.hijos.get(i), c);
            if (n.hijos.get(i).claves.size() < MIN) arreglar(n, i);
        }
    }
    void arreglar(Nodo p, int i) {
        Nodo h = p.hijos.get(i);
        if (h.claves.size() >= MIN) return;
        System.out.println("Subdesbordamiento en " + h.claves);
        int vecino = i > 0 ? i - 1 : i + 1;
        // Se prefiere el hermano izquierdo, incluso si el derecho tiene más claves.
        int izquierda = Math.min(i, vecino);
        Nodo a = p.hijos.get(izquierda), b = p.hijos.get(izquierda + 1);
        int separador = p.claves.get(izquierda);
        System.out.println("Fusión de " + a.claves + ", " + separador + " y " + b.claves);
        int tamIzquierdo = a.claves.size();
        int tamDerecho = b.claves.size();
        fusionar(p, izquierda);
        Nodo unido = p.hijos.get(izquierda);
        if (unido.claves.size() >= M) {
            // Si prestó el izquierdo, asciende su última clave; si el derecho, su primera.
            int m = (i == izquierda) ? MIN : unido.claves.size() - MIN - 1;
            dividirHijo(p, izquierda, m);
        }
    }
    void fusionar(Nodo p, int i) {
        Nodo a = p.hijos.get(i), b = p.hijos.get(i + 1);
        a.claves.add(p.claves.remove(i));
        a.claves.addAll(b.claves);
        a.hijos.addAll(b.hijos);
        p.hijos.remove(i + 1);
    }
    void mostrar() {
        mostrar(raiz, "", "");
        System.out.println("¿Es árbol B?: " + (nivel(raiz, true, null, null) > 0 ? "sí" : "NO"));
    }
    private void mostrar(Nodo n, String sangria, String indice) {
        System.out.println(sangria + indice + n.claves);
        for (int i = 0; i < n.hijos.size(); i++) mostrar(n.hijos.get(i), sangria + "    ", i + ": ");
    }
    private int nivel(Nodo n, boolean esRaiz, Integer menor, Integer mayor) {
        int k = n.claves.size();
        if (k > M - 1 || (!esRaiz && k < MIN)) return -1;
        if (esRaiz && k == 0 && !n.esHoja()) return -1;
        Integer previa = menor;
        for (int c : n.claves) {
            if ((previa != null && c <= previa) || (mayor != null && c >= mayor)) return -1;
            previa = c;
        }
        if (n.esHoja()) return 1;
        if (n.hijos.size() != k + 1) return -1;
        int alto = 0;
        for (int i = 0; i <= k; i++) {
            Integer desde = i == 0 ? menor : n.claves.get(i - 1);
            Integer hasta = i == k ? mayor : n.claves.get(i);
            int a = nivel(n.hijos.get(i), false, desde, hasta);
            if (a < 0 || (alto != 0 && a != alto)) return -1;
            alto = a;
        }
        return alto + 1;
    }
}
