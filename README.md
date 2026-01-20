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

- Endpoint : `POST /auth/signup`
- Création d’un nouvel utilisateur
- Le mot de passe est **haché avec BCrypt**
- Les données sont enregistrées en base de données

---

### 2️⃣ Authentification (Login)

- Endpoint : `POST /auth/login`
- Vérification des identifiants via `AuthenticationManager`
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

- Le filtre `JwtAuthenticationFilter` :
  - Intercepte la requête
  - Extrait et valide le JWT
  - Injecte l’authentification dans le `SecurityContext`

---

### 🔐 Sécurité

- `SessionCreationPolicy.STATELESS`
- Protection des endpoints avec Spring Security
- Endpoints publics :
  - `/auth/**`
  - `/h2-console/**`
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

Implémentation de `UserDetails` qui :

- Adapte l’entité `Customer` à Spring Security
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

## 🧪 Tests

Le projet inclut des **tests d’intégration** permettant de valider le bon fonctionnement du système d’authentification JWT, en testant **le flux réel complet** :

> Controller → Service → Spring Security → Repository → Base de données (H2)

Aucun mock n’est utilisé pour ces tests.

---

### 🔍 Types de tests implémentés

#### ✅ Test d’inscription (`/auth/signup`)

**Objectif**

- Vérifier la création d’un utilisateur
- Vérifier le hash du mot de passe
- Vérifier la persistance en base de données

**Scénario testé**

- Envoi d’une requête `POST /auth/signup`
- Vérification du statut HTTP `200 OK`
- Vérification des données retournées
- Vérification de la présence de l’utilisateur en base H2

---

#### ✅ Test d’authentification (`/auth/login`)

**Objectif**

- Vérifier l’authentification d’un utilisateur existant
- Valider les identifiants via Spring Security
- Générer un token JWT valide

**Scénario testé**

- Création d’un utilisateur en base H2
- Envoi d’une requête `POST /auth/login`
- Vérification du statut HTTP `200 OK`
- Vérification de la présence du token JWT et de sa durée d’expiration

---

#### 🔐 Test de validité du JWT

**Objectif**

- Vérifier que le JWT généré est valide
- Vérifier le `subject` (email de l’utilisateur)
- Vérifier la signature et l’expiration du token

**Scénario testé**

- Authentification réussie via `/auth/login`
- Extraction du token depuis la réponse
- Validation du token avec `JwtService`
- Chargement du `UserDetails` réel via `UserDetailsService`

---

### 🗄️ Base de données de test

Les tests utilisent une **base de données H2 en mémoire**, configurée via le profil `test`.

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=create-drop
```

---

### ▶️ Lancer les tests

Pour exécuter tous les tests :

```text
mvn test
```

Pour exécuter uniquement les tests d’intégration :

```text
mvn -Dtest=\*IT test
```

---

### 👤 Auteur

**Hicham BAÂLLOU**

📫 GitHub : `@DevBallou`
