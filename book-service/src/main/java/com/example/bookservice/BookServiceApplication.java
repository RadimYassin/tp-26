package com.example.bookservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée principal du microservice de gestion de livres (Book Service).
 * 
 * <p>
 * Ce microservice fait partie d'une architecture microservices et assure les
 * responsabilités suivantes :
 * </p>
 * <ul>
 * <li>Gestion du catalogue de livres avec persistance JPA/Hibernate</li>
 * <li>Exposition d'API REST pour les opérations CRUD sur les livres</li>
 * <li>Intégration avec le Pricing Service pour la récupération des tarifs</li>
 * <li>Mécanismes de résilience (Circuit Breaker, Retry) via Resilience4j</li>
 * <li>Monitoring et health checks via Spring Boot Actuator</li>
 * </ul>
 * 
 * <p>
 * <b>Technologies utilisées :</b>
 * </p>
 * <ul>
 * <li>Spring Boot 3.3.0</li>
 * <li>Spring Data JPA</li>
 * <li>MySQL (production) / H2 (développement)</li>
 * <li>Resilience4j pour la résilience</li>
 * <li>Spring Boot Actuator pour le monitoring</li>
 * </ul>
 * 
 * <p>
 * <b>Configuration :</b>
 * </p>
 * <ul>
 * <li>Port par défaut : 8081</li>
 * <li>Profil Docker disponible pour le déploiement conteneurisé</li>
 * <li>Circuit Breaker configuré pour les appels au Pricing Service</li>
 * </ul>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 * @since 2026-01-01
 */
@SpringBootApplication
public class BookServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookServiceApplication.class, args);
	}
}
