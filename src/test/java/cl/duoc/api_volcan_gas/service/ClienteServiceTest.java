package cl.duoc.api_volcan_gas.service;

import cl.duoc.api_volcan_gas.dto.request.ClienteRequest;
import cl.duoc.api_volcan_gas.dto.response.ClienteResponse;
import cl.duoc.api_volcan_gas.entity.Cliente;
import cl.duoc.api_volcan_gas.exception.ClienteNoEncontradoException;
import cl.duoc.api_volcan_gas.mapper.MapperCliente;
import cl.duoc.api_volcan_gas.repository.ClienteRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private MapperCliente mapperCliente;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    @DisplayName("Actualiza cliente encriptando la nueva contraseña")
    void actualizarClienteEncriptaContrasena() {
        Long id = 1L;
        Cliente existente = new Cliente();
        existente.setId(id);
        existente.setRol("USER");

        ClienteRequest request = new ClienteRequest(
                "12345678-9", "Juan", "Pérez", "juan@volcangas.cl",
                "+56912345678", "NuevaClave123!", "Calle 1", null, null, "ADMIN"
        );
        ClienteResponse response = new ClienteResponse();

        when(clienteRepository.findById(id)).thenReturn(Optional.of(existente));
        when(mapperCliente.normalizarRol("ADMIN")).thenReturn("ADMIN");
        when(passwordEncoder.encode("NuevaClave123!")).thenReturn("hashed_secret");
        when(clienteRepository.save(existente)).thenReturn(existente);
        when(mapperCliente.toResponse(existente)).thenReturn(response);

        ClienteResponse result = clienteService.actualizarCliente(id, request);

        assertSame(response, result);
        assertEquals("hashed_secret", existente.getContrasena());
        assertEquals("ADMIN", existente.getRol());
        verify(passwordEncoder).encode("NuevaClave123!");
    }

    @Test
    @DisplayName("Lanza excepción si el cliente no existe al buscar por ID")
    void obtenerPorIdNoExiste() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ClienteNoEncontradoException.class, () -> clienteService.obtenerPorId(99L));
    }
}
