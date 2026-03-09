package cviceni;

public class cviceni2 {
    public static void main(String[] args) {
        int[] pole = {15,3,5,34,56,1,10,68};
        vypisMax(pole);
        vypisMin(pole);
    }
    public static void vypisMin(int []pole){
        int min = pole[0];
        for (int i = 1; i < pole.length; i++) {
            if (pole[i] < min){
                min = pole[i];
            }
        }
        System.out.println("Nejmensi hodnota: " + min);
    }
    public static void vypisMax(int []pole){
        int max = pole[0];
        for (int i = 1; i < pole.length; i++) {
            if (pole[i] > max){
                max = pole[i];
            }
        }
        System.out.println("Nejvetsi hodnota: " + max);
    }
}
