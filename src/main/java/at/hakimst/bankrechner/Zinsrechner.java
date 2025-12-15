package at.hakimst.bankrechner;

import java.util.Scanner;

public class Zinsrechner {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Startkapital eingeben:");
        double startkapital = scanner.nextDouble();
        System.out.println("Zinssatz eingeben:");
        double zinssatz = scanner.nextDouble();
        System.out.println("Laufzeit in Jahre");
        int laufzeit = scanner.nextInt();
        double kapital = startkapital;
        for(int i = 1; i <= laufzeit; i++){
            kapital = kapital * (1 + zinssatz/100);
            System.out.println("Kapital nach dem " + i + " Jahr");
         }
        System.out.println("Das Kapital nach " + laufzeit + " ist: " + kapital);





    }

}
