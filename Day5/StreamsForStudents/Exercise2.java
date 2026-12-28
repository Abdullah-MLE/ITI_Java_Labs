
import static java.util.stream.Collectors.maxBy;
import static java.util.stream.Collectors.toList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();

        //      write your answer here
        List<Country>countries=countryDao.findAllCountries();
        // Map<String, City> maxCities = new HashMap<>();
        // countries.stream()
        // .map(Country::getContinent)
        // .distinct()
        // .forEach(c->{
        //     Optional<City> maxCity=countries.stream() //optional bcs if city not found
        //     .filter(c2->c2.getContinent().equals(c))
        //     .flatMap(c3 -> c3.getCities().stream())
        //     .max(Comparator.comparingInt(City::getPopulation));
        //     maxCity.ifPresent(city -> maxCities.put(c,city));//ifPresent if there is city add it 
        // });
        // maxCities.forEach((count,cit)->{
        //     System.out.println(count+"---->"+cit.getName());
        // });
        Map<String,Optional<City>> grp=countries.stream()
        .collect(Collectors.groupingBy(
            Country::getContinent,
            Collectors.flatMapping(c->c.getCities().stream(),
            Collectors.maxBy(Comparator.comparingInt(City::getPopulation)))
        ));
        grp.forEach((co,cit)->
            cit.ifPresent(c->System.out.println(co+"---->"+c.getName()))
        );
    }

}
