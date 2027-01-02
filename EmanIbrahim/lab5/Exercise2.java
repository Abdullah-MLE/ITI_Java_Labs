

import java.util.*;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        // Find the most populated city of each continent
        // write your answer here

        List<City> continentsCities = new ArrayList<>();
        Map<String, City> continentMostPopulatedCities = new HashMap<>();
        countryDao.getAllContinents().stream().forEach(
                Continent-> {
                    continentsCities.clear();
                    countryDao.findCountriesByContinent(Continent).stream().forEach(
                            country -> continentsCities.addAll(country.getCities())
                    );
                    continentsCities.stream().sorted(Comparator.comparing(City::getPopulation).reversed()).findFirst()
                                                                                                          .ifPresent(city -> continentMostPopulatedCities.put(Continent, city));
                }
        );
        continentMostPopulatedCities.forEach( (continent, city)->
                System.out.println(continent + " "+ city)
        );

        Map<String, Optional<City>> continentMostPopulatedCities1 = countryDao.getAllContinents().stream()
                .collect(Collectors.toMap(
                        continent-> continent,
                        continent-> countryDao.findCountriesByContinent(continent).stream()
                                .flatMap(country -> country.getCities().stream()).max(Comparator.comparing(City::getPopulation))
                ));
    }
}
