package cviceni;

public class cviceni8 {
    public static void main(String[] args) {
        int vypisPocet = pocetDni(6, 3, true);
        System.out.println("Pocet dni od zacatku roku: " + vypisPocet);
    }
    public static int pocetDni(int den, int mesic, boolean prestupny){
        int[] dnyMesicu = {31,28,31,30,31,30,31,31,30,31,30,31};

        if (prestupny){
            dnyMesicu[1] = 29;
        }
        int soucetDni = 0;

        for (int i = 0; i < mesic - 1; i++) {
            soucetDni = soucetDni + dnyMesicu[i];
        }
        soucetDni = soucetDni + den;
        return soucetDni;
    }
}