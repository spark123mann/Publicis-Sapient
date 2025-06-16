package com.hendisantika.springboot.swagger.resonse;

import com.hendisantika.springboot.swagger.model.Recipe;
import lombok.Data;

import java.util.List;

@Data
public class RecipeListResponse {
    private List<Recipe> recipes;
}
