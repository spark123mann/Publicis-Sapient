package com.hendisantika.springboot.swagger.service;

import com.hendisantika.springboot.swagger.model.Recipe;
import com.hendisantika.springboot.swagger.repository.RecipeRepository;
import com.hendisantika.springboot.swagger.resonse.RecipeListResponse;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.hibernate.search.mapper.orm.Search;
import org.hibernate.search.mapper.orm.session.SearchSession;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeRepository recipeRepository;
    private final EntityManager entityManager;

    @PostConstruct
    public void fetchAndSaveRecipes() {
        String url = "https://dummyjson.com/recipes";
        RestTemplate restTemplate = new RestTemplate();
        RecipeListResponse response = restTemplate.getForObject(url, RecipeListResponse.class);
        if (response != null) {
            recipeRepository.saveAll(response.getRecipes());
        }
    }

    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    public List<Recipe> searchRecipe(String query) {
        return recipeRepository.findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCase(query, query);
    }

    public Optional<Recipe> getRecipeById(Long id) {
        return recipeRepository.findById(id);
    }

    public List<Recipe> search(String query) {
        SearchSession searchSession = Search.session(entityManager);
        return searchSession.search(Recipe.class)
                .where(f -> f.bool(b->{
                    b.should(f.wildcard().field("name").matching("*"+query.toLowerCase()+"*"));
                    b.should(f.wildcard().field("cuisine").matching("*"+query.toLowerCase()+"*"));
                        }))
                .fetchHits(20);
    }
}
