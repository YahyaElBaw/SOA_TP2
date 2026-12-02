package isetjb.soap.clientducf.model;

import java.io.Serializable;

public class Country implements Serializable {

    private static final long serialVersionUID = 1L;

    private String code;
    private String nom;
    private int population;
    private String capitale;
    private String continent;

    public Country() {
    }

    public Country(String code, String nom, int population, String capitale, String continent) {
        this.code = code;
        this.nom = nom;
        this.population = population;
        this.capitale = capitale;
        this.continent = continent;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    public String getCapitale() {
        return capitale;
    }

    public void setCapitale(String capitale) {
        this.capitale = capitale;
    }

    public String getContinent() {
        return continent;
    }

    public void setContinent(String continent) {
        this.continent = continent;
    }

    @Override
    public String toString() {
        return code + " - " + nom + " - " + capitale + " - " + continent + " : " + population;
    }
}
