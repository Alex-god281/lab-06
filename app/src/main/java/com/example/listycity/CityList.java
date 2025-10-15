package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps track of a list of city objects.
 */
public class CityList {
    /** The backing list storing city objects */
    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city if it does not already exist.
     * @param city a candidate city to add
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City already exists");
        }
        cities.add(city);
    }

    /**
     * Returns a sorted list of cities (by city name).
     * @return the sorted list view (sorting is in-place on the backing list)
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks whether a city exists in the list.
     * @param city the city to check
     * @return true if present, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes the given city from the list if present.
     * @param city the city to remove
     * @throws IllegalArgumentException if the city does not exist
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not in list");
        }
        cities.remove(city);
    }

    /**
     * @return how many cities are currently stored
     */
    public int countCities() {
        return cities.size();
    }
}

