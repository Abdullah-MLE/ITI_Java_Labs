package world;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Exercise3 {
    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();

        List<City> mostPopulatedCapitalCity = countryDao.findAllCountries()
                .stream()
                .map(Country::getCapital)
                .map(cityDao::findCityById)
                .filter(Objects::nonNull)
                .max(Comparator.comparing(City::getPopulation))
                .stream()
                .toList();

        mostPopulatedCapitalCity.forEach(System.out::println);
    }

}
