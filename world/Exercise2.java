package world;

import java.util.*;
public class Exercise2 {
    public static void main(String[] args) {

        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao =  InMemoryWorldDao.getInstance();

        List<City> cities = cityDao.findAllCities();
        Set<String> continents = countryDao.getAllContinents();

        ArrayList<City> cityContinent = new ArrayList<> ();

        continents.forEach(continent -> {
            Optional<City> biggestCity = cities.stream()
                    .filter(city -> {
                        return countryDao.findCountryByCode(city.getCountryCode())
                                .getContinent()
                                .equals(continent);
                    })
                    .max(Comparator.comparing(City::getPopulation));
            biggestCity.ifPresent(cityContinent::add);
        });
        cityContinent.forEach(System.out::println);
    }
}