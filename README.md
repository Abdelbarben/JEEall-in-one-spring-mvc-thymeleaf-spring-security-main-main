# JEEall-in-one-spring-mvc-thymeleaf-spring-security-main

Application Spring Boot (Spring MVC, Thymeleaf, Spring Security, JPA) — gestion de produits avec authentification.

## Prérequis

- Java 21+
- Maven (ou utiliser `./mvnw`)

## Lancer l'application

```bash
./mvnw spring-boot:run
```

Sous Windows :

```powershell
.\mvnw.cmd spring-boot:run
```

L'application démarre sur **http://localhost:8094**

## Comptes de test

| Utilisateur | Mot de passe | Rôles |
|-------------|--------------|-------|
| user1 | 1234 | USER |
| user2 | 1234 | USER |
| admin | 1234 | USER, ADMIN |

## Stack

- Spring Boot 3.4
- Spring MVC + Thymeleaf
- Spring Security
- Spring Data JPA
- H2 (base en mémoire)

## Package

`net.yassirrijali.bdccensetspringmvc`
