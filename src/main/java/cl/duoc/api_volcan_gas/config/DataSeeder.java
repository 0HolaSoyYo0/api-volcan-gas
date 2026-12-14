package cl.duoc.api_volcan_gas.config;

import cl.duoc.api_volcan_gas.entity.Cliente;
import cl.duoc.api_volcan_gas.entity.Producto;
import cl.duoc.api_volcan_gas.repository.ClienteRepository;
import cl.duoc.api_volcan_gas.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        sembrarUsuariosBase();
        sembrarProductosBase();
    }

    private void sembrarUsuariosBase() {
        if (!clienteRepository.existsByEmail("admin@volcangas.cl")) {
            Cliente admin = new Cliente();
            admin.setRut("11111111-1");
            admin.setNombre("Admin");
            admin.setApellido("Volcán Gas");
            admin.setEmail("admin@volcangas.cl");
            admin.setTelefono("+56911111111");
            admin.setContrasena(passwordEncoder.encode("Admin1234!"));
            admin.setDireccion("Av. El Volcán 100, Chillán");
            admin.setCreadoEn(LocalDateTime.now());
            admin.setRol("ADMIN");
            clienteRepository.save(admin);
        }

        if (!clienteRepository.existsByEmail("cliente@volcangas.cl")) {
            Cliente user = new Cliente();
            user.setRut("22222222-2");
            user.setNombre("Cliente");
            user.setApellido("Prueba");
            user.setEmail("cliente@volcangas.cl");
            user.setTelefono("+56922222222");
            user.setContrasena(passwordEncoder.encode("Cliente1234!"));
            user.setDireccion("Calle Central 250, Chillán");
            user.setCreadoEn(LocalDateTime.now());
            user.setRol("USER");
            clienteRepository.save(user);
        }
    }

    private void sembrarProductosBase() {
        if (productoRepository.count() > 0) {
            return;
        }

        List<Producto> productos = List.of(
                crearProducto("Cilindro de Gas 5 kg", 12500, 32000, 5,
                        "Cilindro compacto de 5 kg ideal para estufas portátiles y camping.",
                        "/img/gas-5kg.png"),
                crearProducto("Cilindro de Gas 11 kg", 21500, 46000, 11,
                        "Cilindro de 11 kg para cocina doméstica y calefont.",
                        "/img/gas-11kg.png"),
                crearProducto("Cilindro de Gas 15 kg", 26500, 55000, 15,
                        "Cilindro de 15 kg de alto rendimiento para hogar y calefacción.",
                        "/img/gas-15kg.png"),
                crearProducto("Cilindro de Gas 45 kg", 72000, 125000, 45,
                        "Cilindro industrial de 45 kg para comercios y alta demanda.",
                        "/img/gas-45kg.png")
        );

        productoRepository.saveAll(productos);
    }

    private Producto crearProducto(
            String nombre,
            int precioRecarga,
            int precioNuevo,
            int capacidad,
            String descripcion,
            String imagen
    ) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setPrecioRecarga(BigDecimal.valueOf(precioRecarga));
        p.setPrecioNuevo(BigDecimal.valueOf(precioNuevo));
        p.setCapacidad(capacidad);
        p.setDescripcion(descripcion);
        p.setImagen(imagen);
        p.setEstado(1);
        return p;
    }
}
