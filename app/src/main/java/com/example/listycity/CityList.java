package com.example.listycity;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * This is a class that keeps a list of city objects
 */

public class CityList {
    private List<City> cities = new ArrayList<>();
    /**
     * This adds a city to the list if the city does not exist
     * @param city
     *  This is a candidate city to add
     * @throws IllegalArgumentException if the city is already in cities
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }
    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This returns a boolean if a city exists in the array
     * @param city city to check
     * @return
     * Return true if the city is int he list, false otherwise
     */
    public boolean hasCity(City city) {
        for (City cityToCompare: cities) {
            if (cityToCompare.equals(city)) {
                return true;
            }
        }
        return false;
    }

    /**
     * This removes a city from the city list
     * @param city city to delete
     */
    public void delete(City city) {
        for (City cityToCompare: cities) {
            if (cityToCompare.equals(city)) {
                cities.remove(city);
                return;
            }
        }
        throw new NoSuchElementException("No element found");
    }

    /**
     * Counts how many cities are in a CityList
     * @return amount of cities in a CityList
     */
    public int countCities() {
        return cities.size();
    }
}
