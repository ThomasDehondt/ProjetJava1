/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package github;

import java.util.Scanner;

/**
 *
 * @author Propriétaire
 */
public class GitHub {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.println("Quel est votre prenom ?");
        String nom = sc.nextLine();

        System.out.println("Quel est votre age ?");
        int age = sc.nextInt();
        sc.nextLine();
        String joue = "oui";

        do {
            System.out.println("Voulez vous jouer (oui/non)?");
            joue = sc.nextLine();
            if (joue.equals("non")) {
                break;
            }
            System.out.println();
            System.out.println("Que voulez-vous travailler aujourd'hui ?");
            int v;
            String change = "non";

            do {
                System.out.println("Tapez 0 pour les multiplications ou 1 pour les additions :");
                v = sc.nextInt();
            } while (v != 0 && v != 1);
            Joueur j1 = new Joueur(nom, age, v);

            if (v == 1) {
                j1.addition(sc);
            } else {
                j1.multiplication(sc);
            }

        } while (!joue.equals("non"));
    }
}
