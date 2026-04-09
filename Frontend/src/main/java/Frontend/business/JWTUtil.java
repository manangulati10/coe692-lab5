package Frontend.business;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;

public class JWTUtil {

    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final long EXPIRATION_TIME = 3600000; // 1 hour

    public static String createToken(String userId, String role) {
        return Jwts.builder()
                .setSubject(userId)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SECRET_KEY)
                .compact();
    }

    public static Claims decodeToken(String token) {
        try {
            Jws<Claims> jws = Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(token);
            return jws.getBody();
        } catch (JwtException e) {
            System.out.println("Invalid token: " + e);
            return null;
        }
    }

    public static boolean isValid(String token) {
        return decodeToken(token) != null;
    }

    public static String getUserId(String token) {
        Claims claims = decodeToken(token);
        return claims != null ? claims.getSubject() : null;
    }

    public static String getRole(String token) {
        Claims claims = decodeToken(token);
        return claims != null ? (String) claims.get("role") : null;
    }
}