package isetjb.soap.start.webservice;

import java.util.List;
import jakarta.jws.WebService;
import isetjb.soap.start.model.Country;
import isetjb.soap.start.repository.CountryRepository;

@WebService(serviceName = "CountryWS", targetNamespace = "http://soap.isetjb/start", endpointInterface = "isetjb.soap.start.webservice.CountryService")
public class CountryServiceImpl implements CountryService {

    private CountryRepository countryRepository = new CountryRepository();

    public CountryServiceImpl() {
    }

    public CountryServiceImpl(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    public String saluer(String nom) {
        return "Greetings to ***** " + nom + " *****";
    }

    @Override
    public Country basicInfosCountry(String nomPays) {
        return countryRepository.findCountryByName(nomPays);
    }

    @Override
    public List<Country> listOfCountries(String continent) {
        return countryRepository.findCountryByContinent(continent);
    }
}
