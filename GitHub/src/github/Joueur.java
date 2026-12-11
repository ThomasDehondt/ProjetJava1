/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github;

import static java.lang.Math.random;
import static java.lang.StrictMath.random;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Propriétaire
 */
public class Joueur {
    private String nom;
    private int age;
    private int[] niveau = {1, 2, 3};
    private String[] categorie = {"multiplication", "addition"};
    private String categorieChoisie;

    public Joueur(String nom, int age, int choixCategorie) {
        this.nom = nom;
        this.age = age;
        if (choixCategorie == 0 || choixCategorie == 1) {
            this.categorieChoisie = this.categorie[choixCategorie];
        } else {
            this.categorieChoisie = this.categorie[0];
        }
    }
    public void addition(){
        String arrete="non";
        Random r = new Random();
        Scanner sc=new Scanner(System.in);
        do{int x = r.nextInt(100);
           int y = r.nextInt(100);
           System.out.println("Combien font " + x + " + " + y + " ?");
           int resultat=sc.nextInt();
           sc.nextLine();
           if (resultat == x + y) {
            System.out.println("Correct !");
        } else {
            System.out.println("Incorrect, la reponse est " + (x + y));
        }
         System.out.print("Volez vous arreter?(oui/non)");
         arrete=sc.nextLine();
            
        }while(!arrete.equals("oui"));
        
    }
    public void multiplication(){
        String arrete="non";
        Random r = new Random();
        Scanner sc=new Scanner(System.in);
         do{int x = r.nextInt(100);
           int y = r.nextInt(100);
           System.out.println("Combien font " + x + " * " + y + " ?");
           int resultat=sc.nextInt();
           sc.nextLine();
           if (resultat == x *y) {
            System.out.println("Correct !");
        } else {
            System.out.println("Incorrect, la reponse est " + (x*y));
        }
         System.out.print("Volez vous arreter?(oui/non)");
         arrete=sc.nextLine();
            
        }while(!arrete.equals("oui"));
    }
}
