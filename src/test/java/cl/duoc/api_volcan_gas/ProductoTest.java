package cl.duoc.api_volcan_gas;

import cl.duoc.api_volcan_gas.entity.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitarios para la entidad Producto")
class ProductoTest {

    private Producto producto;

    @BeforeEach
    void setUp() {
        producto = new Producto();
    }

    @Test
    @DisplayName("Debe instanciar un producto vacio correctamente")
    void testCrearProductoInstanciaVacia() {
        assertNotNull(producto);
        assertNull(producto.getId());
        assertNull(producto.getNombre());
        assertNull(producto.getPrecioRecarga());
        assertNull(producto.getPrecioNuevo());
        assertNull(producto.getCapacidad());
        assertNull(producto.getDescripcion());
        assertNull(producto.getImagen());
    }

    @Test
    @DisplayName("Debe permitir actualizar los precios de recarga y nuevo del producto")
    void testActualizarAtributos() {
        producto.setPrecioRecarga(new BigDecimal("20000"));
        producto.setPrecioNuevo(new BigDecimal("45000"));
        assertEquals(new BigDecimal("20000"), producto.getPrecioRecarga());
        assertEquals(new BigDecimal("45000"), producto.getPrecioNuevo());

        producto.setPrecioRecarga(new BigDecimal("22500"));
        producto.setPrecioNuevo(new BigDecimal("48000"));
        assertEquals(new BigDecimal("22500"), producto.getPrecioRecarga());
        assertEquals(new BigDecimal("48000"), producto.getPrecioNuevo());
    }
}
