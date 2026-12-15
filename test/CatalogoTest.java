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

    @Test 

    public void noEncontrar(){
        assertNull(miCatalogo.buscar("FIG-01"));
    }

    @Test

    public void encontrado(){
        miCatalogo.anadir(sven);
        assertEquals(sven, miCatalogo.buscar("FIG-01"));
        
    }

    @Test

    public void siguienteEncontrado(){
        //TODO 

    }

    @Test

    public void anadirOK(){
        assertTrue(miCatalogo.anadir(sven));
        assertFalse(miCatalogo.anadir(sven));
    }

    @Test

    public void lleno(){
        Catalogo lleno = new Catalogo(1);
        lleno.anadir(sven);
        assertFalse(lleno.anadir(new Producto("FIG-02", "Belen", Categoria.NAVIDAD, 12.0)));
    }
}
