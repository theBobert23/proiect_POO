import java.util.Scanner;
public class MainGiulia {
    public static void main(String[] args) {

        Casa[] caseVector = new Casa[10];

        caseVector[0] = new Casa("Strada 1", 1, 4, 3, 100, true, false, "Caramida");
        caseVector[1] = new Casa("Strada 2", 2, 7, 5, 150, true, true, "Beton");
        caseVector[2] = new Casa("Strada 3", 1, 4, 2, 80, false, false, "Lemn");
        caseVector[3] = new Casa("Strada 4", 2, 8, 6, 200, true, true, "Caramida");
        caseVector[4] = new Casa("Strada 5", 1, 3, 3, 90, true, false, "Lemn");
        caseVector[5] = new Casa("Strada 6", 2, 7, 4, 130, false, true, "Beton");
        caseVector[6] = new Casa("Strada 7", 3, 10, 7, 250, true, true, "Beton");
        caseVector[7] = new Casa("Strada 8", 1, 4, 2, 70, false, false, "Caramida");
        caseVector[8] = new Casa("Strada 9", 2, 8, 5, 170, true, true, "Caramida");
        caseVector[9] = new Casa("Strada 10", 1, 4, 4, 120, true, false, "Lemn");

        Bloc[] blocuri = new Bloc[10];

        blocuri[0] = new Bloc("Strada A", 4, 15, 20, 1, false, 1980, true);
        blocuri[1] = new Bloc("Strada B", 10, 32, 80, 2, true, 1990, true);
        blocuri[2] = new Bloc("Strada C", 8, 26, 60, 2, true, 2000, false);
        blocuri[3] = new Bloc("Strada D", 4, 14, 16, 1, false, 1975, false);
        blocuri[4] = new Bloc("Strada E", 6, 20, 36, 2, true, 2010, true);
        blocuri[5] = new Bloc("Strada F", 12, 38, 96, 3, true, 2020, true);
        blocuri[6] = new Bloc("Strada G", 3, 11, 12, 1, false, 1985, false);
        blocuri[7] = new Bloc("Strada H", 5, 17, 30, 2, true, 2005, true);
        blocuri[8] = new Bloc("Strada I", 9, 29, 72, 3, true, 2015, true);
        blocuri[9] = new Bloc("Strada J", 4, 15, 24, 2, false, 1995, false);

        System.out.println("Lista caselor:");

        for (int i = 0; i < caseVector.length; i++) {
            System.out.println(caseVector[i]);
        }

        System.out.println("\nLista blocurilor:");

        for (int i = 0; i < blocuri.length; i++) {
            System.out.println(blocuri[i]);
        }
       Scanner sc = new Scanner(System.in);
        System.out.println("1. Filtrare blocuri");
        System.out.println("2. Filtrare casa");

        System.out.print("Alege categoria: ");
        int optiune = sc.nextInt();

        switch (optiune) {

            case 1:
                filtrareBlocuri(blocuri, sc);
                break;

            case 2:
                filtrareCase(caseVector, sc);
                break;

            default:
                System.out.println("Optiune invalida!");
        }

        sc.close();
       // new FereastraFiltrareGiulia(caseVector, blocuri).setVisible(true);
    }

// Prima metoda: filtrarea caselor
    public static void filtrareCase(Casa[] case_, Scanner sc) {

        System.out.println("\n--- FILTRARE CASE ---");
        System.out.println("Alege doua conditii:");
        System.out.println("1. Numar camere (minim)");
        System.out.println("2. Suprafata (minim, mp)");
        System.out.println("3. Gradina (da/nu)");
        System.out.println("4. Garaj (da/nu)");
        System.out.println("5. Material");

        System.out.print("Prima conditie: ");
        int c1 = sc.nextInt();

        System.out.print("A doua conditie: ");
        int c2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Introdu valoarea pentru prima conditie: ");
        String v1 = sc.nextLine();

        System.out.print("Introdu valoarea pentru a doua conditie: ");
        String v2 = sc.nextLine();

        boolean gasit = false;

        for (Casa c : case_) {

            boolean ok1 = false;
            boolean ok2 = false;

            switch (c1) {
                case 1:
                    ok1 = c.getNumarCamere() >= Integer.parseInt(v1);
                    break;
                case 2:
                    ok1 = c.getSuprafata() >= Double.parseDouble(v1);
                    break;
                case 3:
                    ok1 = c.getGradina() == v1.equalsIgnoreCase("da");
                    break;
                case 4:
                    ok1 = c.getGaraj() == v1.equalsIgnoreCase("da");
                    break;
                case 5:
                    ok1 = c.getMaterial().equalsIgnoreCase(v1);
                    break;
            }

            switch (c2) {
                case 1:
                    ok2 = c.getNumarCamere() >= Integer.parseInt(v2);
                    break;
                case 2:
                    ok2 = c.getSuprafata() >= Double.parseDouble(v2);
                    break;
                case 3:
                    ok2 = c.getGradina() == v2.equalsIgnoreCase("da");
                    break;
                case 4:
                    ok2 = c.getGaraj() == v2.equalsIgnoreCase("da");
                    break;
                case 5:
                    ok2 = c.getMaterial().equalsIgnoreCase(v2);
                    break;
            }

            if (ok1 && ok2) {
                System.out.println(c);
                gasit = true;
            }
        }

        if (!gasit) {
            System.out.println("Nu exista case corespunzatoare.");
        }
    }


    // A doua metoda: filtrarea blocurilor
    public static void filtrareBlocuri(Bloc[] blocuri, Scanner sc) {

        System.out.println("\n--- FILTRARE BLOCURI ---");
        System.out.println("Alege doua conditii:");
        System.out.println("1. Numar apartamente (minim)");
        System.out.println("2. Numar scari (minim)");
        System.out.println("3. Lift (da/nu)");
        System.out.println("4. An constructie (minim)");
        System.out.println("5. Parcare (da/nu)");

        System.out.print("Prima conditie: ");
        int c1 = sc.nextInt();

        System.out.print("A doua conditie: ");
        int c2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Introdu valoarea pentru prima conditie: ");
        String v1 = sc.nextLine();

        System.out.print("Introdu valoarea pentru a doua conditie: ");
        String v2 = sc.nextLine();

        boolean gasit = false;

        for (Bloc b : blocuri) {

            boolean ok1 = false;
            boolean ok2 = false;

            switch (c1) {
                case 1:
                    ok1 = b.getNumarApartamente() >= Integer.parseInt(v1);
                    break;
                case 2:
                    ok1 = b.getNumarScari() >= Integer.parseInt(v1);
                    break;
                case 3:
                    ok1 = b.getLift() == v1.equalsIgnoreCase("da");
                    break;
                case 4:
                    ok1 = b.getAnConstructie() >= Integer.parseInt(v1);
                    break;
                case 5:
                    ok1 = b.getParcare() == v1.equalsIgnoreCase("da");
                    break;
            }

            switch (c2) {
                case 1:
                    ok2 = b.getNumarApartamente() >= Integer.parseInt(v2);
                    break;
                case 2:
                    ok2 = b.getNumarScari() >= Integer.parseInt(v2);
                    break;
                case 3:
                    ok2 = b.getLift() == v2.equalsIgnoreCase("da");
                    break;
                case 4:
                    ok2 = b.getAnConstructie() >= Integer.parseInt(v2);
                    break;
                case 5:
                    ok2 = b.getParcare() == v2.equalsIgnoreCase("da");
                    break;
            }

            if (ok1 && ok2) {
                System.out.println(b);
                gasit = true;
            }
        }

        if (!gasit) {
            System.out.println("Nu exista blocuri corespunzatoare.");
        }
    }
}