

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;



public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
  //      write your answer here
 
  Set<String> contientents=countryDao.getAllContinents();

//   List <City> cities=countryDao.findCountriesByContinent(null)
Map<String,City> higestPopMap=new HashMap<>();

   
       higestPopMap=contientents.stream() .collect(Collectors.toMap((cont)->cont,
( cont)->
 countryDao.findCountriesByContinent(cont).stream()
 .filter(Objects::nonNull)
   .map(Country::getCities)
    .filter(Objects::nonNull)
    .flatMap(List::stream)
    .filter(Objects::nonNull)
   .max(Comparator.comparingInt(City::getPopulation))
 
)).entrySet().stream()  // each map eentry as a stream

.filter(entry->entry.getValue().isPresent())
.collect(Collectors.toMap(
    Map.Entry::getKey,
    entry->entry.getValue().get()
));

    


higestPopMap.forEach((cont,city)->
System.out.println(cont+" "+city)
);


   
    }

}
