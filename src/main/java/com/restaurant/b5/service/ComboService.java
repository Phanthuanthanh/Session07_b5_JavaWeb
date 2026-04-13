package com.restaurant.b5.service;

import com.restaurant.b5.model.Combo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ComboService {
    private static final List<Combo> COMBO_STORE = Collections.synchronizedList(new ArrayList<>());

    public void addCombo(Combo combo) {
        COMBO_STORE.add(combo);
    }

    public List<Combo> findAll() {
        synchronized (COMBO_STORE) {
            return new ArrayList<>(COMBO_STORE);
        }
    }
}

