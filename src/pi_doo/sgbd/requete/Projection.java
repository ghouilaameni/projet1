package pi_doo.sgbd.requete;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashSet;

import pi_doo.sgbd.modele.Table;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.Colonne;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.exception.SelectionException;

/**
 * Classe utilitaire pour projeter les lignes d'une table en fonction d'une liste de colonnes
 */
public class Projection {
    /** Constructeur par défaut */
    public Projection() {}

    private static boolean colonnesValides(Schema schema, List<String> colonnesSelectionnees) {
        for (String idColonne : colonnesSelectionnees) {
            if (!schema.contientColonne(idColonne)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Projette les lignes d'une table spécifique de la base de données en fonction d'une liste de colonnes
     * 
     * @param table la table à projeter
     * @param colonnesSelectionnees la liste des noms de colonnes à projeter
     * @return la liste des lignes projetées
     */
    public static Table projeter(Table table, List<String> colonnesSelectionnees) {
        if (!Projection.colonnesValides(table.getSchema(), colonnesSelectionnees)) {
            throw new SelectionException("> Erreur: Les colonnes selectionnées ne sont pas valides pour la projection");
        }
        Schema schemaTable = table.getSchema();

        // Crée le schéma de la table result en ne gardant que les colonnes selectionnées
        LinkedHashSet<Colonne> colonnesSchema = new LinkedHashSet<>();
        List<Integer> indexColonnesSelectionnees = new ArrayList<>();

        for (String idColonne : colonnesSelectionnees) {
            Colonne colonne = schemaTable.getColonne(idColonne);

            colonnesSchema.add(new Colonne(idColonne, colonne.getTypeColonne()));
            indexColonnesSelectionnees.add(schemaTable.getIndexColonne(idColonne));
        }

        Schema schemaResultat = new Schema(colonnesSchema);
        Table resultat = new Table(table.getIdTable() + "_projection", schemaResultat);
        
        // Projette les lignes de la table en ne gardant que les valeurs des colonnes selectionnées
        List<Ligne> lignesProjetees = new ArrayList<>();

        for (Ligne ligne : table.getLignes()) {
            List<Valeur> valeursProjetees = new ArrayList<>();
            for (int indexColonne : indexColonnesSelectionnees) {
                valeursProjetees.add(ligne.getValeur(indexColonne));
            }
            lignesProjetees.add(new Ligne(valeursProjetees));
        }

        resultat.insererLignes(lignesProjetees);
        return resultat;
    }
}