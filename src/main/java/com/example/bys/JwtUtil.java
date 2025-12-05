package com.example.bys;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * JWT工具类
 */
@Slf4j
@Component
public class JwtUtil {

    @Value("${JWT.secret}")
    private String SECRET_KEY;
    @Value("${JWT.expire}")
    private long EXPIRE_TIME;

    /**
     * 生成Token（基于用户名）
     */
    public String generateToken(String code) {
        // 过期时间
        Date expireDate = new Date(System.currentTimeMillis() + EXPIRE_TIME);

        return JWT.create()
                .withClaim("code", code) // 自定义载荷（存储用户标识）
                .withExpiresAt(expireDate) // 设置过期时间
                .sign(Algorithm.HMAC256(SECRET_KEY)); // 签名算法（HMAC256）
    }

    /**
     * 验证Token有效性
     */
    public boolean verifyToken(String token) {
        try {
            JWTVerifier verifier = JWT.require(Algorithm.HMAC256(SECRET_KEY)).build();
            verifier.verify(token); // 验证Token（过期/签名错误会抛异常）
            return true;
        } catch (Exception e) {
            log.error("Token验证失败：", e);
            return false;
        }
    }

    /**
     * 从Token中解析用户名
     */
    public String getUsernameFromToken(String token) {
        try {
            DecodedJWT decodedJWT = JWT.decode(token);
            return decodedJWT.getClaim("code").asString();
        } catch (Exception e) {
            log.error("解析Token用户名失败：", e);
            return null;
        }
    }
}
