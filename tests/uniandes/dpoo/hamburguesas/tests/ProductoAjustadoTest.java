package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.*;

class ProductoAjustadoTest {
	private ProductoMenu pmenu;
	private ProductoAjustado pajustado;
	
	@BeforeEach
	void setUp() {
		pmenu = new ProductoMenu("nombre",10);
		pajustado= new ProductoAjustado (pmenu)  ;	
	}
	
	@Test
	void getNombretest() {
		assertEquals(pajustado.getNombre(),"nombre");
	}
	@Test
	void getPreciosiningredientesmodificados() {
		assertEquals(pajustado.getPrecio(),10);
		
	}
	@Test
	void generarTextoFactura( ) {
		String esperado = 
	            "nombre\n" +
	            "            10\n";
		assertEquals(esperado, pajustado.generarTextoFactura());
	
		
	}

}
