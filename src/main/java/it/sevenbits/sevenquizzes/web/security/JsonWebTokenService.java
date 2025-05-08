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

/**
 * JSON web token service
 */
@Service("jsonWebTokenService")
public class JsonWebTokenService implements IJwtTokenService {
    private final JwtSettings settings;
    private final String roles = "roles";
    private final String id = "id";

    /**
     * Default constructor
     * @param settings jwt settings bean
     */
    public JsonWebTokenService(final JwtSettings settings) {
        this.settings = settings;
    }

    @Override
    public IUserCredentials parseToken(final String token) {
        Jws<Claims> claims = Jwts.parser()
                .setSigningKey(settings.getTokenSigningKey()).parseClaimsJws(token);

        String subject = claims.getBody().getSubject();
        String id = claims.getBody().get(this.id, String.class);
        List<String> roles = claims.getBody().get(this.roles, List.class);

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
        claims.put(roles, user.getRoles());
        claims.put(id, user.getUserId());

        return Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, settings.getTokenSigningKey())
                .compact();
    }
}
