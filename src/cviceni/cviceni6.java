package cviceni;

public class cviceni6 {
    public static void main(String[] args) {
        pocetDni(6, 2);
    }
    public static void pocetDni(int den, int mesic){
        int[] dnyMesicu = {31,28,31,30,31,30,31,31,30,31,30,31};
        int soucetDni = 0;

        for (int i = 0; i < mesic - 1; i++) {
            soucetDni = soucetDni + dnyMesicu[i];
        }
        soucetDni = soucetDni + den;

        System.out.println("Pocet dni od zacatku roku: " + soucetDni);
    }
}