package com.sparsh.springboot.swagger.resonse;

import com.sparsh.springboot.swagger.model.Recipe;
import lombok.Data;

import java.util.List;

@Data
public class RecipeListResponse {
    private List<Recipe> recipes;
}
