package pi_doo.sgbd.modele;

import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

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
    //TODO Faire un compteur SERIAL global ?

    /**
     * Constructeur de la classe Base. Initialise le nom de la base et la collection de tables
     * 
     * @param nom le nom de la base de données
     */
    public Base(String nom) {
        this.nom = nom;
        this.tables = new HashMap<>();
        this.compteurSerialGlobal = 1;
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
    public int supprimer(String idTable, Condition condition) {
        if (!this.contientTable(idTable)) {
            throw new TableInexistanteException("La table " + idTable + " n'existe pas dans la base " + nom);
        }
        return this.getTable(idTable).supprimer(condition);
    }

    /**
     * Filtre les lignes d'une table spécifique de la base de données en fonction d'une condition
     * 
     * @param idTable l'identifiant de la table
     * @param condition la condition pour sélectionner les lignes à filtrer
     * @return la liste des lignes filtrées
     */
    public Table filtrer(Table table, Condition condition) {
        if (condition == null) {
            return table;
        }
        Schema schemaTable = table.getSchema();
        Table result = new Table(table.getIdTable() + "_selection", schemaTable);

        List<String> nomColonnes = new ArrayList<>();
        for (Colonne col : schemaTable.getColonnes()) {
            nomColonnes.add(col.getIdColonne());
        }

        List<Ligne> lignesTable = new ArrayList<>();

        for (Ligne ligne : table.getLignes()) {
            if (condition.evaluer(ligne, schemaTable)) {
                lignesTable.add(ligne);
            }
        }
        result.insererTout(lignesTable);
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
    public Table projeter(Table table, List<String> colonnesSelectionnees) {
        Schema schemaTable = table.getSchema();
        List<Colonne> colonnesSchema = new ArrayList<>();
        for (String idColonne : colonnesSelectionnees) {
            if (!schemaTable.contientColonne(idColonne)) {
                throw new SelectionException(String.format("La colonne %s n'existe pas dans la table %s", idColonne, table.getIdTable()));
            }
            int index = schemaTable.getIndexColonne(idColonne);
            Colonne colOrigine = schemaTable.getColonnes().get(index);
            colonnesSchema.add(new Colonne(idColonne, colOrigine.getTypeColonne()));
        }

        Schema schemaResultat = new Schema(colonnesSchema);
        Table resultat = new Table(table.getIdTable() + "_projection", schemaResultat);
        for (Ligne ligne : table.getLignes()) {
            List<Valeur> valeursProjetees = new ArrayList<>();
            for (String idColonne : colonnesSelectionnees) {
                int index = schemaTable.getIndexColonne(idColonne);
                valeursProjetees.add(ligne.getValeur(index));
            }
            resultat.inserer(colonnesSelectionnees, valeursProjetees);
        }
        return resultat;
    }

    private List<Ligne> combinerLignesTables(List<Map.Entry<String, Table>> tablesEntries) {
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
    public Table produitCartesien(LinkedHashMap<String, Table> tables) {
        if (tables == null || tables.isEmpty()) {
            throw new SelectionException("Le produit cartésien nécessite au moins une table");
        }

        List<Map.Entry<String, Table>> tablesEntries = new ArrayList<>(tables.entrySet());

        List<String> colonnesResultat = new ArrayList<>();
        List<Colonne> colonnesSchema = new ArrayList<>();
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
        List<Ligne> lignesCombinees = this.combinerLignesTables(tablesEntries);

        Table resultat = new Table(nomResultat.toString(), schemaResultat);
        resultat.insererTout(lignesCombinees);
        return resultat;
    }

    private LinkedHashMap<String, Table> getAliasTables(LinkedHashMap<String, String> aliasNomTables) {
        LinkedHashMap<String, Table> aliasTables = new LinkedHashMap<>();
        for (Map.Entry<String, String> paire : aliasNomTables.entrySet()) {
            String alias = paire.getKey();
            String nomTable = paire.getValue();
            if (!this.contientTable(nomTable)) {
                throw new SelectionException(String.format("> Erreur: La table inconnue : %s", nomTable));
            }
            aliasTables.put(alias, this.getTable(nomTable));
        }
        return aliasTables;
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
        // Création de la map des alias vers les tables correspondantes
        LinkedHashMap<String, Table> tablesSelectionnees = this.getAliasTables(aliasNomTables);

        Table tableCombinee = this.produitCartesien(tablesSelectionnees);
        Table tableFiltree = this.filtrer(tableCombinee, condition);
        if (!colonnesSelectionnees.get(0).equals("*")) {
            Table tableProjetee = this.projeter(tableFiltree, colonnesSelectionnees);
            return tableProjetee;
        } else {
            return tableFiltree;
        }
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