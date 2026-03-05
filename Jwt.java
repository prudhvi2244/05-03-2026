// Generate Token

import java.util.Date;
import java.util.concurrent.TimeUnit;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

public class Jwt {

    private static String secretKey = "AdvithRajsonofPrudhviRajFromHyderabadAdvithRajsonofPrudhviRajFromHyderabad";

    static String generateToken() {

        String token = Jwts.builder()
                .setSubject("Prudhvi")
                .setIssuer("Raj")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(1)))
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();

        return token;
    }

    public static void main(String[] args) {
        var token = generateToken();
        System.out.println("Token : " + token);
    }

}
