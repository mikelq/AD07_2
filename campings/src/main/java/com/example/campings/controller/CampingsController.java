package com.example.campings.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.campings.domain.Campings;
import com.example.campings.repository.CampingsRepository;

@RestController
@RequestMapping("/campings")
public class CampingsController {

	@Autowired
	CampingsRepository campingRepository;
	
	//todos los datos de los campings
	@GetMapping({"/",""})
	public List<Campings> index() {
		
		return campingRepository.findAll();
	}
	
	//solo los nombres de los campings
	@GetMapping("/nombres")
	public List<String> getDocumentNames() {
	    return campingRepository.findAll()
	            .stream()
	            .map(Campings::getDocumentName)
	            .toList();
	}
	
	//los campings de la provincia indicada
	@GetMapping("/{territory}")
	public List<Campings> byTerritories(@PathVariable String territory) {
		
		return campingRepository.findByTerritory(territory);
	}
	
	//los campings que tienen restaurante
	@GetMapping("/restaurante")
	public List<String> byRestaurants() {
			//solamente mostramos el nombre
		return campingRepository.findByRestaurant("1").stream().map(Campings::getDocumentName).toList();
	}
	
	//numero de campings por provincia, devuelve el numero de campings en la provincia pasada por parametro
		@GetMapping("/numeroProvincia={territory}")
		public long numberByTerritory(@PathVariable String territory) {
		
			return campingRepository.countByTerritory(territory);
		}
}
