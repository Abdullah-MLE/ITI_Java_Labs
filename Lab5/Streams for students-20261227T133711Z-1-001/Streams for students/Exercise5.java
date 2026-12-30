import java.sql.SQLOutput;
import java.util.Objects;
import java.util.Optional;
import java.util.Comparator;
import static java.lang.System.out;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.maxBy;

import java.net.StandardSocketOptions;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class Exercise5 {

    public static void main(String[] args) {

        CountryDao countryDao = InMemoryWorldDao.getInstance();
        CityDao cityDao = InMemoryWorldDao.getInstance();

      var x=  countryDao.findAllCountries()
                .stream()
                .map(Country::getCapital)
                .filter(Objects::nonNull)
                .map(cityDao::findCityById)
                .filter(Objects::nonNull)
                .max(Comparator.comparingInt(City::getPopulation));
    System.out.println(x);
    }


}