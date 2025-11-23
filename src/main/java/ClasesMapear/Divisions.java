package ClasesMapear;

import jakarta.persistence.*;

@Entity
@Table(name = "divisions")
public class Divisions {

    @Id
    @Column(name = "division")
    private String division;

    @Column(name = "name")
    private String name;

    @Column(name = "country")
    private String country;

    public Divisions() {
    }

    public Divisions(String division, String name, String country) {
        this.division = division;
        this.name = name;
        this.country = country;
    }

    public String getDivision() {
        return division;
    }

    public void setDivision(String division) {
        this.division = division;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Divisions{" +
                "division='" + division + '\'' +
                ", name='" + name + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}
