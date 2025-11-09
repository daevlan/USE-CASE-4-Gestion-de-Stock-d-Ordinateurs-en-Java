package gestionstock;

public class Stock {

    private Ordinateur[] ordinateurs;
    private int nbOrdinateurs;

    public Stock(int capaciteMax) {
        ordinateurs = new Ordinateur[capaciteMax];
        nbOrdinateurs = 0;
    }

    public void ajouterOrdinateur(Ordinateur o) {
        if (nbOrdinateurs < ordinateurs.length) {
            ordinateurs[nbOrdinateurs] = o;
            nbOrdinateurs++;
            System.out.println("Ordinateur ajouté avec succès !");
        } else {
            System.out.println("Stock plein, impossible d'ajouter un nouvel ordinateur.");
        }
    }

    public void supprimerOrdinateur(String modele) {
        boolean trouve = false;
        for (int i = 0; i < nbOrdinateurs; i++) {
            if (ordinateurs[i].getModele().equalsIgnoreCase(modele)) {
                for (int j = i; j < nbOrdinateurs - 1; j++) {
                    ordinateurs[j] = ordinateurs[j + 1];
                }
                ordinateurs[nbOrdinateurs - 1] = null;
                nbOrdinateurs--;
                trouve = true;
                System.out.println("Ordinateur " + modele + " supprimé du stock.");
                break;
            }
        }
        if (!trouve) {
            System.out.println("Aucun ordinateur trouvé avec le modèle : " + modele);
        }
    }

    public Ordinateur rechercherOrdinateur(String modele) {
        for (int i = 0; i < nbOrdinateurs; i++) {
            if (ordinateurs[i].getModele().equalsIgnoreCase(modele)) {
                return ordinateurs[i];
            }
        }
        return null;
    }

    public void afficherStock() {
        if (nbOrdinateurs == 0) {
            System.out.println("Le stock est vide.");
        } else {
            System.out.println("\n=== Liste des ordinateurs en stock ===");
            for (int i = 0; i < nbOrdinateurs; i++) {
                ordinateurs[i].afficherInfos();
            }
        }
    }

    public int getNbOrdinateurs() {
        return nbOrdinateurs;
    }
}
