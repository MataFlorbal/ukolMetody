package cviceni;

public class cviceni5 {
    public static void main(String[] args) {
        String spz = "4P8 6200";
        String kraj = vypisKraj(spz);

        System.out.println("Kraj: " + kraj);
    }
    public static String vypisKraj(String spz){
        String[][] kraje = {
                {"A", "Praha"},
                {"B", "Jihomoravsky kraj"},
                {"C", "Jihocesky kraj"},
                {"E", "Pardubicky kraj"},
                {"H", "Kralovehradecky kraj"},
                {"J", "Kraj Vysocina"},
                {"K", "Karlovarsky kraj"},
                {"L", "Liberecky kraj"},
                {"M", "Olomoucky kraj"},
                {"P", "Plzensky kraj"},
                {"S", "Stredocesky kraj"},
                {"T", "Moravskoslezsky kraj"},
                {"U", "Ustecky kraj"},
                {"Z", "Zlinsky kraj"}
        };
        char pismeno = spz.charAt(1);
        String kraj = "Neznamy kraj";

        for (int i = 0; i < kraje.length; i++) {
            if (pismeno == kraje[i][0].charAt(0)) {
                kraj = kraje[i][1];
            }
        }
        return kraj;
    }
}