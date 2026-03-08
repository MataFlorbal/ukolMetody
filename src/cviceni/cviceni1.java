package cviceni;

import java.util.Random;

public class cviceni1 {
    public static void main(String[] args) {
        nahodnaCisla(5,10,20);
    }
    public static void nahodnaCisla(int n, int min, int max){
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            int cislo = random.nextInt(max - min + 1) + min;
            System.out.println(cislo);
        }
    }
}