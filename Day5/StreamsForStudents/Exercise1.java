
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;




public class Exercise1 extends Exception{

   public static void main(String[] args){
      CountryDao countryDao= InMemoryWorldDao.getInstance();
      //write your answer here
      List<Country>countries=countryDao.findAllCountries();
      try{
         Map<String, City> maxCities = countries.stream()
         .filter(c->!c.getCities().isEmpty())
         .collect(Collectors.toMap(
            Country::getName,
            c->Collections.max(c.getCities(),Comparator.comparingInt(City::getPopulation))
         ));
         maxCities.forEach((count,cit)->{
            System.out.println(count+"---->"+cit.getName());
         });
         
      }catch(Exception e){
         System.out.println("City not found");
      }

   }

}