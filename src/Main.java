import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Producto producto01 = new Producto("FIG-01", "Sven", Categoria.FIGURA, 12);
        Producto producto02 = new Producto("FIG-02", "Belen", Categoria.NAVIDAD, 14);
        Producto producto03 = new Producto("FIG-03", "Llavero", Categoria.PERSONALIZADO, 5);
        Catalogo capaLogo = new Catalogo(5);
        capaLogo.anadir(producto01);
        capaLogo.anadir(producto02);
        capaLogo.anadir(producto03);
        GestorEncargos gestor = new GestorEncargos(20);
        Scanner teclado = new Scanner(System.in);
        int option;
        do {
            System.out.println("Escoja una de las opciones: ");
            System.out.println("1. Mostrar catalogo");
            System.out.println("2. Buscar producto por código");
            System.out.println("3. Registrar encargos");
            System.out.println("4. Mostrar encargos");
            System.out.println("5. Total general");
            System.out.println("6. Salir");
            option = teclado.nextInt();
            
            switch (option) {
                case 1:
                    capaLogo.mostrar();

                    break;
                case 2:
                    teclado.nextLine();
                    System.out.println("Coloque el codigo del producto:");
                    String codigo = teclado.nextLine();
                    Producto enconProducto = capaLogo.buscar(codigo);
                    if (enconProducto == null){
                        System.err.println("No existe");
                    }else{
                        System.out.println(enconProducto);
                    }

                    break;
                    
                    case 3:
                        teclado.nextLine();
                        System.out.println("Digame su nombre porfavor: ");
                        String nombre = teclado.nextLine();
                        System.out.println("Vale Sr/Sra "+ nombre + ", digame el codigo del producto que desea");
                        String codigo1 = teclado.nextLine();
                        Producto enProducto = capaLogo.buscar(codigo1);
                        if (enProducto == null){
                            System.err.println("No exite el producto que busca Sr/Sra " + nombre);
                        }else{
                            System.out.println("¿Cuantos va a desear?");
                            int cantidad = teclado.nextInt();
                            Encargo encargo = new Encargo(nombre, enProducto, cantidad);
                            gestor.registrar(encargo);
                            System.out.println("Perfecto sr/sra " +nombre+ ", su pedido ha sido registrado con exito");
                        }

                    break;

                case 4:
                     gestor.mostrar();

                    break;

                case 5:
                    System.out.println(gestor.totalGeneral());

                    break;

                case 6:
                    System.out.println("Gracias por su visita, le deseamos un buen dia 'w'");

                    break;

                default:
                    System.err.println("Debe escojer una de las opciones disponibles");
                    break;
            }

        } while (option != 6);

    }
}
