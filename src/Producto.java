public class Producto {

    private String codigo;
    
    private String nombre;

    private Categoria categoria;

    private double precio;

    public Producto(String codigo, String nombre, Categoria categoria, double precio){
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    public String getCodigo(){
        return this.codigo;
    }

    public String getNombre(){
        return this.nombre;
    }

    public Categoria getCategoria(){
        return this.categoria;
    }

    public double getPrecio(){
        return this.precio;
    }
    @Override
    public String toString(){
        return this.nombre + ";" + this.codigo + ";" + this.categoria + ";" + this.precio;
    }
    
}