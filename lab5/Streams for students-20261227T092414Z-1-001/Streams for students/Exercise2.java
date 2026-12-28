

import static java.lang.System.out;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
  //      write your answer here
         List<Country> countries=countryDao.findAllCountries();
         Map<String, List<Country>> continentswithcountry= countries.stream()
        .collect(Collectors.groupingBy(Country::getContinent));
        
 Map<String, Optional<City>> continentswithcity =
    continentswithcountry.entrySet().stream()
        .collect(Collectors.toMap(
            entry -> entry.getKey(),
            entry -> entry.getValue().stream()
                .flatMap(country -> country.getCities().stream())
                .max(Comparator.comparingInt(City::getPopulation))
        ));
        Map<String, Optional<City>> maxcontinentswithcity =continentswithcity.entrySet().stream().collect(Collectors.toMap( entry -> entry.getKey(),  entry -> entry.getValue().stream().max(Comparator.comparingInt(m->m.getPopulation()))));
        maxcontinentswithcity.entrySet().stream().forEach(e->{
        System.out.println("continent:"+e.getKey()+"max city:"+e.getValue());
        });
   

}
}
