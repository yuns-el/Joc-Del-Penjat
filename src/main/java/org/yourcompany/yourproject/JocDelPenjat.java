/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

/**
 *
 * @author Younes
 */
import java.util.Random;
import java.util.Scanner;
public class JocDelPenjat {

    static final String[] paraules = {
        "hola", "cadira", "tisores", "riu", "fotografia", "escala",
        "llibre", "ordinador", "ratoli", "armari", "pati", "programa", "columna"
    };

    static final String[] dibuixos = {
        "  +---+\n  |   |\n      |\n      |\n      |\n      |\n    ===",
        "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n    ===",
        "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n    ===",
        "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n    ===",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n    ===",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n    ===",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n    ==="
    };

    public static void main(String[] args) {

        String paraulaSecret = obtenirParaula();
        char[] estat = inicialitzarEstat(paraulaSecret);
        int errors = 0;
        boolean guanyat = false;

        System.out.println("BENVINGUT AL JOC DEL PENJAT!");

        while (errors < 6 && !guanyat) {
            mostrarNinot(errors);
            mostrarEstat(estat);
            System.out.println("Errors: " + errors + "/6");

            char lletra = demanarLletra();

            if (!actualitzarEstat(estat, paraulaSecret, lletra)) {
                errors++;
                System.out.println("Llastima! La lletra '" + lletra + "' no hi es.");
            } else {
                System.out.println("Molt be! La lletra '" + lletra + "' hi es!");
            }

            guanyat = paraulaCompletada(estat);
        }

        mostrarNinot(errors);
        if (guanyat) {
            System.out.println("FELICITATS! Has endevinat la paraula: " + paraulaSecret);
        } else {
            System.out.println("HAS PERDUT! La paraula era: " + paraulaSecret);
        }
    }

    public static String obtenirParaula() {
        Random rand = new Random();
        return paraules[rand.nextInt(paraules.length)];
    }

    public static void mostrarNinot(int errors) {
        System.out.println(dibuixos[errors]);
    }

    public static char demanarLletra() {
        Scanner sc = new Scanner(System.in);
        char lletra;
        do {
            System.out.print("Entra una lletra (a-z): ");
            String input = sc.nextLine().toLowerCase();
            lletra = (input.length() > 0) ? input.charAt(0) : ' ';
        } while (lletra < 'a' || lletra > 'z');
        return lletra;
    }

    public static char[] inicialitzarEstat(String paraula) {
        char[] estat = new char[paraula.length()];
        for (int i = 0; i < estat.length; i++) {
            estat[i] = '_';
        }
        return estat;
    }

    public static boolean actualitzarEstat(char[] estat, String paraula, char lletra) {
        boolean trobada = false;
        for (int i = 0; i < paraula.length(); i++) {
            if (paraula.charAt(i) == lletra) {
                estat[i] = lletra;
                trobada = true;
            }
        }
        return trobada;
    }

    public static void mostrarEstat(char[] estat) {
        System.out.print("PARAULA: ");
        for (char c : estat) {
            System.out.print(c + " ");
        }
        System.out.println("\n");
    }

    public static boolean paraulaCompletada(char[] estat) {
        for (char c : estat) {
            if (c == '_') return false;
        }
        return true;
    }
}