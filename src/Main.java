public class Main {
    public static void main(String[] args) {
        Producto producto01 = new Producto("FIG-001","Sven", Categoria.FIGURA, 14);
        Producto producto02 = new Producto("FIG-002", "Belen", Categoria.FIGURA, 10);
        Producto producto03 = new Producto("FIG-003", "Llavero", Categoria.PERSONALIZADO, 5);
        System.out.println("El producto es: " + producto01);
        System.out.println("El producto es: " + producto02);
        System.out.println("EL producto es: " + producto03);
    }
}
