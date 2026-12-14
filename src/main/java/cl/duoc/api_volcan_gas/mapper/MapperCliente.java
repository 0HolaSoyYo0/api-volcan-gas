package cl.duoc.api_volcan_gas.mapper;

import cl.duoc.api_volcan_gas.dto.request.ClienteRequest;
import cl.duoc.api_volcan_gas.dto.response.ClienteResponse;
import cl.duoc.api_volcan_gas.entity.Cliente;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MapperCliente {

    private final PasswordEncoder passwordEncoder;

    public MapperCliente(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public Cliente toEntity(ClienteRequest request) {
        Cliente cliente = new Cliente();

        cliente.setRut(request.getRut());
        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setEmail(request.getEmail());
        cliente.setTelefono(request.getTelefono());
        cliente.setContrasena(passwordEncoder.encode(request.getContrasena()));
        cliente.setDireccion(request.getDireccion());
        cliente.setCreadoEn(LocalDateTime.now());
        cliente.setComunaId(request.getComunaId());
        cliente.setRolId(request.getRolId());
        cliente.setRol(normalizarRol(request.getRol()));

        return cliente;
    }

    public ClienteResponse toResponse(Cliente cliente) {
        ClienteResponse response = new ClienteResponse();

        response.setId(cliente.getId());
        response.setRut(cliente.getRut());
        response.setNombre(cliente.getNombre());
        response.setApellido(cliente.getApellido());
        response.setEmail(cliente.getEmail());
        response.setTelefono(cliente.getTelefono());
        response.setDireccion(cliente.getDireccion());
        response.setRol(normalizarRol(cliente.getRol()));
        response.setCreadoEn(cliente.getCreadoEn());

        return response;
    }

    public String normalizarRol(String rol) {
        if (rol == null || rol.isBlank()) {
            return "USER";
        }
        String limpio = rol.trim().toUpperCase();
        if (limpio.startsWith("ROLE_")) {
            limpio = limpio.substring(5);
        }
        return "ADMIN".equals(limpio) ? "ADMIN" : "USER";
    }
}
