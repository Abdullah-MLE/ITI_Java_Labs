

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        Set<String> continents = countryDao.getAllContinents();
  //      write your answer here
        continents.forEach(con-> {
           Optional <City> maxCity= countryDao.findAllCountries().stream().filter(c->c.getContinent().equals(con)).flatMap(
            country-> country.getCities().stream()).max(Comparator.comparingInt(City::getPopulation));
            
       maxCity.ifPresent(city->
        System.out.println(con+": " +city.getName() + " its population is: "+ city.getPopulation()));
        });
// make a map that has group by continet with its countries and then use it

    }

}
