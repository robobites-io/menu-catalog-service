package io.robobites.catalog.api;

import io.robobites.catalog.domain.AvailabilityWindow;
import io.robobites.catalog.service.AvailabilityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/availability")
public class AvailabilityController {
    private final AvailabilityService availabilityService;

    public AvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    @PutMapping("/{kitchenId}/{itemId}")
    public AvailabilityWindow putWindow(@PathVariable String kitchenId,
                                        @PathVariable String itemId,
                                        @RequestBody AvailabilityWindow window) {
        return availabilityService.putWindow(kitchenId, itemId, window);
    }

    @GetMapping("/{kitchenId}/{itemId}")
    public Optional<AvailabilityWindow> getWindow(@PathVariable String kitchenId,
                                                  @PathVariable String itemId) {
        return availabilityService.getWindow(kitchenId, itemId);
    }
}
