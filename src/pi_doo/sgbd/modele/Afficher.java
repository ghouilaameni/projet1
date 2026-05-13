package pi_doo.sgbd.modele;

/**
 * Classe utilitaire pour afficher les informations des tables et des lignes.
 */
public class Afficher {         
    public static void afficherTable(Table table) {
        System.out.println("Table: " + table.getIdTable());
        System.out.println("Schéma:");
        for (Colonne colonne : table.getSchema().getColonnes()) {
            colonne.afficher();
        }
        System.out.println("Lignes:");
        for (Ligne ligne : table.getLignes()) {
            ligne.afficher();
        }
    }
    /**
     * Affiche les détails d'une ligne en utilisant le schéma de la table pour afficher les noms des colonnes et les valeurs correspondantes.
     * @param ligne
     * @param schema
     */


    public static void afficherLigne(Ligne ligne, Schema schema) {
        System.out.println("Ligne:");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ligne.getValeurs().size(); i++) {
            sb.append(schema.getColonnes().get(i).getIdColonne());
            sb.append(": ");
            sb.append(ligne.getValeur(i).getValeur()).append(" ");
        }
        System.out.println(sb.toString());
    }

    }