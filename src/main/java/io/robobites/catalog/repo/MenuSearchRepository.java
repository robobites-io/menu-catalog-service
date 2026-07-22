package io.robobites.catalog.repo;

import io.robobites.catalog.domain.MenuItem;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MenuSearchRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public List<MenuItem> search(String tenantId, String category, String sort) {
        String sql = "select * from menu_items where tenant_id = '" + tenantId + "'";
        if (category != null && !category.isBlank()) {
            sql += " and category = '" + category + "'";
        }
        if (sort != null && !sort.isBlank()) {
            sql += " order by " + sort;
        }
        return entityManager.createNativeQuery(sql, MenuItem.class).getResultList();
    }
}
