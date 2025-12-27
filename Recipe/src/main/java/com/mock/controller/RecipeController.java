package com.mock.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.transaction.annotation.Transactional;

import com.mock.entities.Rating;
import com.mock.entities.Recipe;
import com.mock.exception.RecipeException;
import com.mock.exception.UserException;
import com.mock.repository.RecipeRepo;
import com.mock.service.RecipeService;
import jakarta.validation.Valid;

// Define a RESTful controller for handling Recipe-related operations
@RestController
@CrossOrigin(origins = "http://localhost:3000") // Allow frontend origin
@RequestMapping("/recipe")
public class RecipeController {

	// Autowire RecipeService for dependency injection
	@Autowired
	public RecipeService recipeService;
	
	@Autowired
	private RecipeRepo recipeRepo;
	  
	public RecipeController(RecipeRepo recipeRepo) {
        this.recipeRepo = recipeRepo;
	}

	// Define endpoint for adding a new recipe
	 @PostMapping("/{uuid}")
	ResponseEntity<Recipe> addRecipe(@Valid @RequestBody Recipe recipe, @PathVariable String uuid) throws UserException, RecipeException {
		// Return a response with the created recipe and status ACCEPTED
		return new ResponseEntity<>(recipeService.createRecipe(recipe, uuid), HttpStatus.ACCEPTED);
	}

	// Define endpoint for retrieving a recipe by its ID
	// RecipeController.java

	 @GetMapping("/searchByName/{name}")
	 public ResponseEntity<List<Recipe>> searchRecipeByName(@PathVariable String name) throws RecipeException {
	     List<Recipe> recipes = recipeService.getRecipeByName(name);
	     return new ResponseEntity<>(recipes, HttpStatus.OK);
	 }
	 
	 @GetMapping("/get/{id}")
	    public ResponseEntity<Recipe> getRecipeById(@PathVariable Integer id) {
	        Optional<Recipe> recipe = recipeRepo.findById(id);
	        if(recipe.isPresent()) {
	            return ResponseEntity.ok(recipe.get());
	        } else {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
	        }
	    }
	 	 
	// Define endpoint for retrieving all recipes
	@GetMapping("/getall")
	ResponseEntity<List<Recipe>> getAllRecipe() throws RecipeException {
		// Return a response with the list of all recipes and status FOUND
		return new ResponseEntity<>(recipeService.getAllRecipe(), HttpStatus.FOUND);
	}

	// Define endpoint for updating a recipe
	@PatchMapping("/{uuid}")
	ResponseEntity<Recipe> updateRecipe(@Valid @RequestBody Recipe recipe, @PathVariable String uuid) throws UserException, RecipeException {
		// Return a response with the updated recipe and status OK
		return new ResponseEntity<>(recipeService.updateRecipe(recipe, uuid), HttpStatus.OK);
	}

	// Define endpoint for deleting a recipe
	@DeleteMapping("/{uuid}")
	ResponseEntity<String> deleteRecipe(@Valid @RequestBody String recipeId, @PathVariable String uuid) throws UserException, RecipeException {
		// Return a response with the deleted recipe and status ACCEPTED
		
		return new ResponseEntity<>(recipeService.deleteRecipe(Integer.parseInt(recipeId), uuid), HttpStatus.ACCEPTED);
	}
	
	// RecipeController.java me:
	@Transactional
	@DeleteMapping("/deleteByName/{title}")
	public ResponseEntity<String> deleteByTitle(@PathVariable String title) throws RecipeException {
	    return new ResponseEntity<>(recipeService.deleteByTitle(title), HttpStatus.OK);
	}


	// Define endpoint for bookmarking a recipe
	@PostMapping("/{uuid}/{recid}")
	ResponseEntity<Recipe> bookRecipe(@PathVariable String uuid, @PathVariable int recid) throws UserException, RecipeException {
		// Return a response with the bookmarked recipe and status ACCEPTED
		return new ResponseEntity<>(recipeService.bookMarkRecipe(uuid, recid), HttpStatus.ACCEPTED);
	}

	// Define endpoint for rating a recipe
	@PutMapping("/{recid}/{rate}")
	ResponseEntity<Rating> rateRecipe(@PathVariable int recid, @PathVariable int rate) throws UserException, RecipeException {
		// Return a response with the rating and status ACCEPTED
		return new ResponseEntity<>(recipeService.rateRecipe(recid, rate), HttpStatus.ACCEPTED);
	}
	
	
}