

import static java.lang.System.out;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class Exercise3 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
  //      write your answer here
         List<Country> countries=countryDao.findAllCountries();
         //
         
        //getcapital 
          Map<String,List<City>> capitalCode= new HashMap<>();
         countries.stream().forEach(e->{
            int code= e.getCapital();   
           City capital =e.getCities().stream().filter(c->c.getId()==code).findFirst().orElse(null);
           
            if (capital != null) {
        String continent = e.getContinent();

        capitalCode
            .computeIfAbsent(continent, k -> new ArrayList<>())
            .add(capital);
    }
         });
                 Map<String, Optional<City>> maxcontinentswithcapital=capitalCode.entrySet().stream().collect(Collectors.toMap( entry -> entry.getKey(),  entry -> entry.getValue().stream().max(Comparator.comparingInt(m->m.getPopulation()))));

            maxcontinentswithcapital.entrySet().stream().forEach(e->{
        System.out.println("continent:"+e.getKey()+"max capital:"+e.getValue());
        });
       
        ////
        
   

}
}
