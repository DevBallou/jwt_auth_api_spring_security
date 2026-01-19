# 🔐 JWT Authentication API – Spring Boot & Spring Security

![Java](https://img.shields.io/badge/Java-17+-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT-green)
![Build](https://img.shields.io/badge/Build-Maven-blue)

---

## 📌 Description

Ce projet implémente un **système d’authentification JWT stateless** avec **Spring Boot** et **Spring Security**.  
Il permet :
- l’inscription des utilisateurs
- l’authentification sécurisée
- la protection des endpoints REST via **JSON Web Tokens (JWT)**

Aucune session n’est stockée côté serveur.

---

## 🏗️ Architecture du projet

```text
src/main/java/org.example.jwtauthapi/
├── configs/
│   ├── ApplicationConfiguration
│   ├── JwtAuthenticationFilter
│   └── SecurityConfiguration
│
├── controllers/
│   ├── AuthenticationController
│   └── UserController
│
├── dao/
│   ├── entities/
│   │   └── Customer
│   └── repositories/
│       └── CustomerRepository
│
├── dtos/
│   ├── responses/
│   │   ├── CustomUser
│   │   └── LoginResponse
│   ├── LoginUserDto
│   └── RegisterUserDto
│
├── services/
│   ├── AuthenticationService
│   ├── JwtService
│   └── UserService
│
└── JwtAuthApiApplication
```

---

## 🔑 Principe de fonctionnement

Le système repose sur une **authentification JWT stateless**, ce qui signifie :
- Aucune session n’est stockée côté serveur
- Chaque requête protégée doit inclure un **JWT valide**
- Spring Security vérifie le token à chaque requête

---

## 🔄 Flux d’authentification

### 1️⃣ Inscription (Signup)

- Endpoint : ```POST /auth/signup```
- Création d’un nouvel utilisateur
- Le mot de passe est **haché avec BCrypt**
- Les données sont enregistrées en base de données

---

### 2️⃣ Authentification (Login)

- Endpoint : ```POST /auth/login```
- Vérification des identifiants via ```AuthenticationManager```
- Génération d’un **JWT signé**
- Retour du token et de sa durée d’expiration

```text
{
  "token": "jwt_token_here",
  "expiresIn": 86400000
}
```

---

### 3️⃣ Accès aux ressources protégées

- Le client envoie le token dans le header HTTP :

```text
Authorization: Bearer <JWT_TOKEN>
```

- Le filtre ```JwtAuthenticationFilter``` :
  - Intercepte la requête
  - Extrait et valide le JWT
  - Injecte l’authentification dans le ```SecurityContext```

---

### 🔐 Sécurité

- ```SessionCreationPolicy.STATELESS```
- Protection des endpoints avec Spring Security
- Endpoints publics :
  - ```/auth/**```
  - ```/h2-console/**```
- Tous les autres endpoints nécessitent une authentification

---

### 🧩 Composants clés
#### 🔧 SecurityConfiguration

Configure :
- La chaîne de filtres Spring Security
- La politique stateless
- Le filtre JWT
- Les endpoints publics

---

### 🛡️ JwtAuthenticationFilter

Filtre personnalisé qui :
- Vérifie la présence du JWT
- Valide le token
- Authentifie l’utilisateur pour chaque requête

---

### 🔑 JwtService

Service responsable de :
- Génération des tokens JWT
- Validation des tokens
- Extraction des informations (username, expiration)

---

### 👤 CustomUser

Implémentation de ```UserDetails``` qui :
- Adapte l’entité ```Customer``` à Spring Security
- Fournit les informations d’authentification

---

### ✅ Avantages de cette approche

- Authentification **scalable**
- Architecture **stateless**
- Compatible avec les architectures **microservices**
- Sécurité renforcée avec JWT + Spring Security
- Facile à étendre (roles, refresh tokens, OAuth2)👥

---

### 🚀 Évolutions possibles

- Gestion des rôles et permissions
- Refresh Token
- Blacklist des tokens
- Tests unitaires et d’intégration
- OAuth2 / OpenID Connect

---

### ▶️ Lancer le projet


```text
mvn clean install
mvn spring-boot:run
```

---

### 👤 Auteur

**Hicham BAÂLLOU**

📫 GitHub : ``` @DevBallou ```