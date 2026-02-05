/*
 * Main.java 1.0 29/1/2026
 *
 * Copyright 2026 Kurylyuk Stanislav
 */
public class Main {
    public static void main(String[] args) {
        int suma = 0;
        for (int num = 2; num <= 100; num++) {
            boolean primer = true;
            for (int i = 2; i < num && primer; i++) {
                if (num % i == 0) {
                    primer = false;
                }
            }
            
            if (primer) {
                suma += num;
            }
        }
        System.out.println("La suma dels nombres primers de l'1 al 100 és: " + suma);
    }
}
