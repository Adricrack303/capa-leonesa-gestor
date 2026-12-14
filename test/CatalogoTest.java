import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class CatalogoTest {
    
    private Catalogo miCatalogo;
    private Producto sven;

    @Before

    public void preparar(){
        miCatalogo = new Catalogo(20);
        sven = new Producto("FIG-01", "Sven", Categoria.FIGURA, 12);

    }

    
}
