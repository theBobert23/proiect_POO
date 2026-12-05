import javax.swing.*;
import java.awt.*;

public class FereastraRG {

  final int WIDTH = 1200;
  final int HEIGHT = 600;
  final int TAB_HEIGHT = 30;

  enum TAB {
    TAB_DORMITOR, TAB_BUCATARIE
  }

  TAB activ = TAB.TAB_DORMITOR;

  Font font = new Font(Font.SANS_SERIF, Font.BOLD, 15);

  private JFrame f;

  public FereastraRG(){

    SwingUtilities.invokeLater( () -> {

      // Initializare
      f = new JFrame("Fereastra");

      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      f.setSize(WIDTH, HEIGHT);
      f.setLocationRelativeTo(null);

      //f.setLayout(new FlowLayout());

      JTabbedPane tabs = createTabs();

      f.add(tabs);

      
      f.setVisible(true);

    });


  }

  private JTabbedPane createTabs(){
      
    JTabbedPane tabs = new JTabbedPane();

    tabs.addTab("Dormitor", createTab(TAB.TAB_DORMITOR));
    tabs.addTab("Bucatarie", createTab(TAB.TAB_BUCATARIE));

    tabs.addChangeListener(e -> {
      int curent = tabs.getSelectedIndex();

      switch (curent){
        case 0: activ = TAB.TAB_DORMITOR;
        case 1: activ = TAB.TAB_BUCATARIE;
      }

    });

    //Styling
    JLabel tab = new JLabel("Dormitor", SwingConstants.CENTER);

    tab.setPreferredSize(new Dimension(130, TAB_HEIGHT));
    tabs.setTabComponentAt(0, tab);

    tab = new JLabel("Bucatarie", SwingConstants.CENTER);
    tab.setPreferredSize(new Dimension(130, TAB_HEIGHT));
    tabs.setTabComponentAt(1, tab);

    return tabs;

  }

  private JPanel createTab(TAB t){

    JPanel panel = new JPanel();
    JPanel btnPanel = new JPanel();
    JPanel afisPanel = new JPanel();

    JButton btnModifica = new JButton("Modifica vector");
    JButton btnAfis = new JButton("Afisati vectorul");
    JButton btnFiltru = new JButton("Filtrare");

    JTextArea text = new JTextArea();
    JScrollPane scroll = new JScrollPane(text);

    int gap = 50;

    btnPanel.setLayout(null);
    btnPanel.setPreferredSize(new Dimension(WIDTH, HEIGHT/5 - TAB_HEIGHT)); // Tine cont de HEIGHT

    btnModifica.setFont(font);
    btnAfis.setFont(font);
    btnFiltru.setFont(font);

    Dimension size = btnModifica.getPreferredSize();
    btnModifica.setBounds(WIDTH/2 - size.width/2, 20, size.width, size.height);

    int offset = 4;

    size = btnAfis.getPreferredSize();
    btnAfis.setBounds(50-offset, 20+gap, size.width, size.height);

    btnAfis.addActionListener( e -> {
      String s = (activ == TAB.TAB_BUCATARIE) ? MainRG.getBucatariiString() : MainRG.getDormitoareString();
      text.setText(s);
    });

    size = btnFiltru.getPreferredSize();
    btnFiltru.setBounds(WIDTH - size.width - 50 - offset, 20+gap, size.width, size.height);

    
    btnPanel.add(btnModifica);
    btnPanel.add(btnAfis);
    btnPanel.add(btnFiltru);


    text.setEditable(false);
    text.setLineWrap(true);
    text.setWrapStyleWord(true);
    text.setFont(font);

    scroll.setPreferredSize(new Dimension(WIDTH - 100, HEIGHT - btnPanel.getPreferredSize().height - TAB_HEIGHT - 50));

    afisPanel.add(scroll);

    // LAYOUT


    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.add(btnPanel);
    panel.add(afisPanel);


    switch (t){
      case TAB_BUCATARIE: btnModifica.addActionListener( e -> {
        //Fereastra pt modificarea vectorului
      });
      break;
      case TAB_DORMITOR: ;
    }

    return panel;

  }

}
