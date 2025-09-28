package com.soademo.utils;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.security.Key;

public class JwtUtil {
    private static final String SECRET_KEY = "mysecretkey123456789012345678901234"; // >=32 ký tự
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1h

    private static final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // Sinh token
    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // Lấy UserDetail từ token
    public static com.soademo.models.UserDetail getUserDetail(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            String username = claims.getSubject();
            // Nếu cần, có thể lấy thêm các thông tin khác từ claims
            return new com.soademo.models.UserDetail(username, null, token);
        } catch (JwtException e) {
            return null;
        }
    }

    // Kiểm tra token hợp lệ
    public static boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}
