package com.hendisantika.springboot.swagger.service;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.hibernate.search.mapper.orm.Search;
import jakarta.persistence.EntityManager;

@Service
@RequiredArgsConstructor
public class RecipeIndexService {
    private final EntityManager entityManager;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void reIndex() {
        try {
            Search.session(entityManager).massIndexer().startAndWait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
