

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;




public class Exercise1 {

   public static void main(String[] args) {
      CountryDao countryDao= InMemoryWorldDao.getInstance();
      //write your answer here
      List<Country> countries=countryDao.findAllCountries();
      countries.stream().parallel().forEach(c->{
        List<City> city= c.getCities();
        
        Optional<City> maxcity=city.stream().parallel().max(Comparator.comparingInt(m->m.getPopulation()));
       maxcity.ifPresentOrElse( System.out::println, () -> System.out.println("No cities found"));
     

      });
      
   }

}