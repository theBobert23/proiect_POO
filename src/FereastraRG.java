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
  final int DIALOG_HEIGHT2 = 900;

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
  Font font_mediu = new Font(Font.SANS_SERIF, Font.BOLD, 20);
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

    btnModifica.addActionListener( JDialogModifica(t) );

    //pt aliniere cu scrollpane si btn afis
    int offset = 4;

    size = btnAfis.getPreferredSize();
    btnAfis.setBounds(50-offset, 20+gap, size.width, size.height);

    btnAfis.addActionListener( e -> {
      String s = ( t == TAB.TAB_BUCATARIE) ? MainRG.getBucatariiString() : MainRG.getDormitoareString();
      text.setText(s);
    });

    size = btnFiltru.getPreferredSize();
    btnFiltru.setBounds(WIDTH - size.width - 50 - offset, 20+gap, size.width, size.height);

    btnFiltru.addActionListener( t == TAB.TAB_DORMITOR ? JDialogFiltruDormitor(text) : JDialogFiltruBucatarie(text));
    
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

    return panel;

  }


  private ActionListener JDialogFiltruDormitor(JTextArea text){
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

        boolean invalid = false;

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
            invalid = true;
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
            invalid = true;
          }

        if( invalid )
          return;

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

  private ActionListener JDialogFiltruBucatarie(JTextArea text){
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

      JTextField locuri = new JTextField();
      JTextField cafea = new JTextField();
      ButtonGroup hota = new ButtonGroup();
      JComboBox<String> arzatoare = new JComboBox<>();
      JComboBox<String> blat = new JComboBox<>();


      //conditie 1
      lbl = new JLabel("Numar locuri: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, border, width, height);
      
      locuri.setFont(font_mare);
      locuri.setBounds(border+width+GAP, border, locuri.getPreferredSize().width+120, locuri.getPreferredSize().height);

      JLabel errLocuri = new JLabel("*Valoare invalida! ( >0 )");
      errLocuri.setFont(font);
      errLocuri.setForeground(Color.RED);
      errLocuri.setBounds(locuri.getX()+locuri.getWidth()+GAP, border, errLocuri.getPreferredSize().width, errLocuri.getPreferredSize().height);
      errLocuri.setVisible(false);

      dialog.add(lbl);
      dialog.add(locuri);
      dialog.add(errLocuri);

      //conditie 2
      lbl = new JLabel("Cantitate cafea: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, border+height+GAP*2, width, height);

      cafea.setFont(font_mare);
      cafea.setBounds(border+width+GAP, border+height+GAP*2, cafea.getPreferredSize().width+120, cafea.getPreferredSize().height);

      JLabel errCafea = new JLabel("*Valoare invalida! ( >0 ) ");
      errCafea.setFont(font);
      errCafea.setForeground(Color.RED);
      errCafea.setBounds(cafea.getX()+cafea.getWidth()+GAP, border+height+GAP*2, errCafea.getPreferredSize().width, errCafea.getPreferredSize().height);
      errCafea.setVisible(false);

      dialog.add(cafea);
      dialog.add(lbl);
      dialog.add(errCafea);

      //conditie 3
      H = border+(height+GAP*2)*2;
      lbl = new JLabel("Hota: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, H, width, height);

      JRadioButton hota_da = new JRadioButton("Da");
      hota_da.setFont(font_mare);
      rect = new Rectangle(border+width+GAP, H, hota_da.getPreferredSize().width, hota_da.getPreferredSize().height);
      hota_da.setBounds( rect );

      JRadioButton hota_nu = new JRadioButton("Nu");
      hota_nu.setFont(font_mare);
      rect = new Rectangle(border+width+GAP+hota_da.getPreferredSize().width+GAP, H, hota_nu.getPreferredSize().width, hota_nu.getPreferredSize().height);
      hota_nu.setBounds(rect);

      //Adaugare in group
      hota.add(hota_da);
      hota.add(hota_nu);

      dialog.add(lbl);
      dialog.add(hota_da);
      dialog.add(hota_nu);

      //conditie 4
      H = border+(height+GAP*2)*3;
      lbl = new JLabel("Numar arzatoare: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, H, width, height);

      arzatoare.addItem("-");
      for(int i=1; i<=4; i++)
        arzatoare.addItem("" + i);
      arzatoare.setFont(font_mare);
      arzatoare.setBounds(border+width+GAP, H, arzatoare.getPreferredSize().width, arzatoare.getPreferredSize().height);

      dialog.add(lbl);
      dialog.add(arzatoare);

      //conditie 5
      H = border+(height+GAP*2)*4;
      lbl = new JLabel("Tip blat: ");
      lbl.setFont(font_mare);
      width = lbl.getPreferredSize().width;
      height = lbl.getPreferredSize().height;
      lbl.setBounds(border, H, width, height);

      blat.addItem("-");
      for(String b : MainRG.blaturi)
        blat.addItem(b);
      blat.setFont(font_mare);
      blat.setBounds(border+width+GAP, H, blat.getPreferredSize().width, blat.getPreferredSize().height);

      dialog.add(lbl);
      dialog.add(blat);

      JButton resetare = new JButton("Resetare");
      resetare.setFont(font);
      width = resetare.getPreferredSize().width;
      height = resetare.getPreferredSize().height;
      resetare.setBounds(DIALOG_WIDTH-border-width,border, width, height );

      resetare.addActionListener(ev -> {
        locuri.setText("");
        cafea.setText("");
        hota.clearSelection();
        arzatoare.setSelectedIndex(0);
        blat.setSelectedIndex(0);

        errLocuri.setVisible(false);
        errCafea.setVisible(false);
      });

      dialog.add(resetare);

      JButton aplica = new JButton("Aplica");
      aplica.setFont(font);
      width = aplica.getPreferredSize().width;
      height = aplica.getPreferredSize().height;
      aplica.setBounds(DIALOG_WIDTH-border-width,DIALOG_HEIGHT-border-height, width, height );

      aplica.addActionListener( ev -> {

        ArrayList<ConditieBucatarie> conditii = new ArrayList<>();

        // Daca iese din primul break, nu mai actualizeaza al doileam mesaj de eroare
        boolean invalid = false;

        //c1
        int valLocuri=-1;
        if(!locuri.getText().isEmpty())
          try{
            valLocuri = Integer.parseInt(locuri.getText());
            if(valLocuri <= 0)
              throw(new Exception());
            conditii.add(ConditieBucatarie.LOCURI);
            errLocuri.setVisible(false);
          }catch(Exception ex){
            errLocuri.setVisible(true);
            invalid = true;
          }

        //c2
        int valCafea=-1;
        if(!cafea.getText().isEmpty())
          try {
            valCafea = Integer.parseInt(cafea.getText());
            if(valCafea <= 0)
              throw(new Exception());
            conditii.add(ConditieBucatarie.CAFEA);
            errCafea.setVisible(false);
          }catch(Exception ex){
            errCafea.setVisible(true);
            invalid = true;
          }

        //c3
        boolean valHota=false;
        if(hota.getSelection() != null){
          conditii.add(ConditieBucatarie.HOTA);
          valHota = hota_da.isSelected();
        }

        //c4
        if(arzatoare.getSelectedIndex() != 0 )
          conditii.add(ConditieBucatarie.ARZATOARE);

        //c5
        if(blat.getSelectedIndex() != 0)
          conditii.add(ConditieBucatarie.BLAT);

        if(invalid)
          return;

        ArrayList<Bucatarie> bucatarii = MainRG.getBucatarii();
        StringBuffer s = new StringBuffer();
        s.append("===VECTOR BUCATARII FILTRAT===\n");
        
        for(Bucatarie b : bucatarii){
          boolean ok = true;
          for(ConditieBucatarie c : conditii){
            switch (c){
              case LOCURI:
                if( b.getLocuriMasa() != valLocuri )
                  ok=false;
                break;
              case CAFEA:
                if( b.getCantCafea() != valCafea )
                  ok=false;
                break;
              case HOTA:
                if( b.areHota() != valHota )
                  ok=false;
                break;
              case ARZATOARE:
                if ( b.getNrArzatoare() != Integer.parseInt(arzatoare.getSelectedItem().toString()) )
                  ok=false;
                break;
              case BLAT:
                if( !b.getTipBlat().equals(blat.getSelectedItem()))
                  ok=false;
                break;
            }
            if(!ok)
              break;
          }
          if(ok){
            s.append("Bucatarie #" + bucatarii.indexOf(b) + "\n");
            s.append(b.toString() + "\n");
          }

        }

        // StringBuffer.equals(String) => always false
        if(s.toString().equals("===VECTOR BUCATARII FILTRAT===\n"))
          s = new StringBuffer("Nu exista Bucatarii care satisfac aceste conditii!");
        
        text.setText(s.toString());

        dialog.dispose();

      });
      dialog.add(aplica);

      dialog.setVisible(true);
    };
  }

  private ActionListener JDialogModifica(TAB t){
    return e -> {

      int border = BORDER/3;

      // h pt panel sus
      int H=300;
      int width, height;
      Rectangle rect;

      JDialog dialog = new JDialog(f, "Modifica vectorul " + ((t==TAB.TAB_BUCATARIE) ? "bucatarie" : "dormitoare"), true);
      dialog.setSize(DIALOG_WIDTH, DIALOG_HEIGHT2);
      dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
      dialog.setLayout(null);

      rect =  new Rectangle(border, border, DIALOG_WIDTH-border*2, H);
      dialog.add((t==TAB.TAB_DORMITOR) ? getPanelDormitor(rect) : getPanelBucatarie(rect));

      JPanel fundalSterge = new JPanel();
      Dimension d = new Dimension((DIALOG_WIDTH-2*border)/2+50, DIALOG_HEIGHT2-border*2-H-GAP);
      fundalSterge.setBounds(new Rectangle(new Point(DIALOG_WIDTH/2-d.width/2, border+H+GAP), d));
      fundalSterge.setBackground(new Color(230, 116, 116));

      fundalSterge.setLayout(null);

      //afisarea vec pt stergere
      ArrayList<JCheckBox> grup = new ArrayList<>();
      JPanel vecList = new JPanel();
      vecList.setLayout(new BoxLayout(vecList, BoxLayout.Y_AXIS));

      ArrayList<Dormitor> vec = MainRG.getDormitoare();
      for(int i = 0; i < vec.size(); i++){
        JCheckBox btn = new JCheckBox("Dormitor #" + i);
        btn.setFont(font_mediu);
        btn.setBounds(20, 20+i*30, btn.getPreferredSize().width, btn.getPreferredSize().height);
        grup.add(btn);
        vecList.add(btn);
      }

      JScrollPane scroll = new JScrollPane(vecList);
      width = fundalSterge.getPreferredSize().width-40;
      height = fundalSterge.getPreferredSize().height-40-50;
      scroll.setPreferredSize(new Dimension(width, height));
      scroll.setBounds(20,20, width, height);

      fundalSterge.add(scroll);

      JButton sterge = new JButton("Sterge");
      width = sterge.getPreferredSize().width;
      height = sterge.getPreferredSize().height;
      sterge.setBounds(fundalSterge.getWidth()/2-width/2, scroll.getPreferredSize().height+40 , width, height);

      sterge.addActionListener( ev -> {

        for (int i = grup.size() - 1; i >= 0; i--) 
            if (grup.get(i).isSelected()) 
              vec.remove(i);

        vecList.removeAll();
        grup.clear();

        for (int i = 0; i < vec.size(); i++) {
          JCheckBox btn = (t == TAB.TAB_BUCATARIE) ? new JCheckBox("Bucatarie #" + i) : new JCheckBox("Dormitor #" + i);
          btn.setFont(font_mediu);
          grup.add(btn);
          vecList.add(btn);
        }

         
        vecList.revalidate();
        vecList.repaint();

      });

      fundalSterge.add(sterge);

      dialog.add(fundalSterge);
      
      JButton gata = new JButton("Gata");
      gata.setFont(font_mare);
      width = gata.getPreferredSize().width;
      height = gata.getPreferredSize().height;
      gata.setBounds(DIALOG_WIDTH-border-width, DIALOG_HEIGHT2-border-height, width, height);

      gata.addActionListener( ev -> {
        dialog.dispose();
      });

      dialog.add(gata);

      dialog.setVisible(true);
    };
  }

  private JPanel getPanelDormitor(Rectangle bounds){
    JPanel panel = new JPanel();

    JLabel lbl;
    // Valori
    JComboBox<String> pat = new JComboBox<>();
    JTextField nrDulap = new JTextField();
    ButtonGroup balcon = new ButtonGroup();
    JRadioButton balcon_da = new JRadioButton("Da"), balcon_nu = new JRadioButton("Nu");
    ButtonGroup tv = new ButtonGroup();
    JRadioButton tv_da = new JRadioButton("Da"), tv_nu = new JRadioButton("Nu");
    JTextField temp = new JTextField();

    // Asteriscuri roșii (ascunse inițial)
    JLabel errPat = creeazaAsterisc();
    JLabel errNrDulap = creeazaAsterisc();
    JLabel errBalcon = creeazaAsterisc();
    JLabel errTv = creeazaAsterisc();
    JLabel errTemp = creeazaAsterisc();

    panel.setBounds(bounds);
    panel.setBackground(new Color(200, 200, 200));
    panel.setLayout(new FlowLayout());

    // 1. Tip pat
    pat.addItem("-");
    for (String tipPat : MainRG.paturi)
        pat.addItem(tipPat);

    lbl = new JLabel("Tip pat: ");
    lbl.setFont(font_mediu);
    pat.setFont(font_mediu);

    panel.add(lbl);
    panel.add(pat);
    panel.add(errPat);
    panel.add(new JLabel("|"));

    // 2. Nr dulapuri
    lbl = new JLabel("Nr dulapuri: ");
    lbl.setFont(font_mediu);
    nrDulap.setFont(font_mediu);
    nrDulap.setPreferredSize(new Dimension(70, lbl.getPreferredSize().height));

    panel.add(lbl);
    panel.add(nrDulap);
    panel.add(errNrDulap);
    panel.add(new JLabel("|"));

    // 3. Balcon (pe aceeași linie)
    JPanel panelBalcon = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
    panelBalcon.setOpaque(false);

    lbl = new JLabel("Balcon? ");
    lbl.setFont(font_mediu);
    balcon_da.setFont(font_mediu);
    balcon_nu.setFont(font_mediu);
    balcon_da.setOpaque(false);
    balcon_nu.setOpaque(false);

    balcon.add(balcon_da);
    balcon.add(balcon_nu);

    panelBalcon.add(lbl);
    panelBalcon.add(balcon_da);
    panelBalcon.add(balcon_nu);
    panelBalcon.add(errBalcon);

    panel.add(panelBalcon);
    panel.add(new JLabel("|"));

    // 4. TV (pe aceeași linie)
    JPanel panelTv = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
    panelTv.setOpaque(false);

    lbl = new JLabel("TV? ");
    lbl.setFont(font_mediu);
    tv_da.setFont(font_mediu);
    tv_nu.setFont(font_mediu);
    tv_da.setOpaque(false);
    tv_nu.setOpaque(false);

    tv.add(tv_da);
    tv.add(tv_nu);

    panelTv.add(lbl);
    panelTv.add(tv_da);
    panelTv.add(tv_nu);
    panelTv.add(errTv);

    panel.add(panelTv);
    panel.add(new JLabel("|"));

    // 5. Temperatura
    lbl = new JLabel("Temperatura: ");
    lbl.setFont(font_mediu);
    temp.setFont(font_mediu);
    temp.setPreferredSize(new Dimension(70, lbl.getPreferredSize().height));

    panel.add(lbl);
    panel.add(temp);
    panel.add(errTemp);
    panel.add(new JLabel("|"));

    // Buton + mesaje dedesubt
    JPanel panelButon = new JPanel(new GridLayout(3, 1));
    panelButon.setOpaque(false);

    JButton btnCreeaza = new JButton("Creeaza");
    btnCreeaza.setFont(font_mediu);

    JLabel lblEroare = new JLabel("Eroare", SwingConstants.CENTER);
    lblEroare.setFont(font_mediu);
    lblEroare.setForeground(Color.RED);
    lblEroare.setVisible(false);

    JLabel lblSucces = new JLabel("Obiect creat cu succes!", SwingConstants.CENTER);
    lblSucces.setFont(font_mediu);
    lblSucces.setForeground(new Color(0, 150, 0));
    lblSucces.setVisible(false);

    panelButon.add(btnCreeaza);
    panelButon.add(lblEroare);
    panelButon.add(lblSucces);
    panel.add(panelButon);

    // Validare și creare obiect la click
    btnCreeaza.addActionListener(e -> {
        boolean areEroare = false;
        int valNrDulap = 0;
        double valTemp = 0; // schimbă în int dacă în clasa Dormitor e int

        // 1. Verificare Tip pat
        if (pat.getSelectedIndex() == 0) {
            errPat.setVisible(true);
            areEroare = true;
        } else {
            errPat.setVisible(false);
        }

        // 2. Verificare Nr dulapuri (> 0)
        try {
            valNrDulap = Integer.parseInt(nrDulap.getText().trim());
            if (valNrDulap <= 0) throw new NumberFormatException();
            errNrDulap.setVisible(false);
        } catch (NumberFormatException ex) {
            errNrDulap.setVisible(true);
            areEroare = true;
        }

        // 3. Verificare Balcon
        if (!balcon_da.isSelected() && !balcon_nu.isSelected()) {
            errBalcon.setVisible(true);
            areEroare = true;
        } else {
            errBalcon.setVisible(false);
        }

        // 4. Verificare TV
        if (!tv_da.isSelected() && !tv_nu.isSelected()) {
            errTv.setVisible(true);
            areEroare = true;
        } else {
            errTv.setVisible(false);
        }

        // 5. Verificare Temperatura (> 0)
        try {
            valTemp = Double.parseDouble(temp.getText().trim());
            if (valTemp <= 0) throw new NumberFormatException();
            errTemp.setVisible(false);
        } catch (NumberFormatException ex) {
            errTemp.setVisible(true);
            areEroare = true;
        }

        lblEroare.setVisible(areEroare);
        lblSucces.setVisible(!areEroare);

        if (!areEroare) {
            String tipPat = (String) pat.getSelectedItem();
            boolean areBalcon = balcon_da.isSelected();
            boolean areTv = tv_da.isSelected();

            // Verifică ordinea parametrilor din constructorul clasei Dormitor și numele listei/fișierului:
            MainRG.dormitoare.add(new Dormitor(tipPat, valNrDulap, areBalcon, areTv, valTemp));
            MainRG.updateFisier("dormitoare.txt");

            // Resetare câmpuri
            pat.setSelectedIndex(0);
            nrDulap.setText("");
            balcon.clearSelection();
            tv.clearSelection();
            temp.setText("");
        }
    });

    return panel;
  }

  private JPanel getPanelBucatarie(Rectangle bounds) {
    JPanel panel = new JPanel();

    JLabel lbl;
    // Valori
    JTextField locuri = new JTextField();
    JTextField cafea = new JTextField();
    ButtonGroup hota = new ButtonGroup();
    JRadioButton hota_da = new JRadioButton("Da"), hota_nu = new JRadioButton("Nu");
    JComboBox<String> arzatoare = new JComboBox<>();
    JComboBox<String> blat = new JComboBox<>();

    // Asteriscuri roșii (ascunse inițial)
    JLabel errLocuri = creeazaAsterisc();
    JLabel errCafea = creeazaAsterisc();
    JLabel errHota = creeazaAsterisc();
    JLabel errArzatoare = creeazaAsterisc();
    JLabel errBlat = creeazaAsterisc();

    panel.setBounds(bounds);
    panel.setBackground(new Color(200, 200, 200));
    panel.setLayout(new FlowLayout());

    // 1. Locuri la masa
    lbl = new JLabel("Locuri la masa: ");
    lbl.setFont(font_mediu);
    locuri.setFont(font_mediu);
    locuri.setPreferredSize(new Dimension(70, lbl.getPreferredSize().height));

    panel.add(lbl);
    panel.add(locuri);
    panel.add(errLocuri);
    panel.add(new JLabel("|"));

    // 2. Cantitate cafea
    lbl = new JLabel("Cantitate cafea: ");
    lbl.setFont(font_mediu);
    cafea.setFont(font_mediu);
    cafea.setPreferredSize(new Dimension(70, lbl.getPreferredSize().height));

    panel.add(lbl);
    panel.add(cafea);
    panel.add(errCafea);
    panel.add(new JLabel("|"));

    // 3. Hota
    JPanel panelHota = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
    panelHota.setOpaque(false);

    lbl = new JLabel("Hota? ");
    lbl.setFont(font_mediu);
    hota_da.setFont(font_mediu);
    hota_nu.setFont(font_mediu);
    hota_da.setOpaque(false);
    hota_nu.setOpaque(false);

    hota.add(hota_da);
    hota.add(hota_nu);

    panelHota.add(lbl);
    panelHota.add(hota_da);
    panelHota.add(hota_nu);
    panelHota.add(errHota);

    panel.add(panelHota);
    panel.add(new JLabel("|"));

    // 4. Arzatoare
    arzatoare.addItem("-");
    for (int i = 1; i <= 4; i++)
        arzatoare.addItem("" + i);
    lbl = new JLabel("Arzatoare: ");
    lbl.setFont(font_mediu);
    arzatoare.setFont(font_mediu);

    panel.add(lbl);
    panel.add(arzatoare);
    panel.add(errArzatoare);
    panel.add(new JLabel("|"));

    // 5. Blat
    blat.addItem("-");
    for (String b : MainRG.blaturi)
        blat.addItem(b);
    lbl = new JLabel("Blat: ");
    lbl.setFont(font_mediu);
    blat.setFont(font_mediu);

    panel.add(lbl);
    panel.add(blat);
    panel.add(errBlat);
    panel.add(new JLabel("|"));

    // Buton + mesaj de eroare dedesubt
    JPanel panelButon = new JPanel(new GridLayout(2, 1));
    panelButon.setOpaque(false);

    JButton btnFiltreaza = new JButton("Creeaza");
    btnFiltreaza.setFont(font_mediu);

    JLabel lblEroare = new JLabel("Eroare", SwingConstants.CENTER);
    lblEroare.setFont(font_mediu);
    lblEroare.setForeground(Color.RED);
    lblEroare.setVisible(false);

    JLabel lblSucces = new JLabel("Obiect creat cu succes!", SwingConstants.CENTER);
    lblSucces.setFont(font_mediu);
    lblSucces.setForeground(new Color(0, 150, 0));
    lblSucces.setVisible(false);

    panelButon.add(btnFiltreaza);
    panelButon.add(lblEroare);
    panelButon.add(lblSucces);
    panel.add(panelButon);

    // Validare și creare obiect la click
    btnFiltreaza.addActionListener(e -> {
        boolean areEroare = false;
        int valLocuri = 0;
        int valCafea = 0; 
        
      try {
            valLocuri = Integer.parseInt(locuri.getText().trim());
            if (valLocuri <= 0) throw new NumberFormatException();
            errLocuri.setVisible(false);
        } catch (NumberFormatException ex) {
            errLocuri.setVisible(true);
            areEroare = true;
            lblSucces.setVisible(false);
        }

        try {
            valCafea = Integer.parseInt(cafea.getText().trim());
            if (valCafea <= 0) throw new NumberFormatException();
            errCafea.setVisible(false);
        } catch (NumberFormatException ex) {
            errCafea.setVisible(true);
            areEroare = true;
            lblSucces.setVisible(false);
        }

        if (!hota_da.isSelected() && !hota_nu.isSelected()) {
            errHota.setVisible(true);
            areEroare = true;
            lblSucces.setVisible(false);
        } else {
            errHota.setVisible(false);
        }

        if (arzatoare.getSelectedIndex() == 0) {
            errArzatoare.setVisible(true);
            areEroare = true;
            lblSucces.setVisible(false);
        } else {
            errArzatoare.setVisible(false);
        }

        if (blat.getSelectedIndex() == 0) {
            errBlat.setVisible(true);
            areEroare = true;
            lblSucces.setVisible(false);
        } else {
            errBlat.setVisible(false);
        }

        lblEroare.setVisible(areEroare);

        if (!areEroare) {
            boolean areHota = hota_da.isSelected();
            int nrArzatoare = Integer.parseInt((String) arzatoare.getSelectedItem());
            String tipBlat = (String) blat.getSelectedItem();

            MainRG.bucatarii.add(new Bucatarie(valLocuri, valCafea, areHota, nrArzatoare, tipBlat));
            MainRG.updateFisier("bucatarii.txt");

            lblSucces.setVisible(true);

            // Resetare câmpuri
            locuri.setText("");
            cafea.setText("");
            hota.clearSelection();
            arzatoare.setSelectedIndex(0);
            blat.setSelectedIndex(0);

        }
    });

    return panel;
}

  private JLabel creeazaAsterisc() {
      JLabel ast = new JLabel("*");
      ast.setFont(font_mediu);
      ast.setForeground(Color.RED);
      ast.setVisible(false);
      return ast;
  }
  


}
