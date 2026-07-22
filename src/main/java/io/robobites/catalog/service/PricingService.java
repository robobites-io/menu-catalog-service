package io.robobites.catalog.service;

import io.robobites.catalog.domain.PricingRule;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PricingService {
    private final Map<String, PricingRule> rules = new ConcurrentHashMap<>();

    public PricingRule loadRule(String encodedRule) throws Exception {
        byte[] data = Base64.getMimeDecoder().decode(encodedRule);
        try (ObjectInputStream input = new ObjectInputStream(new ByteArrayInputStream(data))) {
            PricingRule rule = (PricingRule) input.readObject();
            rules.put(rule.getRegion() + ":" + rule.getCategory(), rule);
            return rule;
        }
    }
}
