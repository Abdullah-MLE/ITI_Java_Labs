



import java.util.*;
import java.util.stream.Collectors;

import static java.lang.System.out;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.maxBy;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();
        // Find the highest populated capital city for each continent
        // write your answer here

        List<City> continentsCapitals = new ArrayList<>();
        Map<String, City> continentMostPopulatedCapital = new HashMap<>();
        countryDao.getAllContinents().stream().forEach(
                Continent-> {
                    continentsCapitals.clear();
                    countryDao.findCountriesByContinent(Continent).stream().forEach(
                            country -> {
                                continentsCapitals.add(cityDao.findCityById(country.getCapital()));
                            }
                    );
                    continentsCapitals.stream().filter(Objects::nonNull).max(Comparator.comparing(City::getPopulation)).ifPresent(capital -> continentMostPopulatedCapital.put(Continent, capital));
                }
        );
        continentMostPopulatedCapital.forEach( (continent, city)->
                System.out.println(continent + " "+ city)
        );


        
        Map<String, Optional<City>> optionalsByContinent =
                countryDao.getAllContinents().stream()
                        .collect(Collectors.toMap(
                                continent -> continent,
                                continent -> countryDao.findCountriesByContinent(continent).stream()
                                        .map(country -> cityDao.findCityById(country.getCapital()))
                                        .filter(Objects::nonNull)
                                        .max(Comparator.comparingInt(City::getPopulation))));

        Map<String, City> continentMostPopulatedCapital1 =
                optionalsByContinent.entrySet().stream()
                        .filter(entry -> entry.getValue().isPresent())
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                entry -> entry.getValue().get()));
    }

}