package inventra.IMS.security;

import java.security.Key;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private static final String SECRET =
        "Inventory-super-secure-secret-key-123456";

    private final Key key =
        Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(
                    new Date(System.currentTimeMillis() + 86400000)
                )
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

	public boolean validateToken(String token, UserDetails userDetails) {
        	    final String username = extractUsername(token);
        	    return username.equals(userDetails.getUsername())
        	&& !isTokenExpired(token);
        	}

	private boolean isTokenExpired(String token) {
		// TODO Auto-generated method stub
		return false;
	}
}