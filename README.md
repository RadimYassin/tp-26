# TP26 - Architecture Microservices Spring Boot

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.4-blue.svg)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED.svg)](https://docs.docker.com/compose/)

Application microservices professionnelle pour la gestion de livres avec service de tarification intégré. Ce projet démontre une architecture microservices moderne avec mécanismes de résilience, monitoring et déploiement conteneurisé.

## 📋 Table des Matières

- [Architecture](#-architecture)
- [Technologies](#-technologies)
- [Fonctionnalités](#-fonctionnalités)
- [Prérequis](#-prérequis)
- [Installation](#-installation)
- [Utilisation](#-utilisation)
- [Configuration](#-configuration)
- [API Endpoints](#-api-endpoints)
- [Monitoring](#-monitoring)
- [Auteur](#-auteur)

## 🏗️ Architecture

Le projet est composé de deux microservices indépendants :

### Book Service (Port 8081)
Microservice de gestion de livres avec les responsabilités suivantes :
- **Persistance** : Gestion du catalogue de livres via JPA/Hibernate
- **API REST** : Opérations CRUD complètes sur les livres
- **Intégration** : Communication avec le Pricing Service pour la récupération des tarifs
- **Résilience** : Circuit Breaker et mécanisme de retry via Resilience4j
- **Base de données** : MySQL (production) / H2 (développement)

### Pricing Service (Port 8082)
Microservice de tarification léger et performant :
- **Calcul de prix** : Fournit les tarifs pour les livres
- **API REST** : Endpoints de tarification
- **Stateless** : Service sans persistance pour des performances optimales

### Infrastructure
- **Base de données** : MySQL 8.4
- **Orchestration** : Docker Compose
- **Scalabilité** : 3 instances du Book Service pour la haute disponibilité
- **Réseau** : Réseau bridge dédié pour la communication inter-services

```
┌─────────────────────────────────────────────────────────────┐
│                    Docker Network                            │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │ Book Service │  │ Book Service │  │ Book Service │      │
│  │   (8081)     │  │   (8083)     │  │   (8084)     │      │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘      │
│         │                  │                  │              │
│         └──────────────────┴──────────────────┘              │
│                            │                                 │
│         ┌──────────────────┴──────────────────┐              │
│         │                                     │              │
│  ┌──────▼───────┐                    ┌───────▼────────┐     │
│  │    MySQL     │                    │ Pricing Service│     │
│  │   (3306)     │                    │     (8082)     │     │
│  └──────────────┘                    └────────────────┘     │
└─────────────────────────────────────────────────────────────┘
```

## 🛠️ Technologies

### Backend
- **Spring Boot 3.3.0** - Framework principal
- **Spring Data JPA** - Couche de persistance
- **Hibernate** - ORM
- **Spring Web** - API REST
- **Spring Boot Actuator** - Monitoring et health checks

### Résilience
- **Resilience4j** - Circuit Breaker et Retry patterns
  - Circuit Breaker configuré pour les appels inter-services
  - Retry automatique avec backoff exponentiel

### Base de données
- **MySQL 8.4** - Base de données de production
- **H2** - Base de données en mémoire pour le développement

### DevOps
- **Docker** - Conteneurisation
- **Docker Compose** - Orchestration multi-conteneurs
- **Maven** - Gestion des dépendances et build

## ✨ Fonctionnalités

### Gestion de Livres
- ✅ Création, lecture, mise à jour et suppression de livres
- ✅ Persistance dans MySQL avec JPA/Hibernate
- ✅ Validation des données

### Tarification
- ✅ Calcul dynamique des prix
- ✅ API REST pour la récupération des tarifs
- ✅ Service haute performance sans persistance

### Résilience et Fiabilité
- ✅ **Circuit Breaker** : Protection contre les défaillances en cascade
- ✅ **Retry Mechanism** : Tentatives automatiques en cas d'échec (3 tentatives, 300ms d'attente)
- ✅ **Health Checks** : Monitoring de l'état des services
- ✅ **Graceful Degradation** : Gestion élégante des erreurs

### Monitoring
- ✅ Spring Boot Actuator activé
- ✅ Endpoints `/actuator/health` et `/actuator/info`
- ✅ Health checks Docker pour orchestration
- ✅ Probes Kubernetes (liveness/readiness)

## 📦 Prérequis

- **Java 17** ou supérieur
- **Maven 3.6+**
- **Docker** et **Docker Compose**
- **Git**

## 🚀 Installation

### 1. Cloner le projet

```bash
git clone <repository-url>
cd tp-26-main
```

### 2. Compilation des services (optionnel)

```bash
# Book Service
cd book-service
mvn clean install
cd ..

# Pricing Service
cd pricing-service
mvn clean install
cd ..
```

### 3. Démarrage avec Docker Compose

```bash
docker-compose up -d
```

Cette commande va :
- Créer et démarrer le conteneur MySQL
- Construire et démarrer le Pricing Service
- Construire et démarrer 3 instances du Book Service
- Configurer le réseau et les dépendances

### 4. Vérification du déploiement

```bash
# Vérifier l'état des conteneurs
docker-compose ps

# Consulter les logs
docker-compose logs -f
```

## 💻 Utilisation

### Accès aux services

- **Book Service Instance 1** : http://localhost:8081
- **Book Service Instance 2** : http://localhost:8083
- **Book Service Instance 3** : http://localhost:8084
- **Pricing Service** : http://localhost:8082
- **MySQL** : localhost:3306

### Health Checks

```bash
# Book Service
curl http://localhost:8081/actuator/health

# Pricing Service
curl http://localhost:8082/actuator/health
```

### Arrêt des services

```bash
# Arrêt des conteneurs
docker-compose down

# Arrêt et suppression des volumes
docker-compose down -v
```

## ⚙️ Configuration

### Book Service (`book-service/src/main/resources/application.yml`)

```yaml
server:
  port: 8081

pricing:
  base-url: http://localhost:8082

spring:
  jpa:
    hibernate:
      ddl-auto: update

resilience4j:
  retry:
    instances:
      pricing:
        maxAttempts: 3
        waitDuration: 300ms
  circuitbreaker:
    instances:
      pricing:
        failureRateThreshold: 50
        waitDurationInOpenState: 10s
```

### Pricing Service (`pricing-service/src/main/resources/application.yml`)

```yaml
server:
  port: 8082

management:
  endpoints:
    web:
      exposure:
        include: "health,info"
```

### Variables d'environnement Docker

Les variables suivantes peuvent être configurées dans `docker-compose.yml` :

- `MYSQL_DATABASE` : Nom de la base de données (défaut: bookdb)
- `MYSQL_USER` : Utilisateur MySQL (défaut: bookuser)
- `MYSQL_PASSWORD` : Mot de passe MySQL (défaut: bookpass)
- `SPRING_PROFILES_ACTIVE` : Profil Spring actif (défaut: docker)

## 📡 API Endpoints

### Book Service

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/actuator/health` | État de santé du service |
| GET | `/actuator/info` | Informations sur le service |

### Pricing Service

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/actuator/health` | État de santé du service |
| GET | `/actuator/info` | Informations sur le service |

> **Note** : Les endpoints métier spécifiques dépendent de l'implémentation des contrôleurs dans chaque service.

## 📊 Monitoring

### Spring Boot Actuator

Les deux services exposent des endpoints Actuator pour le monitoring :

- **Health** : `/actuator/health` - État de santé détaillé
- **Info** : `/actuator/info` - Informations sur l'application

### Resilience4j

Le Book Service intègre Resilience4j avec :

- **Circuit Breaker** :
  - Seuil d'échec : 50%
  - Fenêtre glissante : 10 appels
  - Durée en état ouvert : 10 secondes

- **Retry** :
  - Nombre de tentatives : 3
  - Délai entre tentatives : 300ms

## 👤 Auteur

**Radim Yassine**
- Email: radim.yassine@example.com
- Rôle: Software Architect & Developer

## 📄 Licence

Ce projet est développé dans un cadre académique (TP26).

---

## 🔧 Développement

### Structure du projet

```
tp-26-main/
├── book-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/bookservice/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
├── pricing-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/pricingservice/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
├── docker-compose.yml
└── README.md
```

### Exécution en mode développement

```bash
# Book Service (avec H2)
cd book-service
mvn spring-boot:run

# Pricing Service
cd pricing-service
mvn spring-boot:run
```

### Tests

```bash
# Exécuter les tests
mvn test

# Avec couverture
mvn clean test jacoco:report
```

---

**Version** : 1.0.0  
**Dernière mise à jour** : 2026-01-01
#   t p - 2 6  
 