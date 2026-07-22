package io.robobites.catalog.api;

import io.robobites.catalog.domain.MenuItem;
import io.robobites.catalog.service.MenuService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/menus")
public class MenuController {
    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping
    public List<MenuItem> search(@RequestParam String tenantId,
                                 @RequestParam(required = false) String category,
                                 @RequestParam(defaultValue = "name") String sort) {
        return menuService.search(tenantId, category, sort);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MenuItem create(@RequestHeader("X-Robobites-Tenant") String tenantId,
                           @RequestBody MenuItemRequest request) {
        return menuService.create(tenantId, request);
    }

    @PutMapping("/{id}")
    public MenuItem update(@RequestHeader("X-Robobites-Tenant") String tenantId,
                           @PathVariable Long id,
                           @RequestBody MenuItemRequest request) {
        return menuService.update(tenantId, id, request);
    }
}
