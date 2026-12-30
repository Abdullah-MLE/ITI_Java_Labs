package pack;


import java.util.*;
import java.util.stream.Collectors;

public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        // write your answer here
        // Find the most populated city of each continent

        Map<String, Optional<City>> continentHighestCity = new HashMap<>(); // answer to be filled
        Set<String> allContinents =  countryDao.getAllContinents();

        continentHighestCity = allContinents.stream().collect(
                Collectors.toMap(
                        continentName -> continentName,
                        continentName ->  countryDao.findCountriesByContinent(continentName).stream().flatMap(country -> country.getCities().stream()).max(Comparator.comparingInt(City::getPopulation))
                )
        );

        continentHighestCity.forEach((continent , city) ->
                {
                    System.out.print("Continent : " + continent);
                    System.out.println(" | City : " + city.map(City::getName).orElse("Continent has no cities")); // convert optional city to optional string and give it a string fallback
                    //city.ifPresent( c -> System.out.println(" | City : " +  c.getName()));
                }
        );



    }

}
