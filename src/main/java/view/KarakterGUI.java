package view;

import controller.KarakterController;
import model.Karakter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class KarakterGUI extends JFrame {
    private JTextArea txt;
    private JButton btnEredeti;
    private JButton btnHosszuSzo;
    private JButton btnGenerator;
    private SpinnerNumberModel model;
    private JSpinner spnSorGenerator;
    private JScrollPane scrollPane;
    private JLabel lbl;

    private KarakterController controller;

    public KarakterGUI (KarakterController cntrl) {
        this.controller = cntrl;
        komponensekBeallitasa();
        FormBeallitasok();

    }


    public void FormBeallitasok() {
        setTitle("Betű keverő");
        setSize(420, 250);

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                kilepes();
            }

            private void kilepes() {
                String m = "Biztosan kilépsz?";
                String c = "KILÉPÉS";
                int t = JOptionPane.YES_OPTION;
                int v = JOptionPane.showConfirmDialog(KarakterGUI.this, m, c, t);

                if (v == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JPanel balPanel = new JPanel();
        balPanel.setLayout(new GridLayout(4,1,5,5));
        balPanel.add(btnEredeti);
        balPanel.add(btnHosszuSzo);
        balPanel.add(btnGenerator);
        balPanel.add(lbl);

        JPanel alsoPanel = new JPanel();
        alsoPanel.setLayout(new FlowLayout(FlowLayout.LEFT));


        alsoPanel.add(spnSorGenerator);

        add(balPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
        add(alsoPanel, BorderLayout.SOUTH);

    }

    private void komponensekBeallitasa() {
        txt = new JTextArea();
        btnEredeti = new JButton("Eredeti");
        btnHosszuSzo = new JButton("Hosszú szó");
        btnGenerator = new JButton("Generátor");
        model = new SpinnerNumberModel(2,2,100,1);
        spnSorGenerator = new JSpinner(model);
        scrollPane = new JScrollPane(txt);
        lbl = new JLabel("Sorok száma: ");


        btnEredeti.addActionListener(e -> eredetiOnClick());
        btnHosszuSzo.addActionListener(e -> hoszzuSzoOnClick());
        btnGenerator.addActionListener(e -> generatorOnClick());
    }

    private String teljesSzovegOsszeallit() {
        txt.setText("");
        String szoveg = "";

        for (Karakter k : controller.getKarakterLista()) {
            szoveg += k.getNev();
        }
        return szoveg.trim();
    }

    private void eredetiOnClick() {
        txt.setText(teljesSzovegOsszeallit());
    }

    private void hoszzuSzoOnClick() {
        txt.setText("");
        txt.setText(controller.getLeghosszabbSzo());
    }

    private void generatorOnClick() {
        txt.setText("");
        String kimenet = "";
        int sorok = (int) spnSorGenerator.getValue();

        for (int i = 0; i < sorok; i++) {
            String sor = "";
            for (Karakter k : controller.getKarakterLista()) {
                sor += controller.elsoUtolsoBetuKivetelevelCsere(k.getNev() + " ");
            }
            kimenet += sor.trim() + "\n";
        }
        txt.setText(kimenet);
    }
}

