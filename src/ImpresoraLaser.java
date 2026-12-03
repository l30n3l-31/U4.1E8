public class ImpresoraLaser extends Impresora {
    public  ImpresoraLaser(String contenido) {
        super(contenido);
    };
    @Override
    public void imprimir() {
        System.out.println("==================================================");
        System.out.println("Impresora Laser ");
        System.out.println(getContenido());
    };
}
