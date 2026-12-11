import java.util.ArrayList;
import java.util.Arrays; // pt Arrays.asList()
import java.util.Scanner;
import java.io.*;

public class MainRG {

    static final String dorF = "dormitoare.txt";
    static final String bucF = "bucatarii.txt";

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
    
    public static ArrayList<String> blaturi = new ArrayList<>(Arrays.asList("granit", "lemn", "cuart", "laminat"));
    public static ArrayList<String> paturi = new ArrayList<>(Arrays.asList("single", "matrimonial", "king-size"));

    public static void main(String[] args) {
        
        initVectori();
        updateFisier(dorF);
        updateFisier(bucF);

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

    public static void initVectori(){

        updateBucatarii();
        updateDorimtoare();

    }
   
    public static void updateDorimtoare(){
        try {
            BufferedReader file = new BufferedReader(new FileReader(dorF));

            String linie;
            boolean ok = true;

            //pt prima linie ===VEC X===
            file.readLine();

            do{

                Camera c;

                double lungime, latime, inaltime, temp;
                int nrFerestre, nrDulapuri;
                String pereti, pat;
                boolean balcon, tv;
                String[] cuv, val;

                //Index
                linie = file.readLine();
                if(linie == null) break;

                //Var pt camera
                linie = file.readLine();
                if(linie == null) break;
                
                cuv = linie.split(" ");
                cuv[3] = cuv[3].substring(0, cuv[3].length()-1); // sterge punctul de la sfarsit
                val = cuv[3].split("x");

                lungime = Double.parseDouble(val[0]);
                latime = Double.parseDouble(val[1]);
                inaltime = Double.parseDouble(val[2]);
                
                linie = file.readLine();
                if(linie == null) break;

                cuv = linie.split(" ");
                nrFerestre = Integer.parseInt(cuv[1]);
                pereti = cuv[5].substring(0, cuv[5].length()-1);


                c = new Camera(lungime, latime, inaltime, nrFerestre, pereti);
                
                //Var pt dormitor
                linie = file.readLine();
                if(linie == null) break;

                cuv = linie.split(" ");
                pat = cuv[4].substring(0, cuv[4].length() - 1);
                nrDulapuri = Integer.parseInt(cuv[6].substring(0, cuv[6].length()-1));
                balcon = cuv[8].equals("Da,") ? true : false;
                tv = cuv[10].equals("Da,") ? true : false;
                temp = Double.parseDouble(cuv[cuv.length-1].substring(0, cuv[cuv.length-1].length() - 3));

                dormitoare.add(new Dormitor(c, pat, nrDulapuri, balcon, tv, temp));

            }while(ok);

            file.close();
        }catch(IOException e){
            System.out.println("Exceptie la citiread din fisier: " + e);
        }
    }

    public static void updateBucatarii(){
        try {
            BufferedReader file = new BufferedReader(new FileReader(bucF));

            String linie;
            boolean ok = true;

            //pt prima linie ===VEC X===
            file.readLine();

            do{

                Camera c;

                double lungime, latime, inaltime;
                int nrFerestre, locuri, cafea, nrArzatoare;
                String pereti, blat;
                boolean hota;
                String[] cuv, val;

                //Index
                linie = file.readLine();
                if(linie == null) break;

                //Var pt camera
                linie = file.readLine();
                if(linie == null) break;
                
                cuv = linie.split(" ");
                cuv[3] = cuv[3].substring(0, cuv[3].length()-1); // sterge punctul de la sfarsit
                val = cuv[3].split("x");

                lungime = Double.parseDouble(val[0]);
                latime = Double.parseDouble(val[1]);
                inaltime = Double.parseDouble(val[2]);
                
                linie = file.readLine();
                if(linie == null) break;

                cuv = linie.split(" ");
                nrFerestre = Integer.parseInt(cuv[1]);
                pereti = cuv[5].substring(0, cuv[5].length()-1);


                c = new Camera(lungime, latime, inaltime, nrFerestre, pereti);
                
                //Var pt bucatarie
                linie = file.readLine();
                if(linie == null) break;

                cuv = linie.split(" ");
                locuri = Integer.parseInt(cuv[5].substring(0, cuv[5].length()-1));
                cafea = Integer.parseInt(cuv[7].substring(0, cuv[7].length()-2));
                hota = cuv[9].contains("Da") ? true : false;
                nrArzatoare = Integer.parseInt(cuv[11].substring(0, cuv[11].length()-1));
                blat = cuv[13].substring(0, cuv[13].length()-1);

                bucatarii.add(new Bucatarie(c, locuri, cafea, hota, nrArzatoare, blat));

            }while(ok);

            file.close();
        }catch(IOException e){
            System.out.println("Exceptie la citiread din fisier: " + e);
        }
    }



    public static void updateFisier(String path){
        String s;
        try {
            BufferedWriter file;
            switch (path){
                case dorF: 
                    s = getDormitoareString();
                    file = new BufferedWriter(new FileWriter(dorF));
                    file.write(s);
                    file.close();
                    break;
                case bucF:
                    s = getBucatariiString();
                    file = new BufferedWriter(new FileWriter(bucF));
                    file.write(s);
                    file.close();
                    break;
            }
        }catch(IOException e){
                System.out.println("Exceptie la scrierea in fisier: " + e);
        }

    }

}
