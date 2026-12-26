package arbolesBCodigo;
import java.util.ArrayList;
public class Nodo {
    ArrayList<Integer> claves = new ArrayList<>();
    ArrayList<Nodo> hijos = new ArrayList<>();
    boolean esHoja() { return hijos.isEmpty(); }
}
