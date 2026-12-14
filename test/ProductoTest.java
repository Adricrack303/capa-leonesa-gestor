import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class ProductoTest {
 
    private Producto sven;

    @Before

    public void preparar () {
        sven = new Producto("FIG-01", "Sven", Categoria.FIGURA, 12);
    }

    @Test

    public void TestgetCodigo(){
        assertEquals("FIG-01", sven.getCodigo());
    }

    @Test

    public void TestgetName(){
        assertEquals("Sven", sven.getNombre());
    }

    @Test

    public void TestgetCategoria(){
        assertEquals(Categoria.FIGURA, sven.getCategoria());
    }

    @Test

    public void TestgetPrecio(){
        assertEquals(12, sven.getPrecio(), 0.01);
    }

    @Test

    public void TestToString(){
        assertEquals("Sven;FIG-01;FIGURA;12.0", sven.toString());
    }


    

  
















}
