package com.TelantXp.Utilites;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Random;

import javax.crypto.SecretKey;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

import com.TelantXp.entity.UserEntity;
import com.TelantXp.security.SecurityConstants;
import com.TelantXp.security.Userprincipal;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class Utils {
	
	private final Random RANDOM = new Random();
	private final String IDGENRATESTRING = "bAs3VZ9RCFZAXJmMek2c";
	public String genrateId(int lenght) {
		return generateRandomlenght(lenght);
	}

	private String generateRandomlenght(int lenght) {
		// TODO Auto-generated method stub
		
		StringBuilder returnValue = new StringBuilder();
		for(int i=0;i<lenght;i++) {
			//this return value randomValue(like a random string that is our AdminID)
			returnValue.append(IDGENRATESTRING.charAt(RANDOM.nextInt(IDGENRATESTRING.length())));
		}
		return returnValue.toString();
	}
	
		public String GenrateToken(String email) {
			String commenKey = SecurityConstants.getTokenSecret();
			//Sha, Hs-52 - encryption algorithms	
			SecretKey secrtkey = Keys.hmacShaKeyFor(commenKey.getBytes());
		
			return Jwts.builder()
					.subject(email)
					.issuedAt(new Date().from(Instant.now()))
					.expiration(
							Date.from(Instant.now().plusSeconds(Long.parseLong(SecurityConstants.getTokenExpiration()))))
					.signWith(secrtkey)
					.compact(); //build the token
		}
 public static boolean hasTokenExpried(String token) {
	 boolean returnValue = false;
	 try {
		String commenkey = SecurityConstants.getTokenSecret();
		
		if(commenkey==null) {return true;}

		SecretKey key = Keys.hmacShaKeyFor(commenkey.getBytes(StandardCharsets.UTF_8));

		Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
		Date tokenExpirationTime = claims.getExpiration();
		Date toDayDate = new Date();
		returnValue = tokenExpirationTime.before(toDayDate);
	 }
	 catch (ExpiredJwtException e) {
		// TODO: handle exception
		 return true;
	}
	 
	 return returnValue;
 }
 
}
