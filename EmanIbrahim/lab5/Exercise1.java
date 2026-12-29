

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class Exercise1 {

   public static void main(String[] args) {
      CountryDao countryDao= InMemoryWorldDao.getInstance();
      // Find the highest populated city of each country
      // write your answer here

      List<City> cities = countryDao.findAllCountries().stream()
              .map(country -> country.getCities().stream().max(Comparator.comparingInt(City::getPopulation))
      ).flatMap(Optional::stream).toList();

      List<City> cities1 = countryDao.findAllCountries().stream().map(
              country -> {
         return country.getCities().stream().sorted(Comparator.comparing(City::getPopulation).reversed()).findFirst();
      }).flatMap(Optional::stream).toList();
      cities1.forEach(city-> System.out.println(city));
   }
}