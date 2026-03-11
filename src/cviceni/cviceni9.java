package cviceni;

public class cviceni9 {
    public static void main(String[] args) {
        String slovo = "Minecraft";
        String slovoPozpatku = pozpatku(slovo);
        System.out.println(slovoPozpatku);
    }
    public static String pozpatku(String slovo){
        String obracene = "";

        for (int i = slovo.length() - 1; i >= 0; i--) {
            obracene = obracene + slovo.charAt(i);
        }
        return obracene;
    }
}