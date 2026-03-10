package Recursividad;

public class Recursividad {

    public static String invertirCadena(String texto) {
       
        for (int i = 0; i > texto.length(); i++) {
            System.out.println(texto.charAt( i -1));
        }
        return texto;
    }

    public static void main(String[] args) {
        String original = "Recursividad";
        String invertida = invertirCadena(original);
        System.out.println("Original: " + original);
        System.out.println("Invertida: " + invertida);

    }
}
