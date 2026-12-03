import java.util.List;
public class Servidor {
    public Servidor() {};
    public void mandarContenido(List<Impresora> impresoras){
        for (Impresora i : impresoras) {
            i.imprimir();
        }
    };
}
