package com.lam.controladores;

import java.util.HashMap;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ControladorRecetas {

	private static String[] listaRecetas = { "Pizza", "Espagueti", "Lasaña" };
	private static HashMap<String, String[]> recetasConIngredientes = new HashMap<String, String[]>();

	// Constructor que llena el HashMap
	public ControladorRecetas() {
		String[] pizza = { "Pan", "Salsa de tomate", "Queso", "Pepperoni" };
		recetasConIngredientes.put("Pizza", pizza);

		String[] espagueti = { "Pasta", "Salsa de tomate", "Carne molida", "Queso parmesano" };
		recetasConIngredientes.put("Espagueti", espagueti);

		String[] lasaña = { "Pasta", "Salsa de tomate", "Queso", "Albahaca", "Espinaca", "Champiñones" };
		recetasConIngredientes.put("Lasaña", lasaña);
	}

	// 3. Listar las recetas
	@GetMapping("/recetas")
	public String obtenerTodasLasRecetas(Model modelo) {
		modelo.addAttribute("listaRecetas", listaRecetas);
		return "recetas";
	}

	// 4.Detalle de una receta por su nombre
	@GetMapping("/recetas/{nombre}")
	public String obtenerRecetaPorNombre(@PathVariable("nombre") String nombre, Model modelo) {

		// Buscamos si el Hashmap contiene los ingredientes de esa receta
		String[] ingredientes = recetasConIngredientes.get(nombre);
		// Pasamos el nombre intentado a la vista
		modelo.addAttribute("nombreReceta", nombre);
		// Pasamos los ingredientes (si no existe, enviara un 'null')
		modelo.addAttribute("ingredientes", ingredientes);
		return "detalleReceta"; // busca detalleReceta.jsp
	}
}
