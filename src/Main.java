import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Création du tableau
        int[] tableau = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        int tailleTableau = tableau.length;
        int nombreThreads = 4; // Nombre de threads dans le pool
        int taillePlage = tailleTableau / nombreThreads; // Taille de chaque plage

        // Création du pool de threads
        ExecutorService executor = Executors.newFixedThreadPool(nombreThreads);

        // Tableau pour stocker les instances de Sommeur
        Sommeur[] sommeurs = new Sommeur[nombreThreads];

        // Création des tâches et soumission au pool de threads
        for (int i = 0; i < nombreThreads; i++) {
            int debut = i * taillePlage;
            int fin = (i == nombreThreads - 1) ? tailleTableau : debut + taillePlage;
            sommeurs[i] = new Sommeur(tableau, debut, fin);
            executor.execute(sommeurs[i]);
        }

        // Arrêt du pool de threads après exécution des tâches
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES); // Attendre la fin des threads

        // Calcul de la somme totale
        int sommeTotale = 0;
        for (Sommeur sommeur : sommeurs) {
            sommeTotale += sommeur.getSommePartielle();
        }

        // Affichage du résultat
        System.out.println("La somme totale du tableau est : " + sommeTotale);
    }
}