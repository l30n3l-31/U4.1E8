public class ImpresoraMatricial extends Impresora {
    public  ImpresoraMatricial(String contenido) {
        super(contenido);
    };
    @Override
    public void imprimir() {
        System.out.println("==================================================");
        System.out.println("Impresora Matricial ");
        System.out.println(getContenido());
    };
}
