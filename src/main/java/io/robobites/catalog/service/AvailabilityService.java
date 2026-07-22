package io.robobites.catalog.service;

import io.robobites.catalog.domain.AvailabilityWindow;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AvailabilityService {
    private final Map<String, AvailabilityWindow> windows = new ConcurrentHashMap<>();

    public AvailabilityWindow putWindow(String kitchenId, String itemId, AvailabilityWindow window) {
        if (window.getDays() == null || window.getDays().isEmpty()) {
            throw new IllegalArgumentException("At least one service day is required");
        }
        LocalTime start = window.getStartTime();
        LocalTime end = window.getEndTime();
        if (start == null || end == null || !start.isBefore(end)) {
            throw new IllegalArgumentException("Availability times must be ordered");
        }
        windows.put(key(kitchenId, itemId), window);
        return window;
    }

    public Optional<AvailabilityWindow> getWindow(String kitchenId, String itemId) {
        return Optional.ofNullable(windows.get(key(kitchenId, itemId)));
    }

    private String key(String kitchenId, String itemId) {
        return kitchenId + ":" + itemId;
    }
}
