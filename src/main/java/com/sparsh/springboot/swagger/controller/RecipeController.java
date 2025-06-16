package com.sparsh.springboot.swagger.controller;

import com.sparsh.springboot.swagger.model.Recipe;
import com.sparsh.springboot.swagger.service.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recipes")
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService recipeService;

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeService.getAllRecipes();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Recipe>> searchRecipes(@RequestParam("query") String query) {
        return ResponseEntity.ok(recipeService.searchRecipe(query));
    }

    @GetMapping("/searchByCuisineName")
    public ResponseEntity<List<Recipe>> search(@RequestParam("query") String query) {
        return ResponseEntity.ok(recipeService.search(query));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recipe> getRecipeById(@PathVariable Long id) {
        return recipeService.getRecipeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
