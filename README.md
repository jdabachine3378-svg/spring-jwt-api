# Projet : API REST Sécurisée avec JWT  
## Technologie : Spring Boot 3 + Spring Security 6 + JPA + MySQL

---

## 📌 Introduction
Ce projet implémente une API REST sécurisée à l’aide de **JWT (JSON Web Token)**.  
L’objectif est de fournir un système d’authentification moderne permettant à un utilisateur de :
- Se connecter avec son **username** et **password**
- Recevoir un **token JWT**
- Accéder à des endpoints sécurisés uniquement avec ce token

Ce projet fait partie du **TP – API REST sécurisée avec JWT**.

---

## 🎯 Objectifs du projet
- Mettre en place un système d’authentification basé sur JWT  
- Sécuriser les endpoints selon le rôle (**USER / ADMIN**)  
- Gérer les utilisateurs et rôles avec **Spring Data JPA**  
- Initialiser les données automatiquement (admin + user)  
- Tester les endpoints avec **Postman**

---

## 🛠️ Technologies utilisées
- **Java 21**
- **Spring Boot 3.5.x**
- **Spring Security 6**
- **Spring Web**
- **Spring Data JPA**
- **MySQL**
- **Hibernate**
- **JWT (jjwt 0.11.5)**
- **Lombok**
- **Postman**

---

## 📁 Structure du projet
<img width="691" height="807" alt="image" src="https://github.com/user-attachments/assets/6d1d8829-235c-47c8-b798-3ea12b34c81b" />


---

## 🗄️ Configuration MySQL (`application.properties`)

properties
spring.application.name=spring-jwt-api

spring.datasource.url=jdbc:mysql://localhost:3306/security_jwt?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=MySuperSecretKeyForJwtAuthentication123456
jwt.expiration=3600000 ```

## 🚀 Initialisation des données (DataInitializer)

À chaque démarrage, l'application crée automatiquement :

2 rôles : ROLE_ADMIN, ROLE_USER

2 utilisateurs :

admin / 1234 / ADMIN

user / 1234 / USER

Aucune insertion manuelle n’est requise.


## 🧪 Tests avec Postman



## 👩‍💻 Auteur

Jamila DABACHINE
Master TEE – ENS Marrakech
Projet : Spring Security – JWT
