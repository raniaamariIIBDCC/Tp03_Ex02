class Sommeur implements Runnable {
    private int[] tableau;
    private int debut;
    private int fin;
    private int sommePartielle;

    // Constructeur
    public Sommeur(int[] tableau, int debut, int fin) {
        this.tableau = tableau;
        this.debut = debut;
        this.fin = fin;
        this.sommePartielle = 0;
    }

    // Méthode run pour calculer la somme dans la plage spécifiée
    @Override
    public void run() {
        for (int i = debut; i < fin; i++) {
            sommePartielle += tableau[i];
        }
    }

    // Méthode pour obtenir la somme partielle
    public int getSommePartielle() {
        return sommePartielle;
    }
}