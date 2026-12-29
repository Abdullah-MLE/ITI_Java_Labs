

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;




public class Exercise1 {

   public static void main(String[] args) {
      CountryDao countryDao= InMemoryWorldDao.getInstance();
      //write your answer here
      // countryDao.findAllCountries().forEach(c-> {
      //    Optional <City> maxCity=c.getCities().stream().max(Comparator.comparingInt(City::getPopulation));
      // maxCity.ifPresent(city->  System.out.println(c.getName()+":"+ city.getName() +"has the highest population of "+ city.getPopulation()));
 // use map to make the code reusable in other files, think of how to make the code good for large projects       

      // });
List<String> results=countryDao.findAllCountries().stream().map(country -> {
    Optional<City> maxcity = country.getCities().stream()
        .max(Comparator.comparingInt(City::getPopulation));

    return maxcity.map(city ->
        country.getName() + ": " + city.getName()
        + " has the highest population of " + city.getPopulation()
    );
}).filter(Optional::isPresent).map(Optional::get).toList();

results.forEach(System.out::println);
   
   
   }}