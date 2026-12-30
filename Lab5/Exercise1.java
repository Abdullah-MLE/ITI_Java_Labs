
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Exercise1 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        System.out.println("Highest populated city of each country");

        List<City> result = countryDao.findAllCountries()
                .stream()
                .map(country -> country.getCities()
                        .stream()
                        .max(Comparator.comparingInt(City::getPopulation))
                )
                .filter(Optional::isPresent)
                .map(Optional::get)
                .sorted(Comparator.comparingInt(City::getPopulation).reversed())
                .toList();

        result.forEach(city -> System.out.println(city.getName() + " (" + city.getPopulation() + ")"));
    }

}
