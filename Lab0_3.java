import java.util.Scanner;
import java.util.Random;

public class Lab0_3 {
    public static void main(String[] args) {
        System.out.println("            _ _                                       ");
        System.out.println("           | | |                                      ");
        System.out.println("__   _____ | | | _______      ____ _  __ _  ___ _ __  ");
        System.out.println("\\ \\ / / _ \\| | |/ / __\\ \\ /\\ / / _` |/ _` |/ _ \\ '_ \\ ");
        System.out.println(" \\ V / (_) | |   <\\__ \\\\ V  V / (_| | (_| |  __/ | | |");
        System.out.println("  \\_/ \\___/|_|_|\\_\\___/ \\_/\\_/ \\__,_|\\__, |\\___|_| |_|");
        System.out.println("                                      __/ |           ");
        System.out.println("                                     |___/              ");
        System.out.println();
        System.out.println("----------------------------------");
        System.out.println("Muhammad Alfa Mubarok (NPM: 2406431391)");

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = scanner.nextLine();

        int start = random.nextInt(kalimat.length());
        int end = start + random.nextInt(kalimat.length() - start); 

        String jawabanBenar = kalimat.substring(start, end + 1);

        System.out.print("Apa substring dari indeks " + start + " hingga " + end + "? ");
        String jawabanUser = scanner.nextLine();

        if (jawabanUser.equals(jawabanBenar)) {
            System.out.println("\u2714 Benar! Keren, kamu jago string!");
        } else {
            System.out.println("\u2717 Kurang tepat. Jawaban yang benar: " + jawabanBenar);
        }

        scanner.close();
    }
}

