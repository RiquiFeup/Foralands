package com.foralands.model.game.items.factory;

import com.foralands.model.game.items.Axe;
import com.foralands.model.game.items.Equipment;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import com.foralands.model.game.items.Sword;
import com.foralands.model.game.items.Tool;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EquipmentGeneratorTest {

    @Test
    public void testGenerateAxe() {
        Axe prototype = new Axe("Wood Axe", 10);
        List<Resource> recipe = Collections.emptyList();
        EquipmentGenerator generator = new EquipmentGenerator(prototype, recipe);

        Item item = generator.generate();

        assertTrue(item instanceof Axe);
        assertEquals("Wood Axe", ((Axe) item).getName());
        assertEquals(10, ((Axe) item).getDamage());
        assertNotSame(prototype, item); 
    }

    @Test
    public void testGenerateSword() {
        Sword prototype = new Sword("Stone Sword", 15);
        List<Resource> recipe = Collections.emptyList();
        EquipmentGenerator generator = new EquipmentGenerator(prototype, recipe);

        Item item = generator.generate();

        assertTrue(item instanceof Sword);
        assertEquals("Stone Sword", ((Sword) item).getName());
        assertEquals(15, ((Sword) item).getDamage());
        assertNotSame(prototype, item);
    }

    @Test
    public void testGenerateUnknownToolReturnsNull() {
        
        Tool unknownTool = new Tool("Unknown", 5) {
            
        };
        List<Resource> recipe = Collections.emptyList();
        EquipmentGenerator generator = new EquipmentGenerator(unknownTool, recipe);

        Item item = generator.generate();

        assertNull(item);
    }

    @Test
    public void testGenerateNonToolEquipmentReturnsNull() {
        
        Equipment equipment = new Equipment("Helmet") {
        };
        List<Resource> recipe = Collections.emptyList();
        EquipmentGenerator generator = new EquipmentGenerator(equipment, recipe);

        Item item = generator.generate();

        assertNull(item);
    }

    @Test
    public void testGetRecipe() {
        Axe prototype = new Axe("Axe", 10);
        List<Resource> recipe = List.of(new Resource("Wood", 5));
        EquipmentGenerator generator = new EquipmentGenerator(prototype, recipe);

        assertEquals(recipe, generator.getRecipe());
    }

    @Test
    public void testGetName() {
        Axe prototype = new Axe("My Axe", 10);
        List<Resource> recipe = Collections.emptyList();
        EquipmentGenerator generator = new EquipmentGenerator(prototype, recipe);

        assertEquals("My Axe", generator.getName());
    }
}
