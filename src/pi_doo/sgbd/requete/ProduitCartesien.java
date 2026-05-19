package pi_doo.sgbd.requete;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

import pi_doo.sgbd.modele.Table;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.Colonne;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.exception.SelectionException;
import pi_doo.sgbd.exception.ColonneDejaExistanteException;

/**
 * Classe utilitaire pour effectuer le produit cartésien
 */
public class ProduitCartesien {
    /** Constructeur par défaut */
    public ProduitCartesien() {}

    private static List<Ligne> combinerLignesTables(List<Map.Entry<String, Table>> tablesEntries) {
        List<Ligne> lignesCombinees = new ArrayList<>();
        List<List<Valeur>> lignesAccumulees = new ArrayList<>();
        lignesAccumulees.add(new ArrayList<>());
        // Pour chaque table, on combine les lignes accumulées avec les lignes de la table courante
        for (Map.Entry<String, Table> tableEntry : tablesEntries) {
            Table table = tableEntry.getValue();

            List<List<Valeur>> nouvellesLignes = new ArrayList<>();
            
            // Pour chaque ligne accumulée, on combine avec chaque ligne de la table courante
            for (List<Valeur> ligneAccumulee : lignesAccumulees) {
                // Pour chaque ligne de la table courante, on crée une nouvelle ligne combinée avec la ligne accumulée
                for (Ligne ligne : table.getLignes()) {
                    List<Valeur> ligneCombinee = new ArrayList<>(ligneAccumulee);
                    ligneCombinee.addAll(ligne.getValeurs());
                    nouvellesLignes.add(ligneCombinee);
                }
            }
            lignesAccumulees = nouvellesLignes;

            // Cas particulier : si la table courante n'a aucune ligne, alors le produit cartésien sera vide
            if (lignesAccumulees.isEmpty()) {
                break;
            }
        }
        for (List<Valeur> valeurs : lignesAccumulees) {
            lignesCombinees.add(new Ligne(valeurs));
        }
        return lignesCombinees;
    }

    /**
     * Produit cartésien de plusieurs tables de la base de données. Les colonnes du résultat sont préfixées par le nom de la table d'origine
     * @param tables la map qui contient les tables à croiser et leur alias
     * @return une nouvelle table résultant du produit cartésien
     * @throws SelectionException si les tables sont invalides ou si le produit cartésien ne peut pas être effectué
     * @throws ColonneDejaExistanteException si une colonne avec le même nom existe déjà dans le résultat
     */
    public static Table produitCartesien(LinkedHashMap<String, Table> tables) {
        if (tables == null || tables.isEmpty()) {
            throw new SelectionException("Le produit cartésien nécessite au moins une table");
        }

        List<Map.Entry<String, Table>> tablesEntries = new ArrayList<>(tables.entrySet());

        List<String> colonnesResultat = new ArrayList<>();
        LinkedHashSet<Colonne> colonnesSchema = new LinkedHashSet<>();
        StringBuilder nomResultat = new StringBuilder();

        // Préfixer les colonnes avec l'alias de la table d'origine
        for (Map.Entry<String, Table> tableEntry : tablesEntries) {
            String alias = tableEntry.getKey();
            Table table = tableEntry.getValue();

            if (table == null) {
                throw new SelectionException(String.format("La table associée à l'alias %s est nulle", alias));
            }
            nomResultat.append(alias).append("_");

            for (Colonne col : table.getSchema().getColonnes()) {
                String idAlias = alias + "." + col.getIdColonne();
                if (table.getIdTable().equals(alias) && tablesEntries.size() == 1) {
                    idAlias = col.getIdColonne();
                }
                if (colonnesResultat.contains(idAlias)) {
                    throw new ColonneDejaExistanteException(String.format("Conflit de nom de colonne : %s existe déjà dans le résultat du produit cartésien", idAlias));
                }
                colonnesResultat.add(idAlias);
                colonnesSchema.add(new Colonne(idAlias, col.getTypeColonne()));
            }
        }

        nomResultat.deleteCharAt(nomResultat.length() - 1);
        Schema schemaResultat = new Schema(colonnesSchema);
        List<Ligne> lignesCombinees = ProduitCartesien.combinerLignesTables(tablesEntries);

        Table resultat = new Table(nomResultat.toString(), schemaResultat);
        resultat.insererLignes(lignesCombinees);
        return resultat;
    }
}