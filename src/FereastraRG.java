import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class FereastraRG {

  final int WIDTH = 1200;
  final int HEIGHT = 600;
  final int TAB_HEIGHT = 30;

  final int BORDER = 100;
  final int GAP = 10;

  final int DIALOG_WIDTH = 700;
  final int DIALOG_HEIGHT = 400;

  enum ConditieDormitor {
    PAT, DULAPURI, BALCON, TV, TEMPERATURA
  }

  enum ConditieBucatarie {
    LOCURI, CAFEA, HOTA, ARZATOARE, BLAT
  }



  enum TAB {
    TAB_DORMITOR, TAB_BUCATARIE
  }

  TAB activ = TAB.TAB_DORMITOR;

  Font font = new Font(Font.SANS_SERIF, Font.BOLD, 15);
  Font font_mare = new Font(Font.SANS_SERIF, Font.PLAIN, 25);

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
      String s = ( t == TAB.TAB_BUCATARIE) ? MainRG.getBucatariiString() : MainRG.getDormitoareString();
      text.setText(s);
    });

    size = btnFiltru.getPreferredSize();
    btnFiltru.setBounds(WIDTH - size.width - 50 - offset, 20+gap, size.width, size.height);

    btnFiltru.addActionListener( t == TAB.TAB_DORMITOR ? JDialogDormitor(text) : JDialogBucatarie());
    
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


  private ActionListener JDialogDormitor(JTextArea text){
    return e -> {

      int border = BORDER/4;
      int H; // pt inaltimea pt lbl si rasp
      Rectangle rect = new Rectangle();

      JDialog dialog = new JDialog(f, "Alegere Filtre", true);
      dialog.setSize(DIALOG_WIDTH, DIALOG_HEIGHT);
      dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
      dialog.setLayout(null);

      JLabel lbl;
      int width, height;

      JComboBox<String> pat = new JComboBox<>();
      JTextField nrDulap = new JTextField();
      ButtonGroup balcon = new ButtonGroup();
      ButtonGroup tv = new ButtonGroup();
      JTextField temp = new JTextField();

      //conditie 1
      lbl = new JLabel("Tip pat: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, border, width, height);

      pat.addItem("-");
      for(String tipPat : MainRG.paturi)
        pat.addItem(tipPat);

      pat.setFont(font_mare);
      pat.setBounds(border+width+GAP, border, pat.getPreferredSize().width, pat.getPreferredSize().height);

      dialog.add(pat);
      dialog.add(lbl);

      //conditie 2
      lbl = new JLabel("Numar dulapuri: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, border+height+GAP*2, width, height);

      nrDulap.setFont(font_mare);
      nrDulap.setBounds(border+width+GAP, border+height+GAP*2, nrDulap.getPreferredSize().width+120, nrDulap.getPreferredSize().height);

      JLabel errDulap = new JLabel("*Introduceti un numar valid! ( >0 ) ");
      errDulap.setFont(font);
      errDulap.setForeground(Color.RED);
      errDulap.setBounds(nrDulap.getX()+nrDulap.getWidth()+GAP, border+height+GAP*2, errDulap.getPreferredSize().width, errDulap.getPreferredSize().height);
      errDulap.setVisible(false);

      dialog.add(nrDulap);
      dialog.add(lbl);
      dialog.add(errDulap);


      //conditie 3
      H = border+(height+GAP*2)*2;
      lbl = new JLabel("Balcon: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, H, width, height);

      JRadioButton balcon_da = new JRadioButton("Da");
      balcon_da.setFont(font_mare);
      rect = new Rectangle(border+width+GAP, H, balcon_da.getPreferredSize().width, balcon_da.getPreferredSize().height);
      balcon_da.setBounds( rect );

      JRadioButton balcon_nu = new JRadioButton("Nu");
      balcon_nu.setFont(font_mare);
      rect = new Rectangle(border+width+GAP+balcon_da.getPreferredSize().width+GAP, H, balcon_nu.getPreferredSize().width, balcon_nu.getPreferredSize().height);
      balcon_nu.setBounds(rect);

      //Adaugare in group
      balcon.add(balcon_da);
      balcon.add(balcon_nu);

      dialog.add(lbl);
      dialog.add(balcon_da);
      dialog.add(balcon_nu);

      //conditie 4
      H = border+(height+GAP*2)*3;
      lbl = new JLabel("TV: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, H, width, height);

      JRadioButton tv_da = new JRadioButton("Da");
      tv_da.setFont(font_mare);
      rect = new Rectangle(border+width+GAP, H, tv_da.getPreferredSize().width, tv_da.getPreferredSize().height);
      tv_da.setBounds( rect );

      JRadioButton tv_nu = new JRadioButton("Nu");
      tv_nu.setFont(font_mare);
      rect = new Rectangle(border+width+GAP+tv_da.getPreferredSize().width+GAP, H, tv_nu.getPreferredSize().width, tv_nu.getPreferredSize().height);
      tv_nu.setBounds(rect);

      //Adaugare in group
      tv.add(tv_da);
      tv.add(tv_nu);

      dialog.add(lbl);
      dialog.add(tv_da);
      dialog.add(tv_nu);

      //conditie 5
      H = border+(height+GAP*2)*4;
      lbl = new JLabel("Temperatura preferata: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, H, width, height);

      temp.setFont(font_mare);
      temp.setBounds(border+width+GAP, H, temp.getPreferredSize().width+120, temp.getPreferredSize().height);

      JLabel errTemp = new JLabel("*Introduceti un numar valid! [ 18-24 ] ");
      errTemp.setFont(font);
      errTemp.setForeground(Color.RED);
      errTemp.setBounds(temp.getX()+temp.getWidth()+GAP, H, errTemp.getPreferredSize().width, errTemp.getPreferredSize().height);
      errTemp.setVisible(false);

      dialog.add(temp);
      dialog.add(lbl);
      dialog.add(errTemp);


      JButton resetare = new JButton("Resetare");
      resetare.setFont(font);
      width = resetare.getPreferredSize().width;
      height = resetare.getPreferredSize().height;
      resetare.setBounds(DIALOG_WIDTH-border-width,border, width, height );

      resetare.addActionListener(ev -> {
        pat.setSelectedIndex(0);
        nrDulap.setText("");
        balcon.clearSelection();
        tv.clearSelection();
        temp.setText("");

        errDulap.setVisible(false);
        errTemp.setVisible(false);
      });

      dialog.add(resetare);



      JButton aplica = new JButton("Aplica");
      aplica.setFont(font);
      width = aplica.getPreferredSize().width;
      height = aplica.getPreferredSize().height;
      aplica.setBounds(DIALOG_WIDTH-border-width,DIALOG_HEIGHT-border-height, width, height );

      aplica.addActionListener( ev -> {

        ArrayList<ConditieDormitor> conditii = new ArrayList<>();

        //c1
        if(!pat.getSelectedItem().equals("-"))
          conditii.add(ConditieDormitor.PAT);

        //c2
        int valDulap=-1;
        if(!nrDulap.getText().isEmpty())
          try {
            valDulap = Integer.parseInt(nrDulap.getText());
            if(valDulap <= 0)
              throw(new Exception());
            conditii.add(ConditieDormitor.DULAPURI);
            errDulap.setVisible(false);
          }catch(Exception ex){
            errDulap.setVisible(true);
            return;
          }

        //c3
        if(balcon.getSelection() != null )
          conditii.add(ConditieDormitor.BALCON);

        //c4
        if(tv.getSelection() != null )
          conditii.add(ConditieDormitor.TV);

        //c5
        int valTemp=-1;
        if(!temp.getText().isEmpty())
          try{
            valTemp = Integer.parseInt(temp.getText());
            if(valTemp < 18 || valTemp > 24)
              throw(new Exception());
            conditii.add(ConditieDormitor.TEMPERATURA);
            errTemp.setVisible(false);
          }catch(Exception ex){
            errTemp.setVisible(true);
            return;
          }

        ArrayList<Dormitor> dormitoare = MainRG.getDormitoare();
        StringBuffer s = new StringBuffer();
        s.append("===VECTOR DORMITOARE FILTRAT===\n");
        
        for(Dormitor d : dormitoare){
          boolean ok = true;
          for(ConditieDormitor c : conditii){
            switch (c){
              case PAT:
                if(!d.getTipPat().equals(pat.getSelectedItem()))
                  ok=false;
                break;
              case DULAPURI:
                if(d.getNrDulapuri() != valDulap)
                  ok=false;
                break;
              case BALCON:
                boolean val = balcon_da.isSelected();
                if(!d.areBalcon() == val)
                  ok=false;
                break;
              case TV:
                boolean val2 = tv_da.isSelected();
                if(!d.areTelevizor() == val2)
                  ok=false;
                break;
              case TEMPERATURA:
                if(d.getTemperaturaPreferata() != valTemp )
                  ok=false;
                break;
            }
            if(!ok)
              break;
          }
          if(ok){
            s.append("Dormitor #" + dormitoare.indexOf(d) + "\n");
            s.append(d.toString() + "\n");
          }

        }

        // StringBuffer.equals(String) => always false
        if(s.toString().equals("===VECTOR DORMITOARE FILTRAT===\n"))
          s = new StringBuffer("Nu exista Dormitoare care satisfac aceste conditii!");
        
        text.setText(s.toString());

        dialog.dispose();

      });
      dialog.add(aplica);

      dialog.setVisible(true);
    };
  }

  private ActionListener JDialogBucatarie(){
    return e -> {

    };
  }
}
