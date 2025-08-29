import java.util.Scanner;
import java.util.Random;

public class Lab0_2 {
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

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka 1 : ");
        int i = input.nextInt();

        System.out.print("Masukkan angka 2 : ");
        int j = input.nextInt();

        System.out.print("Masukkan angka 3 : ");
        int k = input.nextInt();

        System.out.print("Masukkan angka 4 : ");
        int l = input.nextInt();

        // mencari angka terbesar
        if (i > j && i > k && i > l) {
            System.out.println("Angka terbesar adalah : " + i);
        } else if (j > i && j > k && j > l) {
            System.out.println("Angka terbesar adalah : " + j);
        } else if (k > i && k > j && k > l) {
            System.out.println("Angka terbesar adalah : " + k);
        } else {
            System.out.println("Angka terbesar adalah : " + l);
        }

        // mencari angka terkecil
        if (i < j && i < k && i < l) {
            System.out.println("Angka terkecil adalah : " + i);
        } else if (j < i && j < k && j < l) {
            System.out.println("Angka terkecil adalah : " + j);
        } else if (k < i && k < j && k < l) {
            System.out.println("Angka terkecil adalah : " + k);
        } else {
            System.out.println("Angka terkecil adalah : " + l);
        }

        input.close();
    }
}

