import java.util.List;
import java.util.ArrayList;
public class Main {
    static void main(String[] args) {
        List<Impresora> imp = new ArrayList<>();
        imp.add(new ImpresoraLaser("El cuento de caperucita roja...."));
        imp.add(new ImpresoraMatricial(" Hubo una vez un reyna que vivia..."));
        imp.add(new ImpresoraTinta("Desde muy lejos, muy muy lejos..."));

        Servidor s = new Servidor();
        s.mandarContenido(imp);



    }
}
