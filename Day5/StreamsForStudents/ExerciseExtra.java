import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static java.lang.System.out;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.maxBy;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ExerciseExtra {
    public static void main(String[] args) {
        CountryDao countryDao = InMemoryWorldDao.getInstance();
       //write your answer here 
       List<Country>countries=countryDao.findAllCountries();
       Map<String,Optional<City>>res=countries.stream()
        .flatMap(count->count.getCities().stream()
        .filter(cit->cit.getId()==count.getCapital())
        .map(cit->Map.entry(count.getContinent(),cit))
        )   
        .collect(Collectors.groupingBy(
            Map.Entry::getKey,
            Collectors.mapping(Map.Entry::getValue, 
            Collectors.maxBy(
                Comparator.comparingInt(City::getPopulation)
            ))
        ));
        res.forEach((con,cit)->
         cit.ifPresent(c->System.out.println(con + "---->" + c.getName())));
    }
}
