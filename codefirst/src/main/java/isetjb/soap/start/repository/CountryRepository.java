package isetjb.soap.start.repository;

import java.util.LinkedList;
import java.util.List;
import org.springframework.stereotype.Component;
import isetjb.soap.start.model.Country;

@Component
public class CountryRepository {

    List<Country> countries = new LinkedList<Country>();

    public CountryRepository() {
        initData();
    }

    public List<Country> initData() {
        Country spain = new Country();
        spain.setCode("SP");
        spain.setNom("Spain");
        spain.setCapitale("Madrid");
        spain.setContinent("Europe");
        spain.setPopulation(46704000);
        countries.add(spain);

        Country tunisie = new Country();
        tunisie.setCode("TN");
        tunisie.setNom("Tunisia");
        tunisie.setCapitale("Tunis");
        tunisie.setContinent("Afrique");
        tunisie.setPopulation(11111111);
        countries.add(tunisie);

        Country palestine = new Country();
        palestine.setCode("PL");
        palestine.setNom("Palestine");
        palestine.setCapitale("AlKodess");
        palestine.setContinent("Asie");
        palestine.setPopulation(5610000);
        countries.add(palestine);

        return countries;
    }

    public Country findCountryByName(String nom) {
        Country retour = null;
        if (nom != null) {
            for (Country c : countries) {
                if (c.getNom() != null && c.getNom().equalsIgnoreCase(nom.trim())) {
                    retour = c;
                    break;
                }
            }
        }
        return retour;
    }

    public List<Country> findCountryByContinent(String continent) {
        List<Country> mylist = new LinkedList<Country>();
        if (continent == null || continent.trim().isEmpty()) {
            return countries;
        }
        for (Country c : countries) {
            if (c.getContinent() != null && c.getContinent().equalsIgnoreCase(continent.trim())) {
                mylist.add(c);
            }
        }
        return mylist;
    }
}
