package pi_doo.sgbd.modele;
import java.util.HashMap;
import java.util.List;
import pi_doo.sgbd.condition.*;
import java.util.ArrayList;
import pi_doo.sgbd.exception.*;

public class Base{
    String nom;
    HashMap<String, Table> tables;

    public Base(String nom) {
        this.nom = nom;
        this.tables = new HashMap<>();
    }

    public Table geTable(String nomTable) {
        return tables.get(nomTable);
    }
    
    public ArrayList<Table> getTables() {
        ArrayList<Table> listeTables = new ArrayList<>();
        for (Table table : tables.values()) {
            listeTables.add(table);
        }
        return listeTables;
    }

    public boolean contientTable(String idTable) {
        return tables.containsKey(idTable);
    }

    public void creerTable(String idTable, Schema schematable) throws TableException {
        if (contientTable(idTable)) {
            throw new TableException("La table " + idTable + " existe déjà dans la base " + nom);
        }
        Table table = new Table(idTable, schematable);
        tables.put(idTable, table);
    }

    public void supprimerTable(String idTable) throws TableInexistanteException {
        if (!contientTable(idTable)) {
            throw new TableInexistanteException("La table " + idTable + " n'existe pas dans la base " + nom);
        }
        tables.remove(idTable);
    }

    public void inserer(String idTable, List<String> colonnes, List<Valeur> valeurs) throws TableInexistanteException, NombreValeursInvalideException {
        if (!contientTable(idTable)) {
            throw new TableInexistanteException("La table " + idTable + " n'existe pas dans la base " + nom);
        }
        Table table = geTable(idTable);
        table.inserer(colonnes, valeurs);
    }

    /*public void supprimer(String idTable, Condition condition) {
        if (!contientTable(idTable)) {
            throw new TableInexistanteException("La table " + idTable + " n'existe pas dans la base " + nom);
        }
        Table table = geTable(idTable);
        table.supprimer(condition);
    } */
}
