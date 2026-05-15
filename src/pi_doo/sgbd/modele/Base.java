package pi_doo.sgbd.modele;

import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

import pi_doo.sgbd.requete.Selection;
import pi_doo.sgbd.condition.Condition;
import pi_doo.sgbd.exception.TableDejaExistanteException;
import pi_doo.sgbd.exception.TableInexistanteException;
import pi_doo.sgbd.exception.SelectionException;
import pi_doo.sgbd.exception.ColonneDejaExistanteException;

//TODO Refaire les comms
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
            throw new TableDejaExistanteException(String.format("> Erreur: La table %s existe déjà", idTable));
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
    public void insererLigne(String idTable, List<String> colonnes, List<Valeur> valeurs) {
        if (!this.contientTable(idTable)) {
            throw new TableInexistanteException(String.format("La table %s n'existe pas dans la base %s", idTable, nom));
        }
        this.getTable(idTable).insererLigne(colonnes, valeurs);
    }

    /**
     * Supprime des lignes d'une table spécifique de la base de données
     * 
     * @param idTable l'identifiant de la table
     * @param condition la condition pour sélectionner les lignes à supprimer
     * @throws TableInexistanteException si la table n'existe pas dans la base de données
     */
    public int supprimerLignes(String idTable, Condition condition) {
        if (!this.contientTable(idTable)) {
            throw new TableInexistanteException("La table " + idTable + " n'existe pas dans la base " + nom);
        }
        return this.getTable(idTable).supprimerLignes(condition);
    }

    /**
     * Réalise l'opération de sélection sur la base
     * 
     * @param aliasNomTables la map des alias vers les noms de tables
     * @param colonnesSelectionnees la liste des colonnes à sélectionner
     * @param condition la condition de filtrage
     * @return une nouvelle table contenant les lignes sélectionnées
     * @throws SelectionException si les tables ou la condition sont invalides
     */
    public Table selectionner(LinkedHashMap<String, String> aliasNomTables, List<String> colonnesSelectionnees, Condition condition) {
        return Selection.selectionner(this, aliasNomTables, colonnesSelectionnees, condition);
    }

    /**
     * permet de comparer l'égalité de deux bases de données en comparant leurs noms et leurs tables
     * @return true si les noms sont égaux, false sinon
     */
    //TODO Refaire
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Base)) return false;
        Base base = (Base) o;
        if (!this.nom.equals(base.nom)) return false;
        if (this.tables.size() != base.tables.size()) return false;
        for (String idTable : this.tables.keySet()) {
            if (!base.contientTable(idTable)) return false;
            if (!this.getTable(idTable).equals(base.getTable(idTable))) return false;
        }
        return true;
    }

    /**
     * la fonction hashCode de la classe Base génère un code de hachage basé sur le nom de la base et les tables qu'elle contient
     * @return le code de hachage de la base de données
     */
    //TODO Refaire
    @Override
    public int hashCode() {
        int result = this.nom.hashCode();
        for (String idTable : this.tables.keySet()) {
            result = 31 * result + this.getTable(idTable).hashCode();
        }
        return result;
    }

    /**
     * la fonction du toString de la classe Base affiche le nom de la base et les noms des tables qu'elle contient
     * @return une chaîne de caractères représentant la base de données
     */
    //TODO Revoir
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Base: ").append(this.nom).append(" (");
        for (String idTable : this.tables.keySet()) {
            sb.append(idTable).append(", ");
        }
        sb.append(")");
        return sb.toString();
    }
}