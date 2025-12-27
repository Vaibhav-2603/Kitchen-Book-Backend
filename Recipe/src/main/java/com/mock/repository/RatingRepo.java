package com.mock.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mock.entities.Rating;
@Repository
public interface RatingRepo extends JpaRepository<Rating, Integer> {

	@Modifying
	@Query("DELETE FROM Rating r WHERE r.recipe.id = :recipeId")
	void deleteByRecipeId(@Param("recipeId") Integer recipeId);



}
