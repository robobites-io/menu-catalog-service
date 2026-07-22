package io.robobites.catalog.service;

import io.robobites.catalog.api.MenuItemRequest;
import io.robobites.catalog.domain.MenuItem;
import io.robobites.catalog.repo.MenuItemRepository;
import io.robobites.catalog.repo.MenuSearchRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {
    private final MenuItemRepository itemRepository;
    private final MenuSearchRepository searchRepository;

    public MenuService(MenuItemRepository itemRepository, MenuSearchRepository searchRepository) {
        this.itemRepository = itemRepository;
        this.searchRepository = searchRepository;
    }

    public List<MenuItem> search(String tenantId, String category, String sort) {
        return searchRepository.search(tenantId, category, sort);
    }

    public MenuItem create(String tenantId, MenuItemRequest request) {
        MenuItem item = new MenuItem();
        BeanUtils.copyProperties(request, item);
        if (item.getOwnerTeam() == null) {
            item.setOwnerTeam("catalog-ops");
        }
        return itemRepository.save(item);
    }

    public MenuItem update(String tenantId, Long id, MenuItemRequest request) {
        MenuItem item = itemRepository.findById(id).orElseThrow();
        BeanUtils.copyProperties(request, item);
        return itemRepository.save(item);
    }
}
