import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner1 = new Scanner(System.in);

        System.out.println("Indtast tid på dagen (dag, aften eller nat)");
        String time = scanner1.nextLine();

        System.out.println("Indtast trafikmængden (høj eller lav)");
        String traffic = scanner1.nextLine();

        System.out.println("Indtast områdetypen (bolig, erhverv eller blandet)");
        String place = scanner1.nextLine();

        System.out.println("Er der en nødsituation? (true eller false)");
        boolean emergency = scanner1.nextBoolean();

        System.out.println();
        String light = "";
        String access = "";

        if (emergency) {
            light = "GRØNT - Ban vejen for udrykningskøretøjer!";
        } else {
            switch (time) {
                case "dag":
                    if (traffic.equals("lav")) {
                        light = "GRØNT - trafikken flyder frit";
                    } else if (traffic.equals("høj") && place.equals("bolig")){
                        light = "RØDT - lige i myldretiden";
                    }
                    break;

                case "aften":
                    if (place.equals("bolig") && traffic.equals("høj")){
                        light = "RØDT - lige i myldretiden";
                    } else {
                        light = "GULT - lidt langsom kørsel";
                    }
                    break;

                case "nat":
                    if (traffic.equals("lav")) {
                        light = "GULT - lidt langsom kørsel";
                    } else {
                        light = "RØDT - trafikken holder stille";
                    }
                    break;

                default:
                    light = "Ugyldigt tidspunkt";

            }

        }

        if ((place.equals("erhverv") || place.equals("blandet") && traffic.equals("lav"))) {
            access = "TILLADT - færdsel tilladt i dette område";
        } else if (place.equals("bolig") && time.equals("nat")){
            access = "FORBUDT - natlukning i boligområdet";
        } else {
            access = "ADGANG BEGRÆNSET - færdsel skes i begrænset område";
        }

        System.out.println("Trafikstatus: " + light);
        System.out.println("Adgang: " + access);






    }
}