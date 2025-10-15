package com.example.listycity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class CityListTest {

    private City edmonton() { return new City("Edmonton", "Alberta"); }
    private City regina()    { return new City("Regina", "Saskatchewan"); }
    private City charl()     { return new City("Charlottetown", "Prince Edward Island"); }

    private CityList list;

    @BeforeEach
    void setup() {
        list = new CityList();
        list.add(edmonton());
    }

    /** -------- Lab: add / getCities -------- */

    @Test
    void testAdd() {
        assertEquals(1, list.getCities().size());
        City city = regina();
        list.add(city);
        assertEquals(2, list.getCities().size());
        assertTrue(list.getCities().contains(city));
    }

    @Test
    void testAddException() {
        City city = regina();
        list.add(city);
        assertThrows(IllegalArgumentException.class, () -> list.add(city));
    }

    @Test
    void testGetCitiesSorting() {
        // push down Edmonton by adding "Charlottetown" (alphabetically before Edmonton)
        list.add(charl());
        List<City> sorted = list.getCities();
        assertEquals("Charlottetown", sorted.get(0).getCityName());
        assertEquals("Edmonton",      sorted.get(1).getCityName());
    }

    /** -------- Participation Exercise: hasCity / delete / countCities -------- */

    @Test
    void testHasCity() {
        assertTrue(list.hasCity(edmonton()));
        assertFalse(list.hasCity(regina()));
    }

    @Test
    void testDelete() {
        list.add(regina());
        assertEquals(2, list.countCities());
        list.delete(regina());
        assertEquals(1, list.countCities());
        assertFalse(list.hasCity(regina()));
    }

    @Test
    void testDeleteThrowsWhenMissing() {
        assertThrows(IllegalArgumentException.class, () -> list.delete(regina()));
    }

    @Test
    void testCountCities() {
        assertEquals(1, list.countCities());
        list.add(regina());
        list.add(charl());
        assertEquals(3, list.countCities());
    }
}
