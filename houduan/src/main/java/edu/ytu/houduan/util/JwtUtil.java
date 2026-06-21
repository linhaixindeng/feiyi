package edu.ytu.houduan.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import java.util.Date;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;


public class JwtUtil {
    private static final SecretKey KEY = Keys.hmacShaKeyFor("feiyi-secret-key-must-be-at-least-32-bytes!".getBytes());

    private static final long EXPIRE = 1000L * 60 * 60 * 24;

    public static String generateToken(Integer adminId, String username) {
        return Jwts.builder()
                .subject(username)                  // 主题,一般放用户名
                .claim("adminId", adminId)          // 自定义内容:管理员 id
                .issuedAt(new Date())               // 签发时间
                .expiration(new Date(System.currentTimeMillis() + EXPIRE)) // 过期时间
                .signWith(KEY)                      // 用密钥签名
                .compact();                         // 打包成最终字符串
    }

    public static Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(KEY)                    // 用同一把密钥验签
                .build()
                .parseSignedClaims(token)           // 验证并解析
                .getPayload();                      // 取出里面的数据
    }
}