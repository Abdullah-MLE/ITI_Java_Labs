

import java.net.StandardSocketOptions;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;




public class Exercise1 {

   public static void main(String[] args) {
      CountryDao countryDao = InMemoryWorldDao.getInstance();
      var xyz = countryDao.findAllCountries()
              .stream()
              .flatMap(country -> country.getCities().stream())
              .collect(Collectors.groupingBy(
                      City::getCountryCode,
                      Collectors.maxBy(Comparator.comparing(City::getPopulation))
              ));
      System.out.println(xyz);


   }}




//max capital city of each content 