package org.example.model;

public class Upis {
    private int id;
    private Polaznik polaznik;
    private ProgramObrazovanja program;

    public Upis() {
    }

    public Upis(Polaznik polaznik, ProgramObrazovanja program) {
        this.polaznik = polaznik;
        this.program = program;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Polaznik getPolaznik() {
        return polaznik;
    }

    public void setPolaznik(Polaznik polaznik) {
        this.polaznik = polaznik;
    }

    public ProgramObrazovanja getProgram() {
        return program;
    }

    public void setProgram(ProgramObrazovanja program) {
        this.program = program;
    }

    @Override
    public String toString() {
        return "Upis{" +
                "id=" + id +
                ", polaznik=" + polaznik +
                ", program=" + program +
                '}';
    }
}
