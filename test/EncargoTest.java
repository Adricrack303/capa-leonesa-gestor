import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class EncargoTest {

    private Producto sven;
    private Encargo svenEncargo;

    @Before

    public void preparar(){
        sven = new Producto("FIG-01", "Sven", Categoria.FIGURA, 14);
        svenEncargo = new Encargo("Jacobo", sven, 2);
    }

    @Test

    public void constructoorEstadoPendiente(){
        assertEquals(EstadoEncargo.PENDIENTE, svenEncargo.getEstado());
    }

    @Test

    public void setEstadoCambia(){
        assertEquals(EstadoEncargo.PENDIENTE, svenEncargo.getEstado());
        svenEncargo.setEstado(EstadoEncargo.ENTREGADO);
        assertEquals(EstadoEncargo.ENTREGADO, svenEncargo.getEstado());
    }

    @Test

    public void totalSinDescuento(){
        assertEquals(28.0, svenEncargo.total(), 0.01);
    }

    @Test

    public void totalConDescuento(){
        Encargo nuevoEncargo = new Encargo("Jackson", sven, 5);
        assertEquals(63.0, nuevoEncargo.total(), 0.01);
    }

    @Test

    public void totalJusto50(){
        Producto belen = new Producto("FIG-02", "Belen", Categoria.NAVIDAD, 10);
        Encargo belenes = new Encargo("Champi", belen, 5);
        assertEquals(50.0, belenes.total(), 0.01);
    }

    @Test

    public void toStringCorrecto(){
        assertEquals("Jacobo;Sven;FIG-01;FIGURA;14.0;2;PENDIENTE;28.0", svenEncargo.toString());
    }




    









    
}
