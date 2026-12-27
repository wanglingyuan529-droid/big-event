package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import com.example.demo.utils.JwtUtil;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.SignatureException;

@SpringBootTest
class DemoApplicationTests {

	private static final SecretKey TEST_KEY = Jwts.SIG.HS256.key().build();

	@Autowired
	private JwtUtil jwtUtil;

	@DynamicPropertySource
	static void jwtConfig(DynamicPropertyRegistry registry) {
		registry.add("app.jwt.secret", () -> Base64.getEncoder().encodeToString(TEST_KEY.getEncoded()));
	}

	@Test
	void contextLoads() {
	}

	@Test
	void createsAndParsesToken() {
		String token = jwtUtil.create(1L, "testuser");
		Claims claims = jwtUtil.parse(token);

		assertEquals("1", claims.getSubject());
		assertEquals("testuser", claims.get("username", String.class));
	}

	@Test
	void rejectsTokenSignedWithAnotherKey() {
		String token = Jwts.builder()
				.subject("1")
				.expiration(Date.from(Instant.now().plusSeconds(60)))
				.signWith(Jwts.SIG.HS256.key().build())
				.compact();

		assertThrows(SignatureException.class, () -> jwtUtil.parse(token));
	}

	@Test
	void rejectsExpiredToken() {
		String token = Jwts.builder()
				.subject("1")
				.expiration(Date.from(Instant.EPOCH))
				.signWith(TEST_KEY)
				.compact();

		assertThrows(ExpiredJwtException.class, () -> jwtUtil.parse(token));
	}

}
