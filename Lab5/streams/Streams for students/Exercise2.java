// import java.util.ArrayList;
// import java.util.Comparator;
// import java.util.List;
// import java.util.Map;
// import java.util.Optional;
// import java.util.Set;
// import java.util.stream.Collector;
// import java.util.stream.Collectors;


// public class Exercise2 {
//     public static void main(String[] args) {
//         CountryDao countryDao = InMemoryWorldDao.getInstance();
//         // write your answer here

//         // solution 1
//         // Set<String> continents = countryDao.getAllContinents();
//         // List<Country> countries = countryDao.findAllCountries();
//         // System.out.println(continents);
//         // continents.forEach(cont -> {
//         //     List<City> maxCity = new ArrayList<City>();
//         //      countries.stream().filter(count -> count.getContinent() == cont)
//         //     .toList().forEach(c -> {
//         //         Optional<City> city = c.getCities().stream().max(Comparator.comparingInt(City::getPopulation));
//         //         city.ifPresent(ct -> maxCity.add(ct));
//         //     });
//         //     Optional<City> city  = maxCity.stream().max(Comparator.comparingInt(City::getPopulation));
//         //     city.ifPresent(ct ->
//         //      System.out.println("The most populated city in " + cont + " is " + ct.getName() + " with "+ ct.getPopulation()));
//         // });

//         // solution 2
//         List<Country> countries = countryDao.findAllCountries();
//         Map<String, City> result = countries.stream()
//         .collect(Collectors.groupingBy(
//             Country::getContinent,
//             Collectors.flatMapping(
//                 country -> country.getCities().stream(),
//                 Collectors.collectingAndThen(
//                     Collectors.maxBy(Comparator.comparingInt(City::getPopulation)), 
//                     optional -> optional.orElse(null)
//                 )
//             )
//         ));
//         result.forEach((continent, city) -> System.out.println("The most populated city in " + continent + " is " + city.getName() + " with "+ city.getPopulation()));
//     }
// }
