public abstract class Impresora {
    private  String contenido;
    public Impresora(String contenido) {
        this.contenido = contenido;
    };
    public abstract void imprimir();
    public String getContenido() {
        return contenido;
    };
}
