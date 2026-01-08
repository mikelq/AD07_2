package com.example.campings.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.campings.domain.Campings;

public interface CampingsRepository extends MongoRepository<Campings, String> {

	//Devolvera la lista de nombres de campings
	List<Campings> findAll();
	
	//Devuelve los campings de la provincia que escribamos.
	List<Campings> findByTerritory(String territory);
	
	//busca los campings que tengan o no restaurante, En el controller pasamos 1 para obtener los que tengan y 0 para los que no.
	List<Campings> findByRestaurant(String numero);
	
	//cuenta cuantos campings hay por provincia
	long countByTerritory(String territory);
}

