package it.nxtvision.config;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtils {
	
	    private final String SECRET_KEY = "Hr89d9jf0292bdjLjNd93kdhjyuyghjhjkhkjbkjjF92nFNdk93kfj92jfkdLdkEkdFkeoDkeDqwoPWleDjfj9r"; // Replace with env-secure key
	    private final long EXPIRATION_TIME = 86400000; // 1 day

	    public String generateToken(String username) {
	        return Jwts.builder()
	            .setSubject(username)
	            .setIssuedAt(new Date())
	            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
	            .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
	            .compact();
	    }

	    public String extractUsername(String token) {
	        return Jwts.parser()
	            .setSigningKey(SECRET_KEY)
	            .parseClaimsJws(token)
	            .getBody()
	            .getSubject();
	    }

	    public boolean validateToken(String token) {
	        try {
	            Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    }
}
