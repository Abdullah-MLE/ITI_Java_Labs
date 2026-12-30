package com.mycompany.mavenproject2;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();

        countryDao.findAllCountries()
            .stream()
            .map(country -> country.getContinent())
            .distinct()
            .forEach(continent -> {

                countryDao.findAllCountries()
                    .stream()
                    .flatMap(country -> country.getCities().stream())
                    .filter(city ->
                        countryDao.findCountryByCode(city.getCountryCode())
                            .getContinent().equals(continent))
                    .max(Comparator.comparing(city -> city.getPopulation()))
                    .ifPresent(city ->
                        System.out.println(
                            continent + ": " + city.getName()
                        )
                    );
            });
    }
}