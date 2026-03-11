package br.com.rian.ecommerce.security.jwt;

import br.com.rian.ecommerce.dto.security.TokenDTO;
import br.com.rian.ecommerce.exception.InvalidJwtAuthenticationException;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JwtTokenProvider {

    @Value("${security.jwt.token.secret-key}")
    private String secretKey;

    @Value("${security.jwt.token.expire-length}")
    private long validityInMilliseconds;

    private final UserDetailsService userDetailsService;

    private Algorithm algorithm;

    @PostConstruct
    protected void init() {
        algorithm = Algorithm.HMAC256(secretKey);
    }

    public TokenDTO createAccessToken(String username, List<String> roles) {

        Date now = new Date();
        Date validity = new Date(now.getTime() + validityInMilliseconds);

        String accessToken = generateAccessToken(username, roles, now, validity);
        String refreshToken = generateRefreshToken(username, roles, now);

        return new TokenDTO(
                username,
                true,
                now,
                validity,
                accessToken,
                refreshToken
        );
    }

    public TokenDTO refreshToken(String refreshTokenHeader) {

        String token = "";

        if (containsBearer(refreshTokenHeader)) {
            token = refreshTokenHeader.substring(7);
        }

        JWTVerifier verifier = JWT.require(algorithm).build();
        DecodedJWT decodedJWT = verifier.verify(token);

        String username = decodedJWT.getSubject();
        List<String> roles = decodedJWT.getClaim("roles").asList(String.class);

        return createAccessToken(username, roles);
    }

    private String generateAccessToken(String username, List<String> roles, Date now, Date validity) {

        String issuer = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .build()
                .toUriString();

        return JWT.create()
                .withSubject(username)
                .withIssuer(issuer)
                .withIssuedAt(now)
                .withExpiresAt(validity)
                .withClaim("roles", roles)
                .sign(algorithm);
    }

    private String generateRefreshToken(String username, List<String> roles, Date now) {

        Date refreshValidity = new Date(now.getTime() + validityInMilliseconds * 3);

        return JWT.create()
                .withSubject(username)
                .withIssuedAt(now)
                .withExpiresAt(refreshValidity)
                .withClaim("roles", roles)
                .sign(algorithm);
    }

    public Authentication getAuthentication(String token) {

        DecodedJWT decodedJWT = decodeToken(token);

        UserDetails userDetails = userDetailsService
                .loadUserByUsername(decodedJWT.getSubject());

        return new UsernamePasswordAuthenticationToken(
                userDetails,
                "",
                userDetails.getAuthorities()
        );
    }

    private DecodedJWT decodeToken(String token) {

        JWTVerifier verifier = JWT.require(algorithm).build();
        return verifier.verify(token);
    }

    public String resolveToken(HttpServletRequest request) {

        String bearerToken = request.getHeader("Authorization");

        if (containsBearer(bearerToken)) {
            return bearerToken.substring(7);
        }

        return null;
    }

    public boolean validateToken(String token) {

        try {

            if (StringUtils.isBlank(token)) {
                return false;
            }

            DecodedJWT decodedJWT = decodeToken(token);

            return !decodedJWT.getExpiresAt().before(new Date());

        } catch (Exception ex) {

            return false;
        }
    }

    private boolean containsBearer(String token) {
        return StringUtils.isNotBlank(token) && token.startsWith("Bearer ");
    }
}