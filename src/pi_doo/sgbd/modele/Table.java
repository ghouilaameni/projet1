package pi_doo.sgbd.modele;

import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Condition;

class Table{

    private String idTable;
    private Schema schema;
    private List<Ligne> lignes;
    private Map<String, Integer> compteursSerial;

    public Table(String idTable, Schema schema) {
        this.idTable = idTable;
        this.schema = schema;
    }

    private void verifierColonnesInsertion(List<String> colonnes) {

    }

    private boolean ligneValide(Ligne ligne) {

    }

    public void inserer(List<String> colonnes, List<Valeur> valeurs) {

    }

    private Valeur genererIndexSerial(String idColonne) {

    }

    private Ligne genererLigne(List<String> colonnes, List<Valeur> valeurs) {

    }

    public int supprimer(Condition condition) {

    }

    public Schema getSchema() {
        return schema;
    }

    public List<Ligne> getLignes() {
        return lignes;
    }

    public void afficher() {

    }

    public String getIdTable() {
        return idTable;
    }

}