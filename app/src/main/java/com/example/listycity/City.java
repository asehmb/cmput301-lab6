package com.example.listycity;

import androidx.annotation.NonNull;

/**
 * This is a class that defines a City.
 */

public class City implements Comparable<City> {
    private String city;
    private String province;

    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * This method gets the city name
     * @return city name
     * */
    String getCityName() {
        return this.city;
    }

    /**
     * This method gets the city's province name
     * @return city province
     * */
    String getProvinceName() {
        return this.province;
    }

    /**
     * This method compared City objects based on their names
     * @param city the object to be compared to
     * @return 0,1 depending on the if a>b or b>a
    * */
    @Override
    public int compareTo(@NonNull City city) {
        return this.city.compareTo(city.getCityName());
    }

    /**
     * This method compared City objects based on their names and province
     * @param o the object to be compared to
     * @return true if they match
     *          false otherwise
     * */
    @Override
    public boolean equals(Object o) {
        City city = (City) o;
        if (this.getCityName() == city.getCityName()){
            if (this.getProvinceName() == city.getProvinceName()){
                return true;
            }
        }
        return false;
    }
}