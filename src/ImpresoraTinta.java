public class ImpresoraTinta extends Impresora{
    public  ImpresoraTinta(String contenido) {
        super(contenido);
    };
    @Override
    public void imprimir() {
        System.out.println("==================================================");
        System.out.println("Impresora Tinta ");
        System.out.println(getContenido());
    };
}
