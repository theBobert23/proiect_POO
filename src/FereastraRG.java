import javax.swing.*;
import java.awt.*;

public class FereastraRG {

  enum TAB {
    TAB_DORMITOR, TAB_BUCATARIE
  }

  private JFrame f;

  public FereastraRG(){

    SwingUtilities.invokeLater( () -> {

      // Initializare
      f = new JFrame("Fereastra");

      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      f.setSize(400, 500);
      f.setLocationRelativeTo(null);

      f.setLayout(new FlowLayout());

      f.setBackground(new Color(255, 0 ,0 ));

      // Componente
      JButton btn1 = new JButton("Buton");

      JTabbedPane tabs = new JTabbedPane();

      tabs.addTab("Dormitor", createTab(TAB.TAB_BUCATARIE));
      tabs.addTab("Bucatarie", createTab(TAB.TAB_DORMITOR));


      //Adaugare in fereastra

      f.add(tabs);

      
      f.setVisible(true);

    });


  }

  private JPanel createTab(TAB t){

    JPanel panel = new JPanel();

    switch (t){
      case TAB_BUCATARIE: panel.add(new JButton("test"));
      break;
      case TAB_DORMITOR: panel.add(new JButton("dormitor"));
    }

    return panel;

  }

}
