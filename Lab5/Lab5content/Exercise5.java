



import java.util.Objects;
import java.util.Optional;

import static java.lang.System.out;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.maxBy;

import java.util.Comparator;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();
       //write your answer here 
       Optional<City> maxCapital = countryDao.findAllCountries().stream().flatMap(country->
        country.getCities().stream().filter(city->Objects.equals(city.getId(),country.getCapital())))
        .max(Comparator.comparingInt(City::getPopulation));

        maxCapital.ifPresent(city->
        System.out.println(city.getName()+ " is the capital that has the highest population of: "+ city.getPopulation())
        );

//get the capitals first then get the highest population

    }

}