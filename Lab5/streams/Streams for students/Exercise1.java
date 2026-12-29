// import java.util.Comparator;
// import java.util.List;
// import java.util.Map;
// import java.util.Optional;
// // import java.util.stream.Collectors;
// // import java.util.stream.Stream;
// import java.util.stream.Collector;
// import java.util.stream.Collectors;

// // search of the diff between foreach, for, stream

// public class Exercise1 {
//    public static void main(String[] args) {
//       CountryDao countryDao= InMemoryWorldDao.getInstance();
//       //write your answer here
//       List<Country> countries = countryDao.findAllCountries();

//       // solution 1
//     //   countries.forEach(c -> {
//     //      Optional<City> maxPopulation = c.getCities().stream().max(Comparator.comparingInt(City::getPopulation));
//     //      maxPopulation.ifPresent(ct ->
//     //          System.out.println("The most populated city in " + c.getName() + " is " + ct.getName() + " with "+ ct.getPopulation()));
//     //   });

//     // solution 2

//     // List<City> res = countries.stream().map(country -> country.getCities()
//     //     .stream().
//     //     max(Comparator.comparingInt(City::getPopulation))
//     // ).filter(Optional::isPresent)
//     //  .map(Optional::get)
//     //  .toList();


// //     Map<String, City> res = countries.stream()
// //     .collect(Collectors.toMap(
// //         Country::getName,
// //         country -> country.getCities()
// //             .stream().max(Comparator.comparingInt(City::getPopulation)).orElse(null)
// //     ));

// //     res.forEach((country, city) -> System.out.println(country + ": " + city.getName()+ ": " + city.getName()));
// //    }
// }