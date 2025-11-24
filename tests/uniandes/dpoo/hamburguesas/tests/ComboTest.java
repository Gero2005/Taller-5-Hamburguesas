package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.*;
import java.util.ArrayList;

class ComboTest {
    private Combo combo;
    private ArrayList<ProductoMenu> items;
    
    @BeforeEach
    void setUp() {
        items = new ArrayList<>();
        items.add(new ProductoMenu("Papas", 5000));
        items.add(new ProductoMenu("Gaseosa", 3000));
        items.add(new ProductoMenu("Hamburguesa", 12000));
        combo = new Combo("Combo Familiar", 0.15, items); // 15% de descuento
    }
    
    @Test
    void getNombreTest() {
        assertEquals("Combo Familiar", combo.getNombre());
    }
    
    @Test
    void getPrecioTest() {
        // Precio sin descuento: 5000 + 3000 + 12000 = 20000
        // Con 15% de descuento: 20000 * 0.85 = 17000
        assertEquals(17000, combo.getPrecio());
    }
    
    @Test
    void generarTextoFacturaTest() {
        String factura = combo.generarTextoFactura();
        assertTrue(factura.contains("Combo Familiar"));
        assertTrue(factura.contains("17000"));
    }
}