package com.erp.course.security;

import com.erp.course.exception.ApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.stereotype.Component;

/** Checks the Google ID token: signature, expiry, issuer, audience and email. */
@Component
public class GoogleTokenVerifier {
    // Not a @Bean on purpose: the JwtDecoder bean is only for our own tokens.
    private final NimbusJwtDecoder decoder =
            NimbusJwtDecoder.withJwkSetUri("https://www.googleapis.com/oauth2/v3/certs").build();
    private final String clientId;

    public GoogleTokenVerifier(@Value("${app.google.client-id}") String clientId) {
        this.clientId = clientId;
    }

    public String verifiedEmail(String credential) {
        try {
            Jwt jwt = decoder.decode(credential);
            String issuer = jwt.getClaimAsString("iss");
            boolean issuerOk = "https://accounts.google.com".equals(issuer) || "accounts.google.com".equals(issuer);
            boolean audienceOk = jwt.getAudience() != null && jwt.getAudience().contains(clientId);
            boolean emailOk = Boolean.TRUE.equals(jwt.getClaimAsBoolean("email_verified"));
            if (!issuerOk || !audienceOk || !emailOk) {
                throw new ApiException(HttpStatus.UNAUTHORIZED, "Google login was rejected");
            }
            return jwt.getClaimAsString("email");
        } catch (JwtException e) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Google token is not valid or has expired");
        }
    }
}
