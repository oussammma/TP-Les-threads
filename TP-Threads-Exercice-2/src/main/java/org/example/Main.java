package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int[] tableau = {1,2,3,4,5,6,7,8,9,10};
        int nbThreads = 2;
        int taille = tableau.length / nbThreads;

        ExecutorService pool = Executors.newFixedThreadPool(nbThreads);
        Sommeur[] sommeurs = new Sommeur[nbThreads];

        for (int i = 0; i < nbThreads; i++) {
            int debut = i * taille;
            int fin = (i == nbThreads - 1) ? tableau.length : debut + taille;

            sommeurs[i] = new Sommeur(tableau, debut, fin);
            pool.execute(sommeurs[i]);
        }

        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.MINUTES);

        int sommeTotale = 0;
        for (Sommeur s : sommeurs) {
            sommeTotale += s.getSomme();
        }

        System.out.println("Somme totale = " + sommeTotale);
    }
}