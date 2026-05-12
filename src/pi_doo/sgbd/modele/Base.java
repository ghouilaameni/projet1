package pi_doo.sgbd.modele;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

import pi_doo.sgbd.condition.Condition;
import pi_doo.sgbd.exception.TableDejaExistanteException;
import pi_doo.sgbd.exception.TableInexistanteException;

/**
 * Représente une base de données contenant plusieurs tables.
 */
public class Base{
    private String nom; 
    private Map<String, Table> tables;

    /**
     * Constructeur de la classe Base. Initialise le nom de la base et la collection de tables
     * 
     * @param nom le nom de la base de données
     */
    public Base(String nom) {
        this.nom = nom;
        this.tables = new HashMap<>();
    }

    /**
     * Retourne la table correspondant au nom donné
     * 
     * @param nomTable le nom de la table
     * @return la table correspondante
     * @throws TableInexistanteException si la table n'existe pas dans la base de données
     */
    public Table getTable(String nomTable) {
        if (!this.contientTable(nomTable)){
            throw new TableInexistanteException(String.format("La table %s n'existe pas", nomTable));
        }
        return tables.get(nomTable);
    }
    
    /**
     * Retourne une liste de toutes les tables présentes dans la base de données
     * 
     * @return la liste des tables
     */
    public List<Table> getTables() {
        return new ArrayList<>(tables.values());
    }

    /**
     * Retourne une liste des noms de toutes les tables présentes dans la base de données
     * 
     * @return la liste des noms de tables
     */
    public List<String> listerTables() {
        return new ArrayList<>(tables.keySet());
    }

    /**
     * Vérifie si une table avec un nom donné existe dans la base de données
     * 
     * @param idTable l'identifiant de la table
     * @return true si la table existe, false sinon
     */
    public boolean contientTable(String idTable) {
        return tables.containsKey(idTable);
    }

    /**
     * Crée une nouvelle table dans la base de données
     * 
     * @param idTable l'identifiant de la table
     * @param schematable le schéma de la table
     * @return la table créée
     * @throws TableDejaExistanteException si une table avec le même nom existe déjà
     */
    public Table creerTable(String idTable, Schema schematable) {
        if (this.contientTable(idTable)) {
            throw new TableDejaExistanteException(String.format("La table %s existe dans la base %s", idTable, nom));
        }
        Table table = new Table(idTable, schematable);
        tables.put(idTable, table);
        return table;
    }

    /**
     * Supprime une table de la base de données
     * 
     * @param idTable l'identifiant de la table
     * @throws TableInexistanteException si la table n'existe pas dans la base de données
     */
    public void supprimerTable(String idTable) {
        if (!this.contientTable(idTable)) {
            throw new TableInexistanteException(String.format("La table %s n'existe pas dans la base %s", idTable, nom));
        }
        tables.remove(idTable);
    }

    /**
     * Insère une nouvelle ligne dans une table spécifique de la base de données
     * 
     * @param idTable l'identifiant de la table
     * @param colonnes la liste des noms de colonnes
     * @param valeurs la liste des valeurs à insérer
     * @throws TableInexistanteException si la table n'existe pas dans la base de données
     */
    public void inserer(String idTable, List<String> colonnes, List<Valeur> valeurs) {
        if (!this.contientTable(idTable)) {
            throw new TableInexistanteException(String.format("La table %s n'existe pas dans la base %s", idTable, nom));
        }
        this.getTable(idTable).inserer(colonnes, valeurs);
    }

    /**
     * Supprime des lignes d'une table spécifique de la base de données
     * 
     * @param idTable l'identifiant de la table
     * @param condition la condition pour sélectionner les lignes à supprimer
     * @throws TableInexistanteException si la table n'existe pas dans la base de données
     */
    public void supprimer(String idTable, Condition condition) {
        if (!this.contientTable(idTable)) {
            throw new TableInexistanteException("La table " + idTable + " n'existe pas dans la base " + nom);
        }
        this.getTable(idTable).supprimer(condition);
    }

    /**
     * Filtre les lignes d'une table spécifique de la base de données en fonction d'une condition
     * 
     * @param idTable l'identifiant de la table
     * @param condition la condition pour sélectionner les lignes à filtrer
     * @return la liste des lignes filtrées
     */
    public List<Ligne> filtrer(List<Ligne> lignes, Schema schema, Condition condition) {
        List<Ligne> result = new ArrayList<>();
        for (Ligne ligne : lignes) {
            if (condition.evaluer(ligne, schema)) {
                result.add(ligne);
            }
        }
        return result;
    }

    /**
     * Projette les lignes d'une table spécifique de la base de données en fonction d'une liste de colonnes
     * 
     * @param lignes la liste des lignes à projeter
     * @param schema le schéma de la table
     * @param colonnes la liste des noms de colonnes à projeter
     * @return la liste des lignes projetées
     */
    public List<Ligne> projeter(List<Ligne> lignes, Schema schema, List<String> colonnes) {
        List<Ligne> result = new ArrayList<>();
        for (Ligne ligne : lignes) {
            List<Valeur> valeursProjetees = new ArrayList<>();
            for (String idColonne : colonnes) {
                int index = schema.getIndexColonne(idColonne);
                valeursProjetees.add(ligne.getValeur(index));
            }
            result.add(new Ligne(valeursProjetees));
        }
        return result;
    }
}
