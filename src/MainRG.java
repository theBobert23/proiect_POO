import java.util.ArrayList;
import java.util.Arrays; // pt Arrays.asList()
import java.util.Scanner;

public class MainRG {

    enum ConditieDormitor {
        PAT, DULAPURI, BALCON, TV, TEMPERATURA, NUL  
    }

    enum ConditieBucatarie {
        LOCURI, CAFEA, HOTA, ARZATOARE, BLAT, NUL  
    }

    enum Tip { DORMITOR, BUCATARIE }

    // VAR PT FILTRE
    private static int FnrDulapuri, Ftemp;
    private static String Fpat;
    private static boolean Ftv, Fbalcon;

    private static int Flocuri, Fcafea, Farzatoare;
    private static boolean Fhota;
    private static String Fblat;

    
    static ArrayList<Dormitor> dormitoare = new ArrayList<>();
    static ArrayList<Bucatarie> bucatarii = new ArrayList<>();
    
    static ArrayList<String> blaturi = new ArrayList<>(Arrays.asList("granit", "lemn", "cuart", "laminat"));

    public static void main(String[] args) {
        

        Camera c1 = new Camera(),
            c2 = new Camera(4.5, 3.5, 2, 3, false, "galbeni", "0001"),
            c3 = new Camera(2, 3, 1.8, 3, true, "albi", "1234"),
            c4 = new Camera(2, 2, 2, 1, false, "rosii", "4321");


        dormitoare.add(new Dormitor());
        dormitoare.add(new Dormitor(c1, "matrimonial", 2, true, true, 21.5));
        dormitoare.add(new Dormitor(c2, "single", 1, false, false, 20.0));
        dormitoare.add(new Dormitor(c3, "king-size", 3, true, true, 22.0));
        dormitoare.add(new Dormitor(dormitoare.get(1)));
        dormitoare.add(new Dormitor(c1, "matrimonial", 2, false, true, 21.0));
        dormitoare.add(new Dormitor(c4, "single", 1, true, false, 19.5));
        dormitoare.add(new Dormitor(dormitoare.get(0)));
        dormitoare.add(new Dormitor(dormitoare.get(3)));
        dormitoare.add(new Dormitor(c2, "single", 1, false, true, 20.5));


        for(Dormitor dormitor : dormitoare){
            if(dormitor.areBalcon())
                dormitor.setTelevizor(false);
        }

        bucatarii.add(new Bucatarie());
        bucatarii.add(new Bucatarie(c2, 6, 500, true, 4, "granit"));
        bucatarii.add(new Bucatarie(c3, 2, 100, true, 2, "laminat"));
        bucatarii.add(new Bucatarie(bucatarii.get(1)));
        bucatarii.add(new Bucatarie(c2, 8, 1000, true, 5, "cuart"));
        bucatarii.add(new Bucatarie(bucatarii.get(2)));
        bucatarii.add(new Bucatarie(bucatarii.get(4)));
        bucatarii.add(new Bucatarie(c1, 4, 250, false, 4, "lemn"));
        bucatarii.add(new Bucatarie(c4, 6, 400, true, 4, "marmura"));
        bucatarii.add(new Bucatarie(c2, 2, 50, false, 2, "laminat"));

//      // Afisare dormitoare
//      System.out.println("=== LISTA DORMITOARE ===");
//      for (int i = 0; i < dormitoare.size(); i++) {
//          System.out.println("\nDormitor #" + (i + 1));
//          System.out.println(dormitoare.get(i));
//      }
//
//      // Afisare bucatarii
//      System.out.println("\n=== LISTA BUCATARII ===");
//      for (int i = 0; i < bucatarii.size(); i++) {
//          System.out.println("\nBucatarie #" + (i + 1));
//          System.out.println(bucatarii.get(i));
//      }

        FereastraRG f = new FereastraRG();
        
        //alegeTerminal();
    }
    
    public static void alegeTerminal(){

        Scanner scanner = new Scanner(System.in);
        int rasp = 0;

        System.out.println("Alege prima conditie pt filtrarea Dormitoarelor:\n1: Tip pat.\n2: Numar dulapuri. \n3: TV. \n4: Balcon. \n5: Temperatura.");
        rasp = scanner.nextInt();
        while(rasp < 0 || rasp > 5){
            System.out.println("valoare invalida. Alegeti din intervalul [1, 5].");
            rasp = scanner.nextInt();
        }

        ConditieDormitor c1 = preluareConditie(rasp, scanner);

        System.out.println("Alege a doua conditie pt filtrarea Dormitoarelor:\n1: Tip pat.\n2: Numar dulapuri. \n3: TV. \n4: Balcon. \n5: Temperatura.");
        rasp = scanner.nextInt();
        while(rasp < 0 || rasp > 5){
            System.out.println("valoare invalida. Alegeti din intervalul [1, 5].");
            rasp = scanner.nextInt();
        }

        ConditieDormitor c2 = preluareConditie(rasp, scanner);

        afisareFiltrata(dormitoare, c1, c2);


        System.out.println("Alege prima conditie pt filtrarea Bucatariilor:\n1: Numar locuri la masa.\n2: Cantitate cafea. \n3: Hota. \n4: Numar arzatoare. \n5: Tip blat.");
        rasp = scanner.nextInt();
        while(rasp < 0 || rasp > 5){
            System.out.println("valoare invalida. Alegeti din intervalul [1, 5].");
            rasp = scanner.nextInt();
        }

        ConditieBucatarie c3 = preluareConditie(scanner, rasp);

        System.out.println("Alege prima conditie pt filtrarea Bucatariilor:\n1: Numar locuri la masa.\n2: Cantitate cafea. \n3: Hota. \n4: Numar arzatoare. \n5: Tip blat.");
        rasp = scanner.nextInt();
        while(rasp < 0 || rasp > 5){
            System.out.println("valoare invalida. Alegeti din intervalul [1, 5].");
            rasp = scanner.nextInt();
        }

        ConditieBucatarie c4 = preluareConditie(scanner, rasp);

        afisareFiltrata(bucatarii, c3, c4);


        scanner.close();
    }

    private static ConditieDormitor preluareConditie(int rasp, Scanner scanner){

        switch (rasp){
            case 1: 
             System.out.println("Alege dintre variantele: single, king-size, matrimonial.");
             String x = scanner.nextLine();
             while(!x.equals("single") && !x.equals("king-size") && !x.equals("matrimonial")){
                 System.out.println("Dimensiune invalida. Alegeti dintre variantele: single, king-size, matrimonial.");
                 x = scanner.nextLine();
             }
             Fpat = x;
             return ConditieDormitor.PAT; 

           case 2:
            System.out.println("Introduceti numarul de dulapuri pentru filtrare: ");
            int nr = scanner.nextInt();
            while(nr < 0){
                System.out.println("Introduceti o valoare pozitiva nenula: ");
                nr = scanner.nextInt();
            }
            FnrDulapuri = nr;
            return ConditieDormitor.DULAPURI;

           case 3:
            System.out.println("Cu televizor? ( 0-fals 1-adevarat ) ");
            int x3 = scanner.nextInt();
            while(x3 != 0 && x3 != 1){
                System.out.println("Valoare invalida. Introduceti 0-fals sau 1-adevarat.");
                x3 = scanner.nextInt();
            }
            Ftv = x3==1 ? true : false;
            return ConditieDormitor.TV;

           case 4:
            System.out.println("Cu balcon? ( 0-fals 1-adevarat ) ");
            x3 = scanner.nextInt();
            while(x3 != 0 && x3 != 1){
                System.out.println("Valoare invalida. Introduceti 0-fals sau 1-adevarat.");
                x3 = scanner.nextInt();
            }
            Fbalcon = x3==1 ? true : false;
            return ConditieDormitor.BALCON;

           case 5:
            do {
                System.out.println("Introduceti temperatura preferata, pt filtrare. ( interval [18-24] )");
                x3 = scanner.nextInt();
            }while(x3 < 18 || x3 > 24);
            Ftemp = x3;
            return ConditieDormitor.TEMPERATURA;

           default: 
            return ConditieDormitor.NUL;
        }
    }

    public static ConditieBucatarie preluareConditie(Scanner scanner, int rasp){

        int x;
        boolean y;
        String z;
        switch(rasp){
            case 1:
            do{
                System.out.println("Alegeti numarul de locuri la masa. ( [1, 99] ) ");
                x = scanner.nextInt();
            }while(x<1 || x>99);
            Flocuri = x;
            return ConditieBucatarie.LOCURI;

            case 2:
            do{
                System.out.println("Alegeti cantitatea de cafea disponibila. ( > 0 )");
                x = scanner.nextInt();
            }while(x < 0);
            Fcafea = x;
            return ConditieBucatarie.CAFEA;

            case 3:
            System.out.println("Cu hota? ( false / true )");
            y = scanner.nextBoolean();
            Fhota = y;
            return ConditieBucatarie.HOTA;

            case 4:
            do{
                System.out.println("Alegeti numarul de arzatoare. ( [1, 4] )");
                x = scanner.nextInt();
            }while(x<1 || x>4);
            Farzatoare = x;
            return ConditieBucatarie.ARZATOARE;

            case 5:
            do{
                System.out.println("Alegeti tipul de blat. ( " + blaturi +  " )");
                scanner.nextLine();
                z = scanner.nextLine();
            }while(!blaturi.contains(z));
            Fblat = z;
            return ConditieBucatarie.BLAT;

            default: return ConditieBucatarie.NUL;

        }

    }

    public static void afisareFiltrata(ArrayList<Dormitor> vec, ConditieDormitor c1, ConditieDormitor c2){

        int k =0;

        for(Dormitor d : vec){
            if(satisface(d, c1, c2)){
                k++;
                System.out.println("--------------\n" + d + "\n");
            }
        }

        if(k == 0){
            System.out.println("Nu exista dormitoare cu conditiile introduse.");
        }

    }

    public static void afisareFiltrata(ArrayList<Bucatarie> vec, ConditieBucatarie c1, ConditieBucatarie c2){
        int k = 0;

        for(Bucatarie b : vec){
            if(satisface(b, c1, c2))
                System.out.println("--------------\n" + b + "\n");
        }

        if(k == 0){
            System.out.println("Nu exista dormitoare cu conditiile introduse.");
        }
    }

    public static boolean satisface(Dormitor d, ConditieDormitor c1, ConditieDormitor c2){

        return verif(d, c1) && verif(d, c2);

    }

    public static boolean satisface(Bucatarie b, ConditieBucatarie c1, ConditieBucatarie c2){

        return verif(b, c1) && verif(b, c2);

    }

    public static boolean verif(Dormitor d, ConditieDormitor c){
        switch (c){
            case PAT: return d.getTipPat().equals(Fpat);
            case DULAPURI: return d.getNrDulapuri() == FnrDulapuri;
            case BALCON: return d.areBalcon() == Fbalcon;
            case TV: return d.areTelevizor() == Ftv;
            case TEMPERATURA: return d.getTemperaturaPreferata() == Ftemp;

            default: return false;
        }
    }

    public static boolean verif(Bucatarie d, ConditieBucatarie c){
        switch (c){
            case LOCURI: return d.getLocuriMasa() == Flocuri;
            case CAFEA: return d.getCantCafea() == Fcafea;
            case HOTA: return d.areHota() == Fhota;
            case ARZATOARE: return d.getNrArzatoare() == Farzatoare;
            case BLAT: return d.getTipBlat().equals(Fblat);

            default: return false;
        }
    }

    public static ArrayList<Bucatarie> getBucatarii(){
        return bucatarii;
    }

    public static String getBucatariiString(){
        StringBuffer s = new StringBuffer();
        s.append("===VECTOR BUCATARII===").append('\n');

        for(Bucatarie b : bucatarii){
            s.append("Bucatarie #" + bucatarii.indexOf(b)).append('\n');
            s.append(b).append('\n');
        }

        return s.toString();
    }

    public static ArrayList<Dormitor> getDormitoare(){
        return dormitoare;
    }

    public static String getDormitoareString(){
        StringBuffer s = new StringBuffer();
        s.append("===VECTOR DORMITOARE===").append('\n');

        for(Dormitor d : dormitoare){
            s.append("Dormitor #" + dormitoare.indexOf(d)).append('\n');
            s.append(d).append('\n');
        }

        return s.toString();
    }

}
