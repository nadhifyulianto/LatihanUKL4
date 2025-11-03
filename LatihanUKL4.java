package Latihan;

import java.util.Scanner;

public class LatihanUKL4 {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.println("masukan jari-jari tabung ");
    int r = input.nextInt();
    System.out.println("masukan tinggi tabung ");
    int t = input.nextInt();

    double volume = hitungvolumetabung (r,t);
        System.out.println("volume tabung adalah "+volume);
    }
    public static double hitungvolumetabung(double jari, double tinggi){
        return Math.PI *jari*tinggi;
    }
}
