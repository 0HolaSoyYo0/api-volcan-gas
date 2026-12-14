package cl.duoc.api_volcan_gas.security;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitarios para JwtService")
class JwtServiceTest {

    @Test
    @DisplayName("Debe generar, extraer claims y validar correctamente un token JWT")
    void deberiaGenerarYValidarToken() {
        JwtService jwtService = new JwtService();
        String secretoBase64 = "NDA0RTYzNTI2NjU1NkE1ODZFMzI3MjM1NzUzODc4MkY0MTNGNDQyODQ3MkI0QjYyNTA2NDUzNjc1NjZCNTlWMA==";
        ReflectionTestUtils.setField(jwtService, "secretKey", secretoBase64);
        ReflectionTestUtils.setField(jwtService, "jwtExpirationMs", 3600000L);

        UserDetails usuario = User.builder()
                .username("admin@volcangas.cl")
                .password("hashedPassword")
                .authorities("ROLE_ADMIN")
                .build();

        String token = jwtService.generateToken(usuario);

        assertNotNull(token);
        assertEquals("admin@volcangas.cl", jwtService.extractUsername(token));
        assertEquals("ROLE_ADMIN", jwtService.extractRol(token));
        assertTrue(jwtService.isTokenValid(token, usuario));
    }
}
