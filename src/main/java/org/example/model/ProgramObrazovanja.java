package org.example.model;

public class ProgramObrazovanja {

    private int id;
    private String naziv;
    private int csvet;

    public ProgramObrazovanja() {
    }

    public ProgramObrazovanja(String naziv, int csvet) {
        this.naziv = naziv;
        this.csvet = csvet;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public int getCsvet() {
        return csvet;
    }

    public void setCsvet(int csvet) {
        this.csvet = csvet;
    }

    @Override
    public String toString() {
        return "ProgramObrazovanja{" +
                "id=" + id +
                ", naziv='" + naziv + '\'' +
                ", csvet=" + csvet +
                '}';
    }
}

