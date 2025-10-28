package com.nirmal.project1.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {

    private static final String SECRET_KEY = "this_is_a_very_secure_secret_key_12345"; // keep secret & long
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

    private static final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    /**
     * Generate a signed JWT token with userId as subject.
     */
    public static String generateToken(Long userId) {
    	if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null when generating token");
        }
        return Jwts.builder()
                .setSubject(String.valueOf(userId)) // Store userId as subject
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Validate the JWT token.
     */
    public static boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException e) {
            System.out.println("Token expired: " + e.getMessage());
        } catch (UnsupportedJwtException e) {
            System.out.println("Unsupported JWT: " + e.getMessage());
        } catch (MalformedJwtException e) {
            System.out.println("Malformed JWT: " + e.getMessage());
        }catch (IllegalArgumentException e) {
            System.out.println("Token is null or empty: " + e.getMessage());
        }
        return false;
    }

    /**
     * Extract userId from JWT claims safely.
     */
    public static Long extractUserId(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            String subject = claims.getSubject();

            if (subject == null || subject.equalsIgnoreCase("null") || subject.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid or missing subject (userId) in token");
            }

            return Long.parseLong(subject);

        } catch (ExpiredJwtException e) {
            throw new SecurityException("Token expired", e);
        } catch (JwtException e) {
            throw new SecurityException("Invalid JWT token: " + e.getMessage(), e);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("User ID in token is not numeric", e);
        }
    }
}
