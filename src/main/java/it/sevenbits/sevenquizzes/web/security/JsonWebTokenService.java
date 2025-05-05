package it.sevenbits.sevenquizzes.web.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import it.sevenbits.sevenquizzes.core.model.User;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service("jsonWebTokenService")
public class JsonWebTokenService implements IJwtTokenService {
    private final JwtSettings settings;
    private final String ROLES = "roles";
    private final String ID = "id";

    public JsonWebTokenService(final JwtSettings settings) {
        this.settings = settings;
    }

    @Override
    public IUserCredentials parseToken(final String token) {
        Jws<Claims> claims = Jwts.parser()
                .setSigningKey(settings.getTokenSigningKey()).parseClaimsJws(token);

        String subject = claims.getBody().getSubject();
        String id = claims.getBody().get(ID, String.class);
        List<String> roles = claims.getBody().get(ROLES, List.class);

        return new UserCredentials(id, subject, Collections.unmodifiableList(roles));
    }

    @Override
    public String createToken(final User user) {
        Instant now = Instant.now();

        Claims claims = Jwts.claims()
                .setIssuer(settings.getTokenIssuer())
                .setIssuedAt(Date.from(now))
                .setSubject(user.getUsername())
                .setExpiration(Date.from(now.plus(settings.getTokenExpiredIn())));
        claims.put(ROLES, user.getRoles());
        claims.put(ID, user.getUserId());

        return Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, settings.getTokenSigningKey())
                .compact();
    }
}
