package com.hendisantika.springboot.swagger.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.FullTextField;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.Indexed;

import java.util.List;

@Entity
@Data
@Indexed
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Recipe {
    @Id
    private Long id;
    @FullTextField
    private String name;
    @FullTextField
    private String cuisine;

    @ElementCollection
    private List<String> instructions;
    @ElementCollection
    private List<String> ingredients;

}