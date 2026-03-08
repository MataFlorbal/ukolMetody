package cviceni;

public class cviceni3 {
    public static void main(String[] args) {
        int[] pole = {15,3,5,34,56,1,10,68};

        int nejmensi = vypisMin(pole);
        int nejvetsi = vypisMax(pole);

        System.out.println("Nejmensi hodnota: " + nejmensi);
        System.out.println("Nejvetsi hodnota: " + nejvetsi);
    }
    public static int vypisMin(int []pole){
        int min = pole[0];
        for (int i = 1; i < pole.length; i++) {
            if (pole[i] < min) {
                min = pole[i];
            }
        }
        return min;
    }
    public static int vypisMax(int []pole){
        int max = pole[0];
        for (int i = 1; i < pole.length; i++) {
            if (pole[i] > max){
                max = pole[i];
            }
        }
        return max;
    }
}