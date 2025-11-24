package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.*;

class ProductoMenuTest {
	private ProductoMenu productoMenu;
	
	@BeforeEach
	void setUp() {
	productoMenu = new ProductoMenu("nombre",10);
	}
	
	

	@Test
	void getNombretest() {
		assertEquals(productoMenu.getNombre(),"nombre");
	}
	@Test
	void getPrecio() {
		assertEquals(productoMenu.getPrecio(),10);
	}
	
	@Test
	void generarTextoFacturatest() {
		String esperado =
                "Manzana\n" +
                "            1500.0\n";
		assertEquals(esperado,productoMenu.generarTextoFactura());
		
	}

}
