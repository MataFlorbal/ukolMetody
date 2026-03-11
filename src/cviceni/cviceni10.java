package cviceni;

public class cviceni10 {
    public static void main(String[] args) {
        int cislo = 5;
        boolean prvoCislo = jePrvocislo(cislo);
        System.out.println(prvoCislo);
    }
    public static boolean jePrvocislo(int cislo){
        if (cislo < 2){
            return false;
        }
        for (int i = 2; i < cislo; i++) {
            if (cislo % i == 0){
                return false;
            }
        }
        return true;
    }
}