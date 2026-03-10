public class Recursividad {
    public static String invertirCadena(String original) {
        if (original.length() <= 1) {
            return original;
        }
        // toma el resto sin el primer carácter, y pega el primer carácter al final
        return invertirCadena(original.substring(1)) + original.charAt(0);
    }

    public static void main(String[] args) {
        String original ="Recursividad";
        String invertida = invertirCadena(original);
        System.out.println("Original: " + original);
        System.out.println("Invertida: " + invertida);
    }
}