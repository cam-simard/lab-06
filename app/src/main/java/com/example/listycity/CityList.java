package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Keeps tracks of a list of cities.
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list.
     * If the city is already in the list then throws an exception.
     * @param city object to add to list
     * @throws IllegalArgumentException if the city is already in the list
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Returns a sorted list of cities.
     * @return list of cities sorted alphabetically by city name
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks if a city is in the list.
     * @param city to check in the list
     * @return true if the city is in the list, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Check if a city is present in the list.
     * If present then remove it from the list.
     * If not not present then throws an exception
     * @param city to delete from the list
     * @throws IllegalArgumentException if the city is not in the list
     */
    public void delete(City city) {
        if(cities.contains(city)) {
            cities.remove(city);
        }
        else {
            throw new IllegalArgumentException("Illegal argument in delete command");
        }
    }

    /**
     * Returns the number of cities in the list.
     * @return number of cities in the list
     */
    public int countCities() {
        return cities.size();
    }
}
