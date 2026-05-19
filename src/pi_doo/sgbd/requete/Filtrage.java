package pi_doo.sgbd.requete;

import java.util.List;

import pi_doo.sgbd.condition.Condition;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.Table;

/**
 * Classe utilitaire pour filtrer les lignes d'une table en fonction d'une condition
 */
public class Filtrage {
    /** Constructeur par défaut */
    public Filtrage() {}

    /**
     * Filtre les lignes d'une table spécifique de la base de données en fonction d'une condition
     * 
     * @param table la table à filtrer
     * @param condition la condition pour sélectionner les lignes à filtrer
     * @return la liste des lignes filtrées
     */
    public static Table filtrer(Table table, Condition condition) {
        if (condition == null) {return table;}
        Schema schemaTable = table.getSchema();
        Table result = new Table(table.getIdTable() + "_selection", schemaTable);

        // Filtre les lignes de la table en évaluant la condition sur chaque ligne
        List<Ligne> lignesTable = table.getLignes().stream()
            .filter(ligne -> condition.evaluer(ligne, schemaTable))
            .toList();

        result.insererLignes(lignesTable);
        return result;
    }
}