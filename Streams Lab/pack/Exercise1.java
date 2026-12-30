package pack;

import java.util.*;
import java.util.stream.Collectors;

public class Exercise1 {

   public static void main(String[] args) {
      CountryDao countryDao= InMemoryWorldDao.getInstance();
      //write your answer here
      // Find the highest populated city of each country
      Map<Country, Optional<City>> countryHighestCity = new HashMap<>(); // answer to be filled

      List<Country>  allCountries = countryDao.findAllCountries();

      countryHighestCity = allCountries.stream().collect(
              Collectors.toMap(
                  country -> country,
                  country -> country.getCities().stream().max(Comparator.comparingInt(City::getPopulation))
              )
      );

      countryHighestCity.forEach((country , city) ->
              {
                 System.out.print("Country : " + country.getName());
                 System.out.println(" | City : " + city.map(City::getName).orElse("Country has no cities")); // convert optional city to optional string and give it a string fallback
                 //city.ifPresent( c -> System.out.println(" | City : " +  c.getName()));
              }
      );


   }

}