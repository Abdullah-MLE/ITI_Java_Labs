package com.mycompany.mavenproject1;



import java.util.Objects;
import java.util.Optional;

import static java.lang.System.out;
import java.util.Comparator;
import static java.util.Comparator.comparing;
import java.util.List;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.maxBy;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();
       //write your answer here 
       City biggestCaptial = countryDao.findAllCountries()
               .stream()
               .map((country)->country.getCapital())
               .map((id)-> cityDao.findCityById(id))
               .filter(city -> city != null)
               .max(Comparator.comparing((city)->city.getPopulation())).get();
               
               //.stream()
              // .collect(Collectors.toList());
               
       System.out.println(biggestCaptial);
    }

}