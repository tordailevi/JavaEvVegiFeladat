package main;

import controller.KarakterController;
import view.KarakterGUI;

import javax.swing.*;

public class Program {

    public static void main(String[] args) {
        KarakterController controller = new KarakterController();

        SwingUtilities.invokeLater(()-> new KarakterGUI(controller).setVisible(true));


        System.out.println("1. feladat: a fájl beolvasva!");
        System.out.println("2. feladat: a szavak száma: " +controller.getBeolvasottSzavakSzama());
        System.out.println("3. feladat: a leghosszabb szó: "+controller.getLeghosszabbSzo());
        System.out.println("4. feladat: a megadott betű hányszor: "
                +controller.getMegadottIndexbenMegadottBetuHanyszor(3,'a'));
        System.out.println("5. feladat: a betűk megcserélve: "
                +controller.elsoUtolsoBetuKivetelevelCsere("Malzahar"));





        System.out.println("6. feladat: különböző betűk: "+ controller.treeSetKiirFormazva(controller.teljesSzovegbenEloforduloBetuk()));
        System.out.println("7. feladat: betűk száma: "+controller.treeMapKiirFormazva(controller.kulonbozoBetukGyakorisaga("Malzahar")));





    }
}
