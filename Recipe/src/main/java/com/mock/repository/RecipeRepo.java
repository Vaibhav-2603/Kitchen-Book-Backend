package com.mock.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mock.entities.Recipe;

@Repository
public interface RecipeRepo extends JpaRepository<Recipe, Integer> {
	
	// use this if your field is "title"
	List<Recipe> findDistinctByTitleContainingIgnoreCase(String title);
	
}
