
import java.util.*;

public class Exercise5 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();

        System.out.println("the highest population capital city");
        List<City> result = countryDao.findAllCountries()
                .stream()
                .map(Country::getCapital)
                .map(cityDao::findCityById)
                .filter(Objects::nonNull)
                .max(Comparator.comparing(City::getPopulation))
                .stream()
                .toList();

        result.forEach(System.out::println);    
    }
}
