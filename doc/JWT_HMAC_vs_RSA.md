# ?? JWT: HMAC SHA-256 vs RSA - Explica??o da Implementa??o

Este documento explica por que escolhemos **HMAC SHA-256** em vez de **RSA com chaves p?blica/privada** para a implementa??o JWT em nossa aplica??o.

## ?? ?ndice

1. [Contexto da Aplica??o](#contexto-da-aplica??o)
2. [Compara??o HMAC SHA-256 vs RSA](#compara??o-hmac-sha-256-vs-rsa)
3. [Quando usar cada abordagem](#quando-usar-cada-abordagem)
4. [Nossa Implementa??o Atual](#nossa-implementa??o-atual)
5. [Exemplo de Implementa??o RSA](#exemplo-de-implementa??o-rsa)
6. [Conclus?o](#conclus?o)

## ?? Contexto da Aplica??o

Nossa aplica??o ? um sistema **monol?tico** de autentica??o e gerenciamento de clientes onde:

- ? **Mesmo servidor** gera E valida tokens JWT
- ? **Arquitetura simples** sem microservi?os
- ? **API REST** para opera??es CRUD
- ? **Escopo educacional** com foco em aprendizado

## ?? Compara??o HMAC SHA-256 vs RSA

| Aspecto | **HMAC SHA-256** (Nossa escolha) | **RSA (P?blica/Privada)** |
|---------|----------------------------------|----------------------------|
| **Algoritmo** | Symmetric Key (chave sim?trica) | Asymmetric Key (chave assim?trica) |
| **Chaves** | Uma chave secreta compartilhada | Par de chaves (p?blica + privada) |
| **Velocidade** | ? Muito r?pido | ?? Mais lento (criptografia pesada) |
| **Complexidade** | ? Simples de implementar | ?? Mais complexo |
| **Gest?o** | Uma string secreta | Gerenciamento de certificados |
| **Tamanho do token** | Menor | Maior |
| **Rota??o de chaves** | Simples | Complexa |
| **Distribui??o** | Chave deve ser secreta | Chave p?blica pode ser compartilhada |

## ?? Quando usar cada abordagem

### ? **HMAC SHA-256** - Nossa Implementa??o

**Ideal para:**
- ?? **Aplica??es monol?ticas**
- ?? **APIs internas simples**
- ?? **Sistemas de autentica??o ?nicos**
- ?? **Projetos educacionais**
- ? **Prototipa??o r?pida**
- ?? **Quando apenas um servi?o precisa validar tokens**

**Caracter?sticas:**
```yaml
Seguran?a: Alta (para o contexto)
Performance: Excelente
Manuten??o: Simples
Curva de aprendizado: Baixa
```

### ?? **RSA (Chaves P?blica/Privada)**

**Ideal para:**
- ?? **Microservi?os**
- ?? **Sistemas distribu?dos**
- ?? **SSO (Single Sign-On)**
- ?? **Federa??o de identidade**
- ?? **Integra??o com sistemas externos**
- ?? **Quando m?ltiplos servi?os precisam validar tokens**

**Caracter?sticas:**
```yaml
Seguran?a: Muito alta
Performance: Moderada
Manuten??o: Complexa
Curva de aprendizado: Alta
```

## ??? Nossa Implementa??o Atual

### Configura??o (application.properties)
```properties
# Chave secreta para JWT (256+ bits)
app.jwt.secret=SENACSecretKeyForJWTToken123456789012345678901234567890
app.jwt.expiration=86400000
```

### Classe JwtUtil (HMAC SHA-256)
```java
@Component
public class JwtUtil {
    
    @Value("${app.jwt.secret}")
    private String jwtSecret;
    
    @Value("${app.jwt.expiration}")
    private int jwtExpirationMs;
    
    // Gerar token com chave sim?trica
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(getSignKey()) // HMAC SHA-256
                .compact();
    }
    
    // Validar token com a MESMA chave
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }
    
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignKey()) // HMAC SHA-256
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    
    private SecretKey getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
```

### Fluxo de Autentica??o

```
ÚÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄ¿
³ 1. LOGIN                                                ³
³                                                         ³
³ Cliente ? POST /login (user/pass)                      ³
³           ?                                             ³
³ Backend valida credenciais                             ³
³           ?                                             ³
³ JwtUtil.generateToken()                                ³
³   - Usa chave secreta HMAC                             ³
³   - Cria JWT assinado                                  ³
³           ?                                             ³
³ Retorna token no Cookie httpOnly                       ³
ÀÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÙ
                          ?
ÚÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄ¿
³ 2. REQUISI??ES SEGUINTES                                ³
³                                                         ³
³ Cliente ? GET /clientes (Cookie com token)             ³
³           ?                                             ³
³ JwtAuthenticationFilter extrai token do cookie         ³
³           ?                                             ³
³ JwtUtil.extractUsername(token)                         ³
³   - Usa MESMA chave secreta HMAC                       ³
³   - Valida assinatura                                  ³
³   - Extrai username                                    ³
³           ?                                             ³
³ Autentica usu?rio no SecurityContext                   ³
³           ?                                             ³
³ Processa requisi??o                                    ³
ÀÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÙ
```

### ? Vantagens da Nossa Implementa??o

1. **Simplicidade:** Uma ?nica string secreta
2. **Performance:** HMAC ? muito r?pido
3. **Manuten??o:** F?cil de entender e debugar
4. **Seguran?a:** Adequada para aplica??o monol?tica
5. **Educacional:** Conceitos claros para aprendizado

## ?? Exemplo de Implementa??o RSA (Para Compara??o)

Se quis?ssemos usar RSA, seria assim:

### Gerar Par de Chaves
```bash
# Chave privada (servidor gera token)
openssl genrsa -out private_key.pem 2048

# Chave p?blica (servi?os validam token)
openssl rsa -in private_key.pem -pubout -out public_key.pem
```

### Configura??o (application.properties)
```properties
# Caminhos para as chaves
app.jwt.private-key=classpath:keys/private_key.pem
app.jwt.public-key=classpath:keys/public_key.pem
app.jwt.expiration=86400000
```

### Classe JwtUtil com RSA
```java
@Component
public class JwtUtilRSA {
    
    @Value("${app.jwt.private-key}")
    private Resource privateKeyResource;
    
    @Value("${app.jwt.public-key}")
    private Resource publicKeyResource;
    
    @Value("${app.jwt.expiration}")
    private int jwtExpirationMs;
    
    private PrivateKey privateKey;
    private PublicKey publicKey;
    
    @PostConstruct
    public void init() throws Exception {
        // Carregar chave privada
        String privateKeyPEM = new String(
            privateKeyResource.getInputStream().readAllBytes()
        ).replaceAll("-----\\w+ PRIVATE KEY-----", "")
         .replaceAll("\\s", "");
        
        byte[] privateKeyBytes = Base64.getDecoder().decode(privateKeyPEM);
        PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        this.privateKey = keyFactory.generatePrivate(privateKeySpec);
        
        // Carregar chave p?blica
        String publicKeyPEM = new String(
            publicKeyResource.getInputStream().readAllBytes()
        ).replaceAll("-----\\w+ PUBLIC KEY-----", "")
         .replaceAll("\\s", "");
        
        byte[] publicKeyBytes = Base64.getDecoder().decode(publicKeyPEM);
        X509EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(publicKeyBytes);
        this.publicKey = keyFactory.generatePublic(publicKeySpec);
    }
    
    // Gerar token com CHAVE PRIVADA
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(privateKey, Jwts.SIG.RS256) // RSA com chave privada
                .compact();
    }
    
    // Validar token com CHAVE P?BLICA
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }
    
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(publicKey) // RSA com chave p?blica
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
```

### Fluxo RSA (Arquitetura Distribu?da)

```
ÚÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄ¿
³ SERVI?O DE AUTENTICA??O (Servidor Principal)            ³
³                                                         ³
³ - Possui CHAVE PRIVADA                                 ³
³ - Gera tokens JWT                                      ³
³ - Assina com RS256                                     ³
³                                                         ³
³ generateToken(user) ? JWT assinado                     ³
ÀÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÙ
                          ?
                   Token enviado
                          ?
ÚÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄ¿
³ MICROSERVI?O A (Cat?logo)                               ³
³                                                         ³
³ - Possui CHAVE P?BLICA                                 ³
³ - Valida tokens                                        ³
³ - N?o pode gerar tokens                                ³
³                                                         ³
³ validateToken(jwt) ? ? V?lido                          ³
ÀÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÙ
                          ?
ÚÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄ¿
³ MICROSERVI?O B (Pagamentos)                             ³
³                                                         ³
³ - Possui CHAVE P?BLICA                                 ³
³ - Valida tokens                                        ³
³ - N?o pode gerar tokens                                ³
³                                                         ³
³ validateToken(jwt) ? ? V?lido                          ³
ÀÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÄÙ
```

### Vantagens do RSA

1. **Distribui??o Segura:** Chave p?blica pode ser compartilhada
2. **M?ltiplos Validadores:** V?rios servi?os validam tokens
3. **Seguran?a Avan?ada:** Chave privada isolada
4. **SSO:** Um servi?o gera, outros validam

### Desvantagens do RSA

1. **Complexidade:** Gerenciamento de certificados
2. **Performance:** Mais lento que HMAC
3. **Tamanho:** Tokens maiores
4. **Manuten??o:** Rota??o de chaves mais complexa

## ?? Conclus?o

### Por que escolhemos HMAC SHA-256?

? **Adequado ao contexto:**
- Aplica??o monol?tica
- Mesmo servidor gera e valida tokens
- N?o h? necessidade de distribuir valida??o

? **Vantagens pr?ticas:**
- Simples de implementar
- Performance excelente
- Manuten??o f?cil
- Seguran?a adequada para o escopo

? **Foco educacional:**
- Conceitos claros
- C?digo mais leg?vel
- Menos overhead de infraestrutura

### Quando migrar para RSA?

Considere RSA se a aplica??o evoluir para:

1. ?? **Arquitetura de microservi?os**
2. ?? **M?ltiplos servi?os independentes**
3. ?? **SSO entre aplica??es**
4. ?? **Integra??o com sistemas externos**
5. ?? **APIs p?blicas consumidas por terceiros**

### Resumo Final

| Crit?rio | Nossa Aplica??o | Recomenda??o |
|----------|-----------------|--------------|
| Arquitetura | Monol?tica | ? HMAC |
| Distribui??o | Servidor ?nico | ? HMAC |
| Valida??o | Mesmo servi?o | ? HMAC |
| Complexidade | Baixa desejada | ? HMAC |
| Performance | Alta prioridade | ? HMAC |
| Educacional | Sim | ? HMAC |

**?? A escolha de HMAC SHA-256 ? perfeita para nossa aplica??o!**

---

## ?? Refer?ncias

- [JWT.io - Introduction](https://jwt.io/introduction)
- [RFC 7519 - JSON Web Token](https://datatracker.ietf.org/doc/html/rfc7519)
- [Spring Security - JWT](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html)
- [JJWT Library](https://github.com/jwtk/jjwt)

**?? Projeto Educacional - SENAC**  
**Sistema de Autentica??o JWT com Spring Boot**
