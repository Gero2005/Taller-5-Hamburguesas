package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.*;

class ProductoAjustadoTest {
	private ProductoMenu pmenu;
	private ProductoAjustado pajustado;
	private Ingrediente queso;
    private Ingrediente tomate;
	
	@BeforeEach
	void setUp() {
		pmenu = new ProductoMenu("Hamburguesa Especial", 15000);
        pajustado = new ProductoAjustado(pmenu);
        queso = new Ingrediente("Queso", 2000);
        tomate = new Ingrediente("Tomate", 1000);  	
	}
	
	@Test
    void getNombretest() {
        assertEquals("Hamburguesa Especial", pajustado.getNombre());
    }
    
    @Test
    void getPrecioSinModificaciones() {
        assertEquals(15000, pajustado.getPrecio());
    }
    
    @Test
    void getPrecioConIngredientesAgregados() {
        pajustado.agregarIngrediente(queso);
        pajustado.agregarIngrediente(tomate);
        assertEquals(18000, pajustado.getPrecio());
    }
    
    @Test
    void generarTextoFacturaSinModificaciones() {
        String factura = pajustado.generarTextoFactura();
        assertTrue(factura.contains("Hamburguesa Especial"));
    }
    
    @Test
    void generarTextoFacturaConModificaciones() {
        pajustado.agregarIngrediente(queso);
        pajustado.eliminarIngrediente(tomate);
        
        String factura = pajustado.generarTextoFactura();
        assertTrue(factura.contains("Queso"));
        assertTrue(factura.contains("Tomate"));
    }
}
