import javax.swing.*;
import java.awt.*;

public class FereastraFiltrareGiulia extends JFrame {

    private Casa[] caseVector;
    private Bloc[] blocuri;

    private String[] conditiiCase = {
            "Numar camere (minim)",
            "Suprafata (minim, mp)",
            "Gradina (da/nu)",
            "Garaj (da/nu)",
            "Material"
    };

    private String[] conditiiBlocuri = {
            "Numar apartamente (minim)",
            "Numar scari (minim)",
            "Lift (da/nu)",
            "An constructie (minim)",
            "Parcare (da/nu)"
    };

    private JComboBox<String> cbCategorie = new JComboBox<>(new String[]{"Case", "Blocuri"});
    private JComboBox<String> cbConditie1 = new JComboBox<>();
    private JComboBox<String> cbConditie2 = new JComboBox<>();
    private JTextField txtValoare1 = new JTextField(12);
    private JTextField txtValoare2 = new JTextField(12);
    private JButton btnFiltreaza = new JButton("Filtreaza");
    private JButton btnAfiseazaTot = new JButton("Afiseaza tot");
    private JTextArea zonaRezultate = new JTextArea(18, 80);

    public FereastraFiltrareGiulia(Casa[] caseVector, Bloc[] blocuri) {
        super("Filtrare cladiri - Casa si Bloc");
        this.caseVector = caseVector;
        this.blocuri = blocuri;

        // Panoul cu conditiile
        JPanel panouConditii = new JPanel(new GridBagLayout());
        panouConditii.setBorder(BorderFactory.createTitledBorder("Conditii de filtrare"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.anchor = GridBagConstraints.WEST;

        g.gridx = 0; g.gridy = 0;
        panouConditii.add(new JLabel("Categoria:"), g);
        g.gridx = 1;
        panouConditii.add(cbCategorie, g);

        g.gridx = 0; g.gridy = 1;
        panouConditii.add(new JLabel("Prima conditie:"), g);
        g.gridx = 1;
        panouConditii.add(cbConditie1, g);
        g.gridx = 2;
        panouConditii.add(new JLabel("Valoare:"), g);
        g.gridx = 3;
        panouConditii.add(txtValoare1, g);

        g.gridx = 0; g.gridy = 2;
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
        g.gridx = 0; g.gridy = 3; g.gridwidth = 4;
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
        setSize(950, 550);
        setLocationRelativeTo(null);
    }


    private void schimbaCategoria() {
        String[] conditii = cbCategorie.getSelectedIndex() == 0 ? conditiiCase : conditiiBlocuri;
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

        if (v1.isEmpty() || v2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completeaza valorile pentru ambele conditii.",
                    "Date lipsa", JOptionPane.WARNING_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        int gasite = 0;

        try {
            if (cbCategorie.getSelectedIndex() == 0) {
                sb.append("Case care satisfac: ").append(cbConditie1.getSelectedItem()).append(" = ").append(v1)
                        .append("  SI  ").append(cbConditie2.getSelectedItem()).append(" = ").append(v2).append("\n\n");
                for (Casa c : caseVector) {
                    if (verificaCasa(c, c1, v1) && verificaCasa(c, c2, v2)) {
                        sb.append(c).append("\n");
                        gasite++;
                    }
                }
                if (gasite == 0) {
                    sb.append("Nu exista case corespunzatoare.");
                }
            } else {
                sb.append("Blocuri care satisfac: ").append(cbConditie1.getSelectedItem()).append(" = ").append(v1)
                        .append("  SI  ").append(cbConditie2.getSelectedItem()).append(" = ").append(v2).append("\n\n");
                for (Bloc b : blocuri) {
                    if (verificaBloc(b, c1, v1) && verificaBloc(b, c2, v2)) {
                        sb.append(b).append("\n");
                        gasite++;
                    }
                }
                if (gasite == 0) {
                    sb.append("Nu exista blocuri corespunzatoare.");
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La conditiile numerice trebuie introdus un numar.",
                    "Valoare gresita", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (gasite > 0) {
            sb.append("\nTotal gasite: ").append(gasite);
        }
        zonaRezultate.setText(sb.toString());
        zonaRezultate.setCaretPosition(0);
    }

    private void afiseazaTot() {
        StringBuilder sb = new StringBuilder();
        if (cbCategorie.getSelectedIndex() == 0) {
            sb.append("Toate casele:\n\n");
            for (Casa c : caseVector) {
                sb.append(c).append("\n");
            }
        } else {
            sb.append("Toate blocurile:\n\n");
            for (Bloc b : blocuri) {
                sb.append(b).append("\n");
            }
        }
        zonaRezultate.setText(sb.toString());
        zonaRezultate.setCaretPosition(0);
    }

    private boolean verificaCasa(Casa c, int conditie, String valoare) {
        switch (conditie) {
            case 1:
                return c.getNumarCamere() >= Integer.parseInt(valoare);
            case 2:
                return c.getSuprafata() >= Double.parseDouble(valoare);
            case 3:
                return c.getGradina() == valoare.equalsIgnoreCase("da");
            case 4:
                return c.getGaraj() == valoare.equalsIgnoreCase("da");
            case 5:
                return c.getMaterial().equalsIgnoreCase(valoare);
            default:
                return false;
        }
    }


    private boolean verificaBloc(Bloc b, int conditie, String valoare) {
        switch (conditie) {
            case 1:
                return b.getNumarApartamente() >= Integer.parseInt(valoare);
            case 2:
                return b.getNumarScari() >= Integer.parseInt(valoare);
            case 3:
                return b.getLift() == valoare.equalsIgnoreCase("da");
            case 4:
                return b.getAnConstructie() >= Integer.parseInt(valoare);
            case 5:
                return b.getParcare() == valoare.equalsIgnoreCase("da");
            default:
                return false;
        }
    }
}
