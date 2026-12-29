package com.mycompany.mavenproject1;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;




public class Exercise1 {

   public static void main(String[] args) {
      CountryDao countryDao= InMemoryWorldDao.getInstance();
      //write your answer here
      List<Country> countries = countryDao.findAllCountries();
      List<City> cities = countries.stream()
              .map((c)->c.getCities().stream().max(Comparator.comparing((city)->city.getPopulation())))
              .filter((optional)->optional.isPresent())
              .map(Optional::get)
              .toList();
      //City(int id, String name, String countryCode, int population)
      cities.add(new City(8585,"Qahera","EG",255252));
       cities.forEach((city)-> System.out.println(city.getName()));     
      
      
              
   }

}