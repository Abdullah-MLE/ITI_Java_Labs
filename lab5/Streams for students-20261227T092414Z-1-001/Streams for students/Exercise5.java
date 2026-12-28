



import java.util.Objects;
import java.util.Optional;

import static java.lang.System.out;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.maxBy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();
       //write your answer here 
         List<Country> countries=countryDao.findAllCountries();
         List<City> capitalCode= new ArrayList<City>();
         countries.stream().forEach(e->{
            int code= e.getCapital();   
           City ca =e.getCities().stream().filter(c->c.getId()==code).findFirst().orElse(null);
           capitalCode.add(ca);
         });
         Optional<City>  maxcapital=capitalCode.stream().filter(Objects::nonNull).max(Comparator.comparingInt(m->m.getPopulation()));
                maxcapital.ifPresentOrElse( System.out::println, () -> System.out.println("No cities found"));

    }

}