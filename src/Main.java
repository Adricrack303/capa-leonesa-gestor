public class Main {
    public static void main(String[] args) {
        Producto producto01 = new Producto("FIG-001","Sven", Categoria.FIGURA, 14);
        Producto producto02 = new Producto("FIG-002", "Belen", Categoria.FIGURA, 10);
        Producto producto03 = new Producto("FIG-003", "Llavero", Categoria.PERSONALIZADO, 5);
        Catalogo miCatalogo = new Catalogo(5);
        miCatalogo.anadir(producto01);
        miCatalogo.anadir(producto02);
        miCatalogo.anadir(producto03);
        miCatalogo.mostrar();
        System.out.println(miCatalogo.buscar("FIG-002"));
        System.out.println(miCatalogo.buscar("manolo"));
        System.out.println(miCatalogo.anadir(producto01));
    }
}
