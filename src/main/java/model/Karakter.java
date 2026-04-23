package model;

public class Karakter {
    private String nev;

    public Karakter(String nev) {
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }

    @Override
    public String toString() {
        return "Karakter{" +
                "neve='" + nev + '\'' +
                '}';
    }
}
