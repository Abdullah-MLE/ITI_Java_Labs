

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;




public class Exercise1 {

   public static void main(String[] args) {
      CountryDao countryDao= InMemoryWorldDao.getInstance();
      //write your answer here
   List<Country>countries= countryDao.findAllCountries();
   countries.stream().forEach(c->{
    System.out.print("the country is: "+c.getName()+"  and ");
    City themaxcity=c.getCities().stream().filter(Objects::nonNull)
    .max(Comparator.comparingInt(City::getPopulation))
    .orElse(null);
    if(themaxcity!=null)
    System.out.println("the max pop city is: "+themaxcity.getName());
   else
      System.out.println("no city exist");
   });
   }

}