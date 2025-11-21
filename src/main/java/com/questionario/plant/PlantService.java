package com.questionario.plant;

import java.util.*;

/**
 * Questão 7: CRUD de Plantas
 */
public class PlantService {
    private Map<Integer, Plant> plants = new HashMap<>();

    public static class Plant {
        public int code;
        public String description;

        public Plant(int code, String description) {
            this.code = code;
            this.description = description;
        }
    }

    public void createPlant(Plant plant) {
        if (plants.containsKey(plant.code)) {
            throw new IllegalArgumentException("Código duplicado");
        }
        if (plant.description != null && plant.description.length() > 10) {
            throw new IllegalArgumentException("Descrição muito longa");
        }
        plants.put(plant.code, plant);
    }

    public Plant readPlant(int code) {
        return plants.get(code);
    }

    public void updatePlant(Plant plant) {
        plants.put(plant.code, plant);
    }

    public void deletePlant(int code, boolean isAdmin) {
        if (!isAdmin) throw new SecurityException("Somente admin pode excluir");
        plants.remove(code);
    }
}
