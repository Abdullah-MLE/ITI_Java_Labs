



import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import static java.lang.System.out;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.maxBy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();
        Set<String>continents=countryDao.getAllContinents();
       //write your answer here
                continents.forEach(continent -> {

            System.out.print("the continent is :" + continent + " and ");

            List<Country> countries =
                countryDao.findCountriesByContinent(continent);

            List<Integer> countriesCap = countries.stream()
                .map(count -> count.getCapital())
                .filter(Objects::nonNull)
                .toList();

            List<City> countriesCapCity = countriesCap.stream()
                .map(id -> cityDao.findCityById(id))
                .filter(Objects::nonNull)
                .toList();

            City Max = countriesCapCity.stream()
                .max(Comparator.comparingInt(City::getPopulation))
                .orElse(null);

            if (Max != null) {
                System.out.println("The max capital: " + Max.getName());
            } else {
                System.out.println("No valid capital city found.");
            }
        });
    }

}