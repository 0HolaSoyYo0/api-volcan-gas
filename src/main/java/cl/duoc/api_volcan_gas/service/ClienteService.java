package cl.duoc.api_volcan_gas.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import cl.duoc.api_volcan_gas.dto.request.ClienteRequest;
import cl.duoc.api_volcan_gas.dto.response.ClienteResponse;
import cl.duoc.api_volcan_gas.entity.Cliente;
import cl.duoc.api_volcan_gas.exception.ClienteNoEncontradoException;
import cl.duoc.api_volcan_gas.mapper.MapperCliente;
import cl.duoc.api_volcan_gas.repository.ClienteRepository;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final MapperCliente mapperCliente;
    private final PasswordEncoder passwordEncoder;

    public ClienteService(
            ClienteRepository clienteRepository,
            MapperCliente mapperCliente,
            PasswordEncoder passwordEncoder
    ) {
        this.clienteRepository = clienteRepository;
        this.mapperCliente = mapperCliente;
        this.passwordEncoder = passwordEncoder;
    }

    public List<ClienteResponse> obtenerTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(mapperCliente::toResponse)
                .toList();
    }

    public ClienteResponse obtenerPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));
        return mapperCliente.toResponse(cliente);
    }

    public ClienteResponse crearCliente(ClienteRequest request) {
        Cliente cliente = mapperCliente.toEntity(request);
        cliente.setCreadoEn(LocalDateTime.now());
        Cliente guardado = clienteRepository.save(cliente);
        return mapperCliente.toResponse(guardado);
    }

    public ClienteResponse actualizarCliente(Long id, ClienteRequest request) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));

        cliente.setRut(request.getRut());
        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setEmail(request.getEmail());
        cliente.setTelefono(request.getTelefono());
        cliente.setDireccion(request.getDireccion());
        cliente.setComunaId(request.getComunaId());
        cliente.setRolId(request.getRolId());

        if (request.getRol() != null && !request.getRol().isBlank()) {
            cliente.setRol(mapperCliente.normalizarRol(request.getRol()));
        }

        if (request.getContrasena() != null && !request.getContrasena().isBlank()) {
            cliente.setContrasena(passwordEncoder.encode(request.getContrasena()));
        }

        return mapperCliente.toResponse(clienteRepository.save(cliente));
    }

    public void eliminarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new ClienteNoEncontradoException(id);
        }
        clienteRepository.deleteById(id);
    }
}
