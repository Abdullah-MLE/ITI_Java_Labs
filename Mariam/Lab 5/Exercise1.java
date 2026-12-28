

import static java.util.stream.Collectors.toList;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;




public class Exercise1 {

   public static void main(String[] args) {
      CountryDao countryDao= InMemoryWorldDao.getInstance();
      //write your answer here
      List<Country> countries=countryDao.findAllCountries();
      List <City> cities=countries.stream()
      .map((country)->country.getCities().stream()
      .max(Comparator.comparing(City::getPopulation)))
       .filter(Optional::isPresent)
       .map(Optional::get)
      .collect(toList());

      for (City city : cities) {
         System.out.println(city);
      }
   }

}