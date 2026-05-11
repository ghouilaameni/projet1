package pi_doo.sgbd.modele;
import java.util.HashMap;
import java.util.List;
import pi_doo.sgbd.condition.*;
import java.util.ArrayList;
import pi_doo.sgbd.exception.*;

/**
 * Représente une base de données contenant plusieurs tables.
 */

public class Base{
   private String nom; 
   private HashMap<String, Table> tables;

   /* Constructeur de la classe Base. Initialise le nom de la base et la collection de tables. */

    public Base(String nom) {
        this.nom = nom;
        this.tables = new HashMap<>();
    }
  /* Méthodes pour gérer les tables dans la base de données. */
    public Table getTable(String nomTable) {
        return tables.get(nomTable);
    }
    
 /* Méthode pour obtenir une liste de toutes les tables présentes dans la base de données. */
    public ArrayList<Table> getTables() {
        ArrayList<Table> listeTables = new ArrayList<>();
        for (Table table : tables.values()) {
            listeTables.add(table);
        }
        return listeTables;
    }

/*Méthode pour lister les noms de toutes les tables présentes dans la base de données. */
    public List<String> listerTables() {
        return new ArrayList<>(tables.keySet());
    }

/*Méthode pour vérifier si une table avec un nom donné existe dans la base de données. */

    public boolean contientTable(String idTable) {
        return tables.containsKey(idTable);
    }

/*Méthode pour créer une nouvelle table dans la base de données. Vérifie d'abord si une table avec le même nom existe déjà, et si c'est le cas, lance une exception. Sinon, crée la table et l'ajoute à la collection de tables. */

    public Table creerTable(String idTable, Schema schematable) throws TableException {
        if (contientTable(idTable)) {
            throw new TableException("La table " + idTable + " existe déjà dans la base " + nom);
        }
        Table table = new Table(idTable, schematable);
        tables.put(idTable, table);
        return table;
    }

/*Méthode pour supprimer une table de la base de données. Vérifie d'abord si la table existe, et si ce n'est pas le cas, lance une exception. Sinon, supprime la table de la collection de tables. */
    public void supprimerTable(String idTable) throws TableInexistanteException {
        if (!contientTable(idTable)) {
            throw new TableInexistanteException("La table " + idTable + " n'existe pas dans la base " + nom);
        }
        tables.remove(idTable);
    }

/*Méthode pour insérer une nouvelle ligne dans une table spécifique de la base de données. Vérifie d'abord si la table existe, et si ce n'est pas le cas, lance une exception. Sinon, récupère la table et appelle sa méthode d'insertion pour ajouter la nouvelle ligne. */
    
    public void inserer(String idTable, List<String> colonnes, List<Valeur> valeurs) throws TableInexistanteException, NombreValeursInvalideException, ColonneInexistanteException, LigneException {
        if (!contientTable(idTable)) {
            throw new TableInexistanteException("La table " + idTable + " n'existe pas dans la base " + nom);
        }
        Table table = getTable(idTable);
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
