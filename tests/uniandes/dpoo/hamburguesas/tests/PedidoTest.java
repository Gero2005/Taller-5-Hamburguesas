package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import uniandes.dpoo.hamburguesas.mundo.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.util.ArrayList;

class PedidoTest {
    private Pedido pedido;
    private ProductoMenu producto1;
    private ProductoMenu producto2;
    
    @BeforeEach
    void setUp() {
    	Pedido.reiniciarContador();
        pedido = new Pedido("Juan Pérez", "Calle 123");
        producto1 = new ProductoMenu("Hamburguesa", 15000);
        producto2 = new ProductoMenu("Papas Fritas", 5000);
    }
    
    @Test
    void testGetIdPedido() {
        assertEquals(0, pedido.getIdPedido());
    }
    
    @Test
    void testGetNombreCliente() {
        assertEquals("Juan Pérez", pedido.getNombreCliente());
    }
    
    @Test
    void testAgregarProducto() {
        pedido.agregarProducto(producto1);
        assertEquals(1, pedido.getProductos().size());
    }
    
    @Test
    void testGetPrecioTotalPedidoConUnProducto() {
        pedido.agregarProducto(producto1);
        int precioEsperado = 15000 + (int)(15000 * 0.19);
        assertEquals(precioEsperado, pedido.getPrecioTotalPedido());
    }
    
    @Test
    void testGetPrecioTotalPedidoConMultiplesProductos() {
        pedido.agregarProducto(producto1);
        pedido.agregarProducto(producto2);
        int neto = 15000 + 5000; // 20000
        int iva = (int)(neto * 0.19); // 3800
        int totalEsperado = neto + iva; // 23800
        assertEquals(totalEsperado, pedido.getPrecioTotalPedido());
    }
    
    @Test
    void testGenerarTextoFactura() {
        pedido.agregarProducto(producto1);
        String factura = pedido.generarTextoFactura();
        
        
        assertTrue(factura.contains("Juan Pérez"));
        assertTrue(factura.contains("Calle 123"));
        assertTrue(factura.contains("Hamburguesa"));
        assertTrue(factura.contains("15000"));
    }
    
    @Test
    void testGenerarTextoFacturaConDetallesCompletos() {
        pedido.agregarProducto(producto1);
        pedido.agregarProducto(producto2);
        String factura = pedido.generarTextoFactura();
        
        
        assertTrue(factura.contains("Cliente: Juan Pérez"));
        assertTrue(factura.contains("Dirección: Calle 123"));
        assertTrue(factura.contains("Hamburguesa"));
        assertTrue(factura.contains("Papas Fritas"));
        assertTrue(factura.contains("Precio Neto:"));
        assertTrue(factura.contains("IVA:"));
        assertTrue(factura.contains("Precio Total:"));
    }
    
    @Test
    void testGuardarFactura(@TempDir Path tempDir) throws FileNotFoundException {
        pedido.agregarProducto(producto1);
        File archivo = new File(tempDir.toFile(), "factura_test.txt");
        
        pedido.guardarFactura(archivo);
        assertTrue(archivo.exists());
        assertTrue(archivo.length() > 0);
    }
    
    @Test
    void testPedidoConCombo() {
        
        ArrayList<ProductoMenu> itemsCombo = new ArrayList<>();
        itemsCombo.add(new ProductoMenu("Hamburguesa", 15000));
        itemsCombo.add(new ProductoMenu("Gaseosa", 3000));
        Combo combo = new Combo("Combo Especial", 0.1, itemsCombo);
        
        pedido.agregarProducto(combo);
        
        
        int precioCombo = 16200;
        int ivaCombo = (int)(precioCombo * 0.19);
        int totalEsperado = precioCombo + ivaCombo;
        
        assertEquals(totalEsperado, pedido.getPrecioTotalPedido());
    }
}