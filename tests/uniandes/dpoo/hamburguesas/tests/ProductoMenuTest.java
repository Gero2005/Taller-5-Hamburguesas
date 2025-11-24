package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.*;

class ProductoMenuTest {
	private ProductoMenu productoMenu;
	
	@BeforeEach
    void setUp() {
        productoMenu = new ProductoMenu("Hamburguesa Clásica", 12000);
    }
    
    @Test
    void getNombretest() {
        assertEquals("Hamburguesa Clásica", productoMenu.getNombre());
    }
    
    @Test
    void getPreciotest() {
        assertEquals(12000, productoMenu.getPrecio());
    }
    
    @Test
    void generarTextoFacturaTest() {
        String resultado = productoMenu.generarTextoFactura();
        assertTrue(resultado.contains("Hamburguesa Clásica"));
        assertTrue(resultado.contains("12000"));
    }
}