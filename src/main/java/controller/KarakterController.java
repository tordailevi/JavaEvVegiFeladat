package controller;

import model.Karakter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class KarakterController {
    private List<Karakter> karakterLista = new ArrayList<>();

    public List<Karakter> getKarakterLista() {
        return karakterLista;
    }

    public KarakterController() {
        fileBeolvaso("LoLChampions.txt");
    }

    public List<Karakter> fileBeolvaso(String fajlNev) {

        try {
            List<String> sorok = Files.readAllLines(Path.of(fajlNev));
            for (String s : sorok) {
                String[] adatok = s.split(";");
                for (String nev : adatok) {
                    nev = nev.trim();
                    if (!nev.isEmpty()) {
                        karakterLista.add(new Karakter(nev));
                    }
                }


            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return karakterLista;
    }

    public int getBeolvasottSzavakSzama() {
        return karakterLista.size();
    }

    public String getLeghosszabbSzo() {
        String leghosszabbSzo = karakterLista.get(0).getNev();
        for (int i = 0; i < karakterLista.size(); i++) {
            if (leghosszabbSzo.length() < karakterLista.get(i).getNev().length()) {
                leghosszabbSzo = karakterLista.get(i).getNev();
            }
        }
        return leghosszabbSzo;
    }

    public int getMegadottIndexbenMegadottBetuHanyszor(int index, char betu){
        String szo = karakterLista.get(index).getNev();
        int db = 0;

        for (int i = 0; i < szo.length(); i++) {
            if (szo.charAt(i) == betu) {
                db++;
            }
        }

        return db;
    }

    public String elsoUtolsoBetuKivetelevelCsere(String szo) {
        char elso = szo.charAt(0);
        char utolso = szo.charAt(szo.length()-1);

        List<Character> szoKozepe = new ArrayList<>();
        for (int i = 1; i < szo.length(); i++) {
            szoKozepe.add(szo.charAt(i));
        }

        Collections.shuffle(szoKozepe);

        String megkevertSzo = "" +elso;

        for (char c : szoKozepe) {
            megkevertSzo = megkevertSzo + c;
        }

        megkevertSzo = megkevertSzo + utolso;

        return megkevertSzo;
    }

    public TreeSet<Character> teljesSzovegbenEloforduloBetuk(){
        TreeSet<Character> osszesBetu = new TreeSet<>();

        for (Karakter k : karakterLista) {
            String szo = k.getNev();

            for (int i = 0; i < szo.length(); i++) {
                osszesBetu.add(szo.charAt(i));
            }
        }
        return osszesBetu;
    }

    public TreeMap<Character, Integer> kulonbozoBetukGyakorisaga(String szoveg) {
        TreeMap<Character, Integer> eredmeny = new TreeMap<>();

        for (int i = 0; i < szoveg.length(); i++) {
            char c = szoveg.charAt(i);

            if (eredmeny.containsKey(c)) {
                eredmeny.put(c, eredmeny.get(c) + 1);
            } else {
                eredmeny.put(c,1);
            }
        }
        return eredmeny;
    }

    public String treeSetKiirFormazva(TreeSet<Character> set) {
        int i = 0;
        String kimenet = "";
        for (Character c : set) {
            kimenet += c;

            if (i < set.size() - 1){
                kimenet += ", ";
            }
            i++;
        }

        return kimenet;
    }

    public String treeMapKiirFormazva(TreeMap<Character, Integer> map) {
        int i = 0;
        int size = map.size();
        String kimenet = "";

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            kimenet += entry.getKey() + ": " + entry.getValue();

            if (i < size -1 ) {
                kimenet += ", ";
            }
            i++;
        }
    return kimenet;
    }
}
