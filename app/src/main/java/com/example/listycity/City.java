package com.example.listycity;

/**
 * Represents a city with a name and a province.
 * Implements Comparable so City objects can be sorted by city name.
 */
public class City implements Comparable<City> {
    /** The city name. */
    private String city;
    /** The province name. */
    private String province;

    /**
     * Constructs a City.
     * @param city city name
     * @param province province name
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * @return the city name
     */
    public String getCityName() { return this.city; }

    /**
     * @return the province name
     */
    public String getProvinceName() { return this.province; }

    /**
     * Compare cities by their city names lexicographically.
     * @param other another City
     * @return negative/zero/positive according to String.compareTo
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }
}
