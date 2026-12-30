package pack;


import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static java.util.Comparator.comparing;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();
        //write your answer here
        // Find the highest populated capital city

        List<Country>  allCountries = countryDao.findAllCountries();

        Optional<City> highestCapital;

        highestCapital = allCountries.stream().map(country -> cityDao.findCityById(country.getCapital())).filter(c -> c != null).max(Comparator.comparingInt(City::getPopulation));

        highestCapital.ifPresent(c -> System.out.println(c.getName()));

    }

}