package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.*;
import java.util.ArrayList;

class ComboTest {
	private Combo combo;
	private ArrayList<ProductoMenu> items ;
	@BeforeEach
	void setUp() {
		items = new ArrayList<>();
		items.add(new ProductoMenu("papas", 10));
	    items.add(new ProductoMenu("gaseosa", 10));
	    items.add(new ProductoMenu("hamburguesa", 40));
		combo = new Combo("nombre",0.4,items);
		
	}

	@Test
	void getnombre() {
		assertEquals(combo.getNombre(),"nombre");
	}
	@Test
	void getprecio() {
		assertEquals(combo.getPrecio(),36);
		
	}
	@Test
	void getgenerartxt() {
		String txt = "Combo " + 
				"nombre" + "\n" +
				" Descuento: " + "0.4"+ "\n" +
				"            " + "36" + "\n";
		assertEquals(txt,combo.generarTextoFactura());
	}

	

}
