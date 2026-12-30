
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        System.out.println("Most populated city of each continent");

        List<City> result = countryDao.getAllContinents().stream()
                .map(continent -> countryDao.findCountriesByContinent(continent)
                        .stream()
                        .flatMap(c -> c.getCities().stream())
                        .max(Comparator.comparing(City::getPopulation))
                )
                .filter(Optional::isPresent)
                .map(Optional::get)
                .sorted(Comparator.comparing(City::getName))
                .toList();

        result.forEach(System.out::println);
    }
}
