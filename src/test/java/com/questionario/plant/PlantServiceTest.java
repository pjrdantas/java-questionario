package com.questionario.plant;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlantServiceTest {

    @Test
    void testCreateDuplicate() {
        PlantService service = new PlantService();
        PlantService.Plant p1 = new PlantService.Plant(1, "PlantaA");
        PlantService.Plant p2 = new PlantService.Plant(1, "PlantaB");
        service.createPlant(p1);
        assertThrows(IllegalArgumentException.class, () -> service.createPlant(p2));
    }

    @Test
    void testDeleteNonAdmin() {
        PlantService service = new PlantService();
        PlantService.Plant p1 = new PlantService.Plant(1, "PlantaA");
        service.createPlant(p1);
        assertThrows(SecurityException.class, () -> service.deletePlant(1, false));
    }
}
