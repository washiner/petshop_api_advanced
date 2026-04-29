package com.washiner.petshop_api_advanced.security;

import com.washiner.petshop_api_advanced.domain.entity.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class TokenService {

    // injeta o encoder e decoder do JWT — configurados no SecurityConfig
    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;

    public TokenService(JwtEncoder jwtEncoder, JwtDecoder jwtDecoder) {
        this.jwtEncoder = jwtEncoder;
        this.jwtDecoder = jwtDecoder;
    }

    @Value("${api.security.token.secret}")
    private String secret;

    public String gerarToken(Usuario usuario) {
        Instant agora = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("petshop-api")               // quem emitiu o token
                .subject(usuario.getEmail())          // dono do token
                .issuedAt(agora)                      // quando foi emitido
                .expiresAt(agora.plus(2, ChronoUnit.HOURS)) // expira em 2h
                .claim("role", usuario.getRole().name())     // role no payload
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }

    public String extrairEmail(String token) {
        // decodifica o token e extrai o subject (email)
        return jwtDecoder.decode(token).getSubject();
    }
}