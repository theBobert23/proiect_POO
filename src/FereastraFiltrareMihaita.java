import javax.swing.*;
import java.awt.*;

public class FereastraFiltrareMihaita extends JFrame {

    private final Scoala[] scoli;
    private final Spital[] spitale;

    private final String[] conditiiScoli = {
            "Nume",
            "Numar elevi",
            "Numar profesori",
            "Numar clase",
            "Profil"
    };

    private final String[] conditiiSpitale = {
            "Nume",
            "Numar paturi (minim)",
            "Numar medici (minim)",
            "Numar sectii (minim)",
            "Oras"
    };

    private final JComboBox<String> cbCategorie =
            new JComboBox<>(new String[]{"Scoli", "Spitale"});
    private final JComboBox<String> cbConditie1 = new JComboBox<>();
    private final JComboBox<String> cbConditie2 = new JComboBox<>();
    private final JTextField txtValoare1 = new JTextField(12);
    private final JTextField txtValoare2 = new JTextField(12);
    private final JButton btnFiltreaza = new JButton("Filtreaza");
    private final JButton btnAfiseazaTot = new JButton("Afiseaza tot");
    private final JTextArea zonaRezultate = new JTextArea(18, 70);

    public FereastraFiltrareMihaita(Scoala[] scoli, Spital[] spitale) {
        super("Filtrare scoli si spitale");
        this.scoli = scoli;
        this.spitale = spitale;

        JPanel panouConditii = new JPanel(new GridBagLayout());
        panouConditii.setBorder(BorderFactory.createTitledBorder("Conditii de filtrare"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.anchor = GridBagConstraints.WEST;

        g.gridx = 0;
        g.gridy = 0;
        panouConditii.add(new JLabel("Categoria:"), g);
        g.gridx = 1;
        panouConditii.add(cbCategorie, g);

        g.gridx = 0;
        g.gridy = 1;
        panouConditii.add(new JLabel("Prima conditie:"), g);
        g.gridx = 1;
        panouConditii.add(cbConditie1, g);
        g.gridx = 2;
        panouConditii.add(new JLabel("Valoare:"), g);
        g.gridx = 3;
        panouConditii.add(txtValoare1, g);

        g.gridx = 0;
        g.gridy = 2;
        panouConditii.add(new JLabel("A doua conditie:"), g);
        g.gridx = 1;
        panouConditii.add(cbConditie2, g);
        g.gridx = 2;
        panouConditii.add(new JLabel("Valoare:"), g);
        g.gridx = 3;
        panouConditii.add(txtValoare2, g);

        JPanel panouButoane = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panouButoane.add(btnFiltreaza);
        panouButoane.add(btnAfiseazaTot);
        g.gridx = 0;
        g.gridy = 3;
        g.gridwidth = 4;
        panouConditii.add(panouButoane, g);

        zonaRezultate.setEditable(false);
        zonaRezultate.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(zonaRezultate);
        scroll.setBorder(BorderFactory.createTitledBorder("Rezultate"));

        setLayout(new BorderLayout());
        add(panouConditii, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        cbCategorie.addActionListener(e -> schimbaCategoria());
        btnFiltreaza.addActionListener(e -> filtreaza());
        btnAfiseazaTot.addActionListener(e -> afiseazaTot());

        schimbaCategoria();
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setSize(900, 520);
        setLocationRelativeTo(null);
    }

    private void schimbaCategoria() {
        String[] conditii = cbCategorie.getSelectedIndex() == 0
                ? conditiiScoli : conditiiSpitale;
        cbConditie1.setModel(new DefaultComboBoxModel<>(conditii));
        cbConditie2.setModel(new DefaultComboBoxModel<>(conditii));
        cbConditie1.setSelectedIndex(0);
        cbConditie2.setSelectedIndex(1);
        txtValoare1.setText("");
        txtValoare2.setText("");
        zonaRezultate.setText("");
    }

    private void filtreaza() {
        int c1 = cbConditie1.getSelectedIndex() + 1;
        int c2 = cbConditie2.getSelectedIndex() + 1;
        String v1 = txtValoare1.getText().trim();
        String v2 = txtValoare2.getText().trim();

        if (c1 == c2) {
            JOptionPane.showMessageDialog(this, "Alege doua conditii diferite.",
                    "Conditii invalide", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (v1.isEmpty() || v2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completeaza valorile pentru ambele conditii.",
                    "Date lipsa", JOptionPane.WARNING_MESSAGE);
            return;
        }

        StringBuilder rezultate = new StringBuilder();
        int gasite = 0;
        try {
            if (cbCategorie.getSelectedIndex() == 0) {
                rezultate.append("Scoli care respecta ambele conditii:\n\n");
                for (Scoala scoala : scoli) {
                    if (scoala != null && verificaScoala(scoala, c1, v1)
                            && verificaScoala(scoala, c2, v2)) {
                        rezultate.append(scoala).append("\n\n");
                        gasite++;
                    }
                }
                if (gasite == 0) rezultate.append("Nu exista scoli corespunzatoare.");
            } else {
                rezultate.append("Spitale care respecta ambele conditii:\n\n");
                for (Spital spital : spitale) {
                    if (spital != null && verificaSpital(spital, c1, v1)
                            && verificaSpital(spital, c2, v2)) {
                        rezultate.append(spital).append("\n\n");
                        gasite++;
                    }
                }
                if (gasite == 0) rezultate.append("Nu exista spitale corespunzatoare.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Pentru conditiile numerice introdu un numar intreg.",
                    "Valoare gresita", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (gasite > 0) rezultate.append("Total gasite: ").append(gasite);
        zonaRezultate.setText(rezultate.toString());
        zonaRezultate.setCaretPosition(0);
    }

    private void afiseazaTot() {
        StringBuilder rezultate = new StringBuilder();
        if (cbCategorie.getSelectedIndex() == 0) {
            rezultate.append("Toate scolile:\n\n");
            for (Scoala scoala : scoli) {
                if (scoala != null) rezultate.append(scoala).append("\n");
            }
        } else {
            rezultate.append("Toate spitalele:\n\n");
            for (Spital spital : spitale) {
                if (spital != null) rezultate.append(spital).append("\n");
            }
        }
        zonaRezultate.setText(rezultate.toString());
        zonaRezultate.setCaretPosition(0);
    }

    private boolean verificaScoala(Scoala scoala, int conditie, String valoare) {
        switch (conditie) {
            case 1:
                return scoala.getNume().equalsIgnoreCase(valoare);
            case 2:
                return scoala.getNumarElevi() == Integer.parseInt(valoare);
            case 3:
                return scoala.getNumarProfesori() == Integer.parseInt(valoare);
            case 4:
                return scoala.getNumarClase() == Integer.parseInt(valoare);
            case 5:
                return scoala.getProfil().equalsIgnoreCase(valoare);
            default:
                return false;
        }
    }

    private boolean verificaSpital(Spital spital, int conditie, String valoare) {
        switch (conditie) {
            case 1:
                return spital.getNume().equalsIgnoreCase(valoare);
            case 2:
                return spital.getNumarPaturi() >= Integer.parseInt(valoare);
            case 3:
                return spital.getNumarMedici() >= Integer.parseInt(valoare);
            case 4:
                return spital.getNumarSectii() >= Integer.parseInt(valoare);
            case 5:
                return spital.getOras().equalsIgnoreCase(valoare);
            default:
                return false;
        }
    }
}
