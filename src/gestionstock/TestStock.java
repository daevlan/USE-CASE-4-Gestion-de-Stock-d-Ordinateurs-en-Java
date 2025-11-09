package gestionstock;

import java.util.Scanner;

public class TestStock {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stock stock = new Stock(5);

        int choix;
        do {
            System.out.println("\n===== MENU GESTION DU STOCK =====");
            System.out.println("1. Ajouter un ordinateur");
            System.out.println("2. Supprimer un ordinateur");
            System.out.println("3. Rechercher un ordinateur");
            System.out.println("4. Afficher le stock");
            System.out.println("5. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    System.out.print("Marque : ");
                    String marque = sc.nextLine();
                    System.out.print("Modèle : ");
                    String modele = sc.nextLine();
                    System.out.print("Processeur : ");
                    String processeur = sc.nextLine();
                    System.out.print("RAM (Go) : ");
                    int ram = sc.nextInt();
                    System.out.print("Stockage (Go) : ");
                    int stockage = sc.nextInt();
                    sc.nextLine();

                    Ordinateur o = new Ordinateur(marque, modele, processeur, ram, stockage);
                    stock.ajouterOrdinateur(o);
                    break;

                case 2:
                    System.out.print("Modèle à supprimer : ");
                    String modSup = sc.nextLine();
                    stock.supprimerOrdinateur(modSup);
                    break;

                case 3:
                    System.out.print("Modèle à rechercher : ");
                    String modRec = sc.nextLine();
                    Ordinateur res = stock.rechercherOrdinateur(modRec);
                    if (res != null) {
                        System.out.println("Ordinateur trouvé :");
                        res.afficherInfos();
                    } else {
                        System.out.println("Aucun ordinateur trouvé avec ce modèle.");
                    }
                    break;

                case 4:
                    stock.afficherStock();
                    break;

                case 5:
                    System.out.println("Fin du programme.");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 5);

        sc.close();
    }
}
