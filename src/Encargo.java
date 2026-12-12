public class Encargo {
    private String cliente;

    private Producto producto;

    private int cantidad;

    private EstadoEncargo estado;

    public Encargo(String cliente, Producto producto, int cantidad) {
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.estado = EstadoEncargo.PENDIENTE;
    }

    public EstadoEncargo getEstado() {
        return estado;
    }

    public void setEstado(EstadoEncargo estado) {
        this.estado = estado;
    }

    public double total() {
        double valor = producto.getPrecio() * cantidad;
        if (valor > 50) {
            valor = valor * 0.9;

        }
        return valor;

    }
    public String toString(){
        return this.cliente + ";" + this.producto + ";" + this.cantidad + ";" + this.estado + ";" + this.total();
    }

}
