// // import java.util.Objects;
// import java.util.Optional;
// import java.util.function.Function;
// import java.util.stream.Collector;
// import java.util.stream.Collectors;
// import java.util.stream.Stream;
// import java.util.ArrayList;
// import java.util.Comparator;
// import java.util.List;
// import java.util.Map;

// // required: max capital of each contenint

// public class Exercise5 {
//     public static void main(String[] args) {
//         CountryDao countryDao = InMemoryWorldDao.getInstance();
//         CityDao cityDao = InMemoryWorldDao.getInstance();

//         // solution 1
//         // List<Country> countries = countryDao.findAllCountries();
//         // List<City> cities = cityDao.findAllCities();
//         // List<City> capitals = new ArrayList<City>();
//         // countries.forEach(c ->{
//         //     cities.forEach(city -> {
//         //         if(city.getId() == c.getCapital()){
//         //             capitals.add(city);
//         //         }
//         //     });
//         // });
//         // Optional<City> maxCity = capitals.stream().max(Comparator.comparingInt(City::getPopulation));
//         // maxCity.ifPresent(c -> System.out.println(c));

//         // solution 2
//         // List<Country> countries = countryDao.findAllCountries();
//         // List<City> cities = cityDao.findAllCities();
//         // City maxCapaital = countries.stream()
//         // .flatMap(country -> cities.stream()
//         //     .filter(city -> city.getId() == country.getCapital())
//         // ).max(Comparator.comparingInt(City::getPopulation)).orElse(null);
//         // System.out.println(maxCapaital);



//         //Q2: get the most populated Capital in each continent

//         List<Country> countries = countryDao.findAllCountries();
//         List<City> cities = cityDao.findAllCities();
//         Map<Integer, City> citiesById = cities.stream()
//             .collect(Collectors.toMap(
//                 City::getId, 
//                 Function.identity()
//             ));
//         Map<String, City> result = countries.stream()
//         .collect(Collectors.groupingBy(
//             Country::getContinent,
//             Collectors.flatMapping(
//                 country -> Optional.ofNullable(
//                     citiesById.get(country.getCapital())
//                 ).stream(),
//                 Collectors.collectingAndThen(
//                     Collectors.maxBy(Comparator.comparingInt(City::getPopulation)), 
//                     optional -> optional.orElse(null)
//                 )
//             )
//         ));
//         result.forEach((continent, city) -> System.out.println("The most populated city in " + continent + " is " + city.getName() + " with "+ city.getPopulation()));
//     }
// }