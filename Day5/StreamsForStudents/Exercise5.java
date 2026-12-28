
import java.util.Objects;
import java.util.Optional;
import static java.lang.System.out;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.maxBy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();
       //write your answer here 
       List<Country>countries=countryDao.findAllCountries();
       List<City>cities=cityDao.findAllCities();
       Map<String,City>capList=new HashMap<>();
       countries.stream()
       .forEach(c->{
            cities.stream()
            .filter(cit->cit.getId()==c.getCapital())
            .findFirst()
            .ifPresent(city->capList.put(c.getName(), city));
        });
        City max=capList.values().stream()
        .max(Comparator.comparingInt(City::getPopulation))
        .orElseThrow();
        Country country = countryDao.findCountryByCode(max.getCountryCode());
        System.out.println(country.getContinent()+"--->"+max.getName());
    }
}