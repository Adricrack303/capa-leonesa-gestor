public class Catalogo {
    private Producto[] productos;

    private int numProductos; // Funciona como el next de toda la vida

    public Catalogo(int capacidad) {
        productos = new Producto[capacidad];
        this.numProductos = 0;
    }

    public Producto buscar(String codigo) {
        Producto encontrado = null;
        int i = 0;
        while (encontrado == null && i < numProductos) {
            if (productos[i].getCodigo().equals(codigo)) {
                encontrado = productos[i];
            } else {
                i++;
            }
        }
        return encontrado;
    }

    public boolean anadir(Producto p) {
        boolean anadido = true;
        if (buscar(p.getCodigo()) != null) {
            anadido = false;
        } else if (numProductos == productos.length) {
            anadido = false;
        } else {
            productos[numProductos] = p;
            numProductos++;
        }

        return anadido;

    }

    public void mostrar (){
        for (int i = 0; i < numProductos; i++){
        System.out.println(productos[i].toString());
    }

}







}
