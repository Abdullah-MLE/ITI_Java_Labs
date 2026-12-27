

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
    //write your answer here
    Set<String>continents=countryDao.getAllContinents();
   continents.stream().forEach(
    c->{
        System.out.print("the countinent is :"+c+"and ");
     City Maxnu=countryDao.findAllCountries().stream().filter(n -> n.getContinent().equals(c)).map(m->m.getCities()
    ).filter(Objects::nonNull).flatMap(list -> list.stream()).filter(Objects::nonNull).max(Comparator.comparingInt(City::getPopulation)).orElse(null);
    if(Maxnu!=null)
    System.out.println("the max pop city  is :"+Maxnu.getName()+" ");
else 
    System.out.println("there is no city");
    } 
   );
    
    
    }

}
