package com.example.pricingservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée principal du microservice de tarification (Pricing Service).
 * 
 * <p>
 * Ce microservice fait partie d'une architecture microservices et fournit les
 * fonctionnalités suivantes :
 * </p>
 * <ul>
 * <li>Calcul et gestion des prix pour les livres</li>
 * <li>Exposition d'API REST pour la récupération des tarifs</li>
 * <li>Service léger et performant sans dépendance à une base de données</li>
 * <li>Monitoring et health checks via Spring Boot Actuator</li>
 * </ul>
 * 
 * <p>
 * <b>Technologies utilisées :</b>
 * </p>
 * <ul>
 * <li>Spring Boot 3.3.0</li>
 * <li>Spring Web pour les API REST</li>
 * <li>Spring Boot Actuator pour le monitoring</li>
 * </ul>
 * 
 * <p>
 * <b>Configuration :</b>
 * </p>
 * <ul>
 * <li>Port par défaut : 8082</li>
 * <li>Service stateless sans persistance</li>
 * <li>Déploiement via Docker Compose</li>
 * </ul>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 * @since 2026-01-01
 */
@SpringBootApplication
public class PricingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PricingServiceApplication.class, args);
	}
}
