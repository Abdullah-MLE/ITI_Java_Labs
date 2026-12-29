package world;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Exercise1 {

    public static void main(String[] args) {
        CountryDao countryDao= InMemoryWorldDao.getInstance();
        List<City> highestCityPopulationOfCountry = countryDao.findAllCountries()
                .stream()
                .map(c-> c.getCities()
                        .stream()
                        .max(Comparator.comparing(City::getPopulation))
                )
                .filter(Optional::isPresent)
                .map(Optional::get)
//                .sorted(Comparator.comparing(City::getName))
                .toList();

        highestCityPopulationOfCountry.forEach(System.out::println);
    }
}
