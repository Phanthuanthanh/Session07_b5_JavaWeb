package com.restaurant.b5.service;

import com.restaurant.b5.model.Combo;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ComboServiceTest {

    @Test
    void addComboStoresDataInStaticList() {
        ComboService comboService = new ComboService();
        Combo combo = new Combo("Combo Test", List.of("Ga ran", "Burger bo"), "banner.png");

        comboService.addCombo(combo);

        boolean exists = comboService.findAll().stream()
                .anyMatch(c -> "Combo Test".equals(c.getName()) && c.getItemList().size() >= 2);

        assertTrue(exists);
    }
}

