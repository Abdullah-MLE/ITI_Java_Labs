



import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static java.lang.System.out;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.maxBy;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toSet;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();
       //write your answer here 
       List <Country> countries=countryDao.findAllCountries();
        Optional <City> mostCapital=countries.stream()
       .map((count)->cityDao.findCityById(count.getCapital()))
       .filter(Objects::nonNull)
       .max(Comparator.comparing(City::getPopulation));
       
       if(mostCapital.isPresent()){
       System.out.println(mostCapital.get());

       }
    //    System.out.println(mostCapital);


       /////////////////////////////////////////////////////
       List <City> highestPopInContient=countryDao.getAllContinents().stream()
       .map(cont->countryDao.findCountriesByContinent(cont).stream()
       .map(count->cityDao.findCityById(count.getCapital()))
           .filter(Objects::nonNull)
       .max(Comparator.comparing(City::getPopulation)))
        .filter(Optional::isPresent)
        .map(city->city.get())
        .collect(toList());
       
       for(City city:highestPopInContient){
        System.out.println(city);
       }
    }

}