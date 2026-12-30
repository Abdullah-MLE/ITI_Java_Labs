

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class Exercise2 {

    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();

        var xyz = countryDao.findAllCountries().stream()
                .collect(Collectors.groupingBy(
                        Country::getContinent,
                        Collectors.flatMapping(
                                country -> country.getCities().stream(),
                                Collectors.maxBy(
                                        Comparator.comparing(City::getPopulation)
                                )
                        )
                ));
        System.out.println(xyz);

    }


}
