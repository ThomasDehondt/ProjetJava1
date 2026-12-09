/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github;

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
}
