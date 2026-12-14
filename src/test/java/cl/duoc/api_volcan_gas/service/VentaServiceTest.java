package cl.duoc.api_volcan_gas.service;

import cl.duoc.api_volcan_gas.dto.request.VentaRequest;
import cl.duoc.api_volcan_gas.dto.response.VentaResponse;
import cl.duoc.api_volcan_gas.entity.Venta;
import cl.duoc.api_volcan_gas.exception.VentaNoEncontradaException;
import cl.duoc.api_volcan_gas.mapper.MapperVenta;
import cl.duoc.api_volcan_gas.repository.VentaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VentaServiceTest {

    @Mock
    private VentaRepository ventaRepository;

    @Mock
    private MapperVenta mapperVenta;

    @InjectMocks
    private VentaService ventaService;

    @Test
    @DisplayName("Crea una venta asignando fecha automática si viene nula")
    void crearVentaAsignaFecha() {
        VentaRequest request = new VentaRequest(
                2, new BigDecimal("21500"), new BigDecimal("43000"),
                new BigDecimal("43000"), null, "EFECTIVO", null
        );
        Venta ventaEntity = new Venta();
        VentaResponse response = new VentaResponse();

        when(mapperVenta.toEntity(request)).thenReturn(ventaEntity);
        when(ventaRepository.save(ventaEntity)).thenReturn(ventaEntity);
        when(mapperVenta.toResponse(ventaEntity)).thenReturn(response);

        VentaResponse resultado = ventaService.crearVenta(request);

        assertSame(response, resultado);
        assertNotNull(ventaEntity.getFecha());
        verify(ventaRepository).save(ventaEntity);
    }

    @Test
    @DisplayName("Lanza excepción al eliminar una venta inexistente")
    void eliminarVentaNoExiste() {
        when(ventaRepository.existsById(999L)).thenReturn(false);
        assertThrows(VentaNoEncontradaException.class, () -> ventaService.eliminarVenta(999L));
        verify(ventaRepository, never()).deleteById(anyLong());
    }
}
