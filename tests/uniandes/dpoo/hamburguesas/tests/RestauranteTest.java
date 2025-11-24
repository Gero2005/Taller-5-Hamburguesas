package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.excepciones.*;
import uniandes.dpoo.hamburguesas.mundo.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

class RestauranteTest {
    private Restaurante restaurante;
    
    @BeforeEach
    void setUp() throws HamburguesaException, NumberFormatException, IOException {
        restaurante = new Restaurante();
        File archivoIngredientes = new File("./data/ingredientes.txt");
        File archivoMenu = new File("./data/menu.txt");
        File archivoCombos = new File("./data/combos.txt");
        restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
    }
    
    @Test
    void testIniciarPedido() throws YaHayUnPedidoEnCursoException {
        restaurante.iniciarPedido("María García", "Av. Siempre Viva 742");
        assertNotNull(restaurante.getPedidoEnCurso());
        assertEquals("María García", restaurante.getPedidoEnCurso().getNombreCliente());
    }
    
    @Test
    void testIniciarPedidoConPedidoExistente() throws YaHayUnPedidoEnCursoException {
        restaurante.iniciarPedido("Cliente1", "Dirección1");
        assertThrows(YaHayUnPedidoEnCursoException.class, () -> {
            restaurante.iniciarPedido("Cliente2", "Dirección2");
        });
    }
    
    @Test
    void testCerrarPedidoSinPedidoEnCurso() {
        assertThrows(NoHayPedidoEnCursoException.class, () -> {
            restaurante.cerrarYGuardarPedido();
        });
    }
    
    @Test
    void testGetMenuBase() {
        ArrayList<ProductoMenu> menu = restaurante.getMenuBase();
        assertNotNull(menu);
        assertFalse(menu.isEmpty());
    }
    
    @Test
    void testGetMenuCombos() {
        ArrayList<Combo> combos = restaurante.getMenuCombos();
        assertNotNull(combos);
        assertFalse(combos.isEmpty());
    }
    
    @Test
    void testGetIngredientes() {
        ArrayList<Ingrediente> ingredientes = restaurante.getIngredientes();
        assertNotNull(ingredientes);
        assertFalse(ingredientes.isEmpty());
    }
    
    @Test
    void testAgregarProductoAPedido() throws YaHayUnPedidoEnCursoException {
        restaurante.iniciarPedido("Test", "Test");
        ArrayList<ProductoMenu> menu = restaurante.getMenuBase();
        if (!menu.isEmpty()) {
            restaurante.getPedidoEnCurso().agregarProducto(menu.get(0));
            assertEquals(1, restaurante.getPedidoEnCurso().getProductos().size());
        }
    }
}