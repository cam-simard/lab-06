package com.example.listycity;

/**
 * This class defines a City.
 */
public class City implements Comparable {
    private String city;
    private String province;

    /**
     * Constructor for City.
     * @param city name of city
     * @param province name of province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets name of city.
     * @return city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Gets name of city's province.
     * @return province name of city
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares two cities.
     * @param o the object to be compared.
     * @return int indicating
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }
}
