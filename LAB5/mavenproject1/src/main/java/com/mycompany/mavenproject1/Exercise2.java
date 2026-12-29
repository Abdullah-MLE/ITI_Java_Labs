package com.mycompany.mavenproject1;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;

public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();
        Set<String> continents = countryDao.getAllContinents();
        List<City> cities = cityDao.findAllCities();
        
        List<City> biggestCities = new ArrayList<>();
        continents.forEach((con)->{
            Optional<City> biggestCity = cities.stream()
                    .filter((city)->{
                    return countryDao.findCountryByCode(city.getCountryCode())
                            .getContinent()
                            .equals(con);
                    })
                    .max(Comparator.comparing((City::getPopulation)));
            
            biggestCity.ifPresent(biggestCities::add);

            });
        biggestCities.forEach(System.out::println);
}
}
