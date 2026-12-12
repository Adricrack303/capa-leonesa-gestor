public class Main {
    public static void main(String[] args) {
        Producto producto01 = new Producto("FIG-001","Sven", Categoria.FIGURA, 14);
        Producto producto02 = new Producto("FIG-002", "Belen", Categoria.FIGURA, 10);
        Producto producto03 = new Producto("FIG-003", "Llavero", Categoria.PERSONALIZADO, 5);
        Catalogo miCatalogo = new Catalogo(5);
        Encargo encargo01 = new Encargo("Manolo", producto01, 2);
        Encargo encargo02 = new Encargo("Adri", producto01, 5);
        GestorEncargos gestor = new GestorEncargos(20);
        miCatalogo.anadir(producto01);
        miCatalogo.anadir(producto02);
        miCatalogo.anadir(producto03);
        miCatalogo.mostrar();
        System.out.println(encargo01);
        encargo01.setEstado(EstadoEncargo.LISTO);
        System.out.println(encargo01);
        System.out.println(encargo02);
        encargo02.setEstado(EstadoEncargo.LISTO);
        System.out.println(encargo02);
        gestor.registrar(encargo01);
        gestor.registrar(encargo02);
        gestor.mostrar();
        System.out.println(gestor.totalGeneral());

        
    }
}
