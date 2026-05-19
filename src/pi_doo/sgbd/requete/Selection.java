package pi_doo.sgbd.requete;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

import pi_doo.sgbd.modele.Base;
import pi_doo.sgbd.modele.Table;
import pi_doo.sgbd.condition.Condition;
import pi_doo.sgbd.exception.TableInexistanteException;

/**
 * Classe utilitaire pour effectuer une sélection sur la base de données en combinant les opérations de produit cartésien, filtrage et projection
 */
public class Selection {
    /** Constructeur par défaut */
    public Selection() {}

    private static LinkedHashMap<String, Table> getAliasTables(Base base, LinkedHashMap<String, String> aliasNomTables) {
        LinkedHashMap<String, Table> aliasTables = new LinkedHashMap<>();
        for (Map.Entry<String, String> paire : aliasNomTables.entrySet()) {
            String alias = paire.getKey();
            String nomTable = paire.getValue();
            if (!base.contientTable(nomTable)) {
                throw new TableInexistanteException(String.format("> Erreur: La table inconnue : %s", nomTable));
            }
            aliasTables.put(alias, base.getTable(nomTable));
        }
        return aliasTables;
    }

    /**
     * Effectue une sélection sur la base de données en combinant les opérations de produit cartésien, filtrage et projection
     * 
     * @param base la base de données sur laquelle effectuer la sélection
     * @param aliasNomTables une map associant les alias aux noms des tables à sélectionner
     * @param colonnesSelectionnees la liste des colonnes à projeter (ou "*" pour toutes les colonnes)
     * @param condition la condition pour filtrer les lignes (peut être null pour ne pas filtrer)
     * @return une nouvelle table résultant de la sélection
     * @throws TableInexistanteException si une des tables spécifiées n'existe pas dans la base de données
     */
    public static Table selectionner(Base base, LinkedHashMap<String, String> aliasNomTables, List<String> colonnesSelectionnees, Condition condition) {
        LinkedHashMap<String, Table> tablesSelectionnees = Selection.getAliasTables(base, aliasNomTables);

        Table tableFiltree = Filtrage.filtrer(ProduitCartesien.produitCartesien(tablesSelectionnees), condition);
        if (!colonnesSelectionnees.get(0).equals("*")) {
            Table tableProjetee = Projection.projeter(tableFiltree, colonnesSelectionnees);
            return tableProjetee;
        }
        return tableFiltree;
    }
}