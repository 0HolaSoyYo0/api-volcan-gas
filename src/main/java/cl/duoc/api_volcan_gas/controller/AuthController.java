package cl.duoc.api_volcan_gas.controller;

import cl.duoc.api_volcan_gas.dto.request.LoginRequest;
import cl.duoc.api_volcan_gas.dto.request.RegisterRequest;
import cl.duoc.api_volcan_gas.dto.response.AuthResponse;
import cl.duoc.api_volcan_gas.entity.Cliente;
import cl.duoc.api_volcan_gas.repository.ClienteRepository;
import cl.duoc.api_volcan_gas.security.JwtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Tag(name = "Autenticación JWT", description = "Endpoints públicos para registro e inicio de sesión con tokens JWT")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    @Operation(summary = "Iniciar sesión y obtener token JWT")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        Cliente cliente = clienteRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Credenciales inválidas"));

        UserDetails userDetails = userDetailsService.loadUserByUsername(cliente.getEmail());
        String token = jwtService.generateToken(userDetails);

        String rol = (cliente.getRol() == null || cliente.getRol().isBlank()) ? "USER" : cliente.getRol();
        return ResponseEntity.ok(new AuthResponse(token, cliente.getEmail(), cliente.getNombre(), rol));
    }

    @Operation(summary = "Registrar un nuevo cliente con rol USER y obtener token JWT")
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        if (clienteRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Ya existe una cuenta registrada con el correo: " + request.getEmail());
        }

        String rut = (request.getRut() != null && !request.getRut().isBlank())
                ? request.getRut().trim()
                : "SR-" + UUID.randomUUID().toString().replace("-", "").substring(0, 9);

        if (clienteRepository.existsByRut(rut)) {
            throw new IllegalArgumentException("Ya existe una cuenta registrada con el RUT: " + rut);
        }

        Cliente cliente = new Cliente();
        cliente.setRut(rut);
        cliente.setNombre(request.getNombre().trim());
        cliente.setApellido((request.getApellido() != null && !request.getApellido().isBlank())
                ? request.getApellido().trim() : "-");
        cliente.setEmail(request.getEmail().trim().toLowerCase());
        cliente.setTelefono((request.getTelefono() != null && !request.getTelefono().isBlank())
                ? request.getTelefono().trim() : "Sin teléfono");
        cliente.setContrasena(passwordEncoder.encode(request.getPassword()));
        cliente.setDireccion((request.getDireccion() != null && !request.getDireccion().isBlank())
                ? request.getDireccion().trim() : "Sin dirección");
        cliente.setComunaId(request.getComunaId());
        cliente.setCreadoEn(LocalDateTime.now());
        cliente.setRol("USER");

        Cliente guardado = clienteRepository.save(cliente);

        UserDetails userDetails = userDetailsService.loadUserByUsername(guardado.getEmail());
        String token = jwtService.generateToken(userDetails);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse(token, guardado.getEmail(), guardado.getNombre(), guardado.getRol()));
    }
}
