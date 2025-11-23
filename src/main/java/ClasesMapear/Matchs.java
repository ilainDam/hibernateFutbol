package ClasesMapear;

import jakarta.persistence.*;

@Entity
@Table(name = "matchs")
public class Matchs {

    @Id
    @Column(name = "id_match")
    private Integer id_match;

    @Column(name = "division")  // solo texto, sin objeto
    private String division;

    @Column(name = "match_date")
    private String match_date;

    @Column(name = "homeTeam")
    private String homeTeam;

    @Column(name = "awayTeam")
    private String awayTeam;

    @Column(name = "fthg")
    private Double fthg;

    @Column(name = "ftag")
    private Double ftag;

    @Column(name = "ftr")
    private String ftr;

    @Column(name = "season")
    private Integer season;

    public Matchs() {
    }

    public Matchs(Integer id_match, String division, String match_date, String homeTeam, String awayTeam, Double ftag, Double fthg, String ftr, Integer season) {
        this.id_match = id_match;
        this.division = division;
        this.match_date = match_date;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.ftag = ftag;
        this.fthg = fthg;
        this.ftr = ftr;
        this.season = season;
    }

    public Integer getId_match() {
        return id_match;
    }

    public void setId_match(Integer id_match) {
        this.id_match = id_match;
    }

    public String getDivision() {
        return division;
    }

    public void setDivision(String division) {
        this.division = division;
    }

    public String getMatch_date() {
        return match_date;
    }

    public void setMatch_date(String match_date) {
        this.match_date = match_date;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public void setHomeTeam(String homeTeam) {
        this.homeTeam = homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public void setAwayTeam(String awayTeam) {
        this.awayTeam = awayTeam;
    }

    public Double getFthg() {
        return fthg;
    }

    public void setFthg(Double fthg) {
        this.fthg = fthg;
    }

    public Double getFtag() {
        return ftag;
    }

    public void setFtag(Double ftag) {
        this.ftag = ftag;
    }

    public String getFtr() {
        return ftr;
    }

    public void setFtr(String ftr) {
        this.ftr = ftr;
    }

    public Integer getSeason() {
        return season;
    }

    public void setSeason(Integer season) {
        this.season = season;
    }

    @Override
    public String toString() {
        return "Matchs{" +
                "id_match=" + id_match +
                ", division='" + division + '\'' +
                ", match_date='" + match_date + '\'' +
                ", homeTeam='" + homeTeam + '\'' +
                ", awayTeam='" + awayTeam + '\'' +
                ", fthg=" + fthg +
                ", ftag=" + ftag +
                ", ftr='" + ftr + '\'' +
                ", season=" + season +
                '}';
    }
}
