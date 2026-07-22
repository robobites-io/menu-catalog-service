package io.robobites.catalog.api;

import io.robobites.catalog.domain.PricingRule;
import io.robobites.catalog.service.PricingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pricing")
public class PricingController {
    private final PricingService pricingService;

    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @PostMapping("/rules/import")
    public PricingRule importRule(@RequestBody String payload) throws Exception {
        return pricingService.loadRule(payload);
    }
}
