package pi_doo.sgbd.modele;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import pi_doo.sgbd.condition.Condition;
import pi_doo.sgbd.exception.ColonneInexistanteException;
import pi_doo.sgbd.exception.InsertionException;
import pi_doo.sgbd.exception.LigneException;
import pi_doo.sgbd.exception.NombreValeursInvalideException;

/**
 * Représente une table dans la base de données, avec un identifiant, un schéma et une liste de lignes.
 */
public class Table implements Serializable {
    /** Compteur global pour générer des valeurs uniques pour les colonnes SERIAL */
    private static int compteurSerialGlobal = 1;
    /** L'identifiant de la table */
    private String idTable;
    /** Le schéma de la table, définissant les colonnes et leurs types */
    private Schema schema;
    /** La liste des lignes de la table */
    private List<Ligne> lignes;
    /** Relie chaque colonne de type SERIAL à son compteur actuel */
    private Map<String, Integer> compteursSerial; // Relie chaque colonne de type SERIAL à son compteur actuel
    private static final int MIN_LONGUEUR_TO_STRING = 15;

    /**
     * Crée une table avec un identifiant et un schéma donnés
     * 
     * @param idTable l'identifiant de la table
     * @param schema le schéma de la table
     */
    public Table(String idTable, Schema schema) {
        this.idTable = idTable;
        this.schema = schema;
        this.lignes = new ArrayList<>();
        this.compteursSerial = new HashMap<>();
    }

    /**
     * Vérifie que toutes les colonnes fournies existent dans le schéma
     * 
     * @param colonnes les noms des colonnes à vérifier
     * @return true si toutes les colonnes existent, false sinon
     */
    private boolean colonnesValides(List<String> colonnes) {
        List<Colonne> colonnesSchema = this.schema.getColonnes();
        int count = 0;
        for (Colonne col : colonnesSchema) {
            if (col.getTypeColonne() == TypeColonne.SERIAL) {
                if (colonnes.contains(col.getIdColonne())) {
                    return false;
                }
            } else if (!colonnes.contains(col.getIdColonne())) {
                return false;
            } else {
                count++;
            }
        }
        return count == colonnes.size();
    }

    /**
     * Vérifie qu'une ligne respecte le schéma de la table
     * 
     * @param ligne la ligne à valider
     * @return true si la ligne est valide, false sinon
     */
    private boolean ligneValide(Ligne ligne) {
        List<Colonne> colonnes = this.schema.getColonnes();
        if (ligne.getValeurs().size() != colonnes.size()) {
            return false;
        }

        for (int i = 0; i < ligne.getValeurs().size(); i++) {
            TypeColonne typeColonne = colonnes.get(i).getTypeColonne();
            Valeur val = ligne.getValeur(i);
            if (val == null || !typeColonne.equals(val.getType())) {
                return false;
            }
        }

        return true;
    }

    /**
     * Génère la prochaine valeur d'une colonne SERIAL
     * 
     * @param idColonne l'identifiant de la colonne SERIAL
     * @return la valeur générée pour la colonne
     */
    private static Valeur genererIndexSerial(String idColonne) {
        return new Valeur(TypeColonne.SERIAL, compteurSerialGlobal++);
    }

    /**
     * Construit une ligne complète alignée sur l'ordre des colonnes du schéma
     * 
     * @param colonnes les colonnes fournies par l'utilisateur
     * @param valeurs les valeurs fournies par l'utilisateur
     * @return une ligne complète prête à être insérée
     * @throws NombreValeursInvalideException si une colonne obligatoire manque
     */
    private Ligne genererLigne(List<String> colonnes, List<Valeur> valeurs) {
        if (!this.colonnesValides(colonnes)) {
            throw new InsertionException("Une ou plusieurs colonnes sont manquantes pour l'insertion");
        } else if (colonnes.size() != valeurs.size()) {
            throw new InsertionException("Le nombre de colonnes et de valeurs doit être égal");
        }

        List<Valeur> listeValeurs = new ArrayList<>();
        
        for (int i = 0; i < this.schema.getColonnes().size(); i++) {
            Colonne colonneActuelle = this.schema.getColonnes().get(i);
            String idColonne = colonneActuelle.getIdColonne();
            TypeColonne typeActuel = colonneActuelle.getTypeColonne();
            
            if (typeActuel.equals(TypeColonne.SERIAL)){
                listeValeurs.add(this.genererIndexSerial(idColonne));
            } else {
                int indexDansColonnes = colonnes.indexOf(idColonne);
                listeValeurs.add(valeurs.get(indexDansColonnes));
            }
        }
        return new Ligne(listeValeurs);
    }

    /**
     * Insère une nouvelle ligne dans la table
     * 
     * @param colonnes les colonnes fournies pour l'insertion
     * @param valeurs les valeurs associées aux colonnes
     * @throws ColonneInexistanteException si une colonne n'existe pas dans le schéma
     * @throws LigneException si la ligne générée ne correspond pas au schéma
     * @throws NombreValeursInvalideException si une colonne obligatoire n'est pas fournie
     */
    public void insererLigne(List<String> colonnes, List<Valeur> valeurs) {
        Ligne ligne = this.genererLigne(colonnes, valeurs);
        if (!this.ligneValide(ligne)) {
            throw new InsertionException("La ligne ne correspond pas au schéma de la table " + this.idTable);
        }
        this.lignes.add(ligne);
    }

    /**
     * Insère plusieurs lignes dans la table
     * 
     * @param lignes la liste des lignes à insérer
     * @throws LigneException si une ligne ne correspond pas au schéma
     */
    public void insererLignes(List<Ligne> lignes) {
        for (Ligne ligne : lignes) {
            if (!this.ligneValide(ligne)) {
                throw new InsertionException("Une ligne ne correspond pas au schéma de la table " + this.idTable);
            }
        }
        this.lignes.addAll(lignes);
    }

    /**
     * Supprime toutes les lignes de la table
     * 
     * @return le nombre de lignes supprimées
     */
    private int supprimerToutesLignes() {
        int count = this.lignes.size();
        this.lignes.clear();
        return count;
    }

    /**
     * Supprime toutes les lignes qui satisfont la condition donnée
     * 
     * @param condition la condition à évaluer sur chaque ligne
     * @return le nombre de lignes supprimées
     */
    public int supprimerLignes(Condition condition) {
        if (condition == null) {
            return this.supprimerToutesLignes();
        }
        int nbLignes = this.lignes.size();
        for (Iterator<Ligne> iter = this.lignes.iterator(); iter.hasNext();) {
            if (condition.evaluer(iter.next(), this.schema)) {
                iter.remove();
            }
        }
        return nbLignes - this.lignes.size();
    }

    /**
     * Retourne le schéma de la table
     * 
     * @return le schéma de la table
     */
    public Schema getSchema() {
        return this.schema;
    }

    /**
     * Retourne la liste des lignes de la table
     * 
     * @return les lignes de la table
     */
    public List<Ligne> getLignes() {
        return Collections.unmodifiableList(this.lignes);
    }

    /**
     * Retourne l'identifiant de la table
     * 
     * @return l'identifiant de la table
     */
    public String getIdTable() {
        return this.idTable;
    }

    /**
     * Retourne une ligne spécifique de la table
     * 
     * @param index l'index de la ligne à retourner
     * @return la ligne à l'index donné
     */

    public Ligne getLigne(int index){
       return this.lignes.get(index);
    }


    private String formatString(String s) {
        return s + " ".repeat(Math.max(0, Table.MIN_LONGUEUR_TO_STRING - s.length()));
    }

    /**
     * Retourne une représentation textuelle de la table, avec son schéma et ses lignes
     * 
     * @return une chaîne de caractères représentant la table
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder separateur = new StringBuilder();

        sb.append("> Table: ").append(this.idTable).append("\n");
        sb.append("| ");
        separateur.append("| ");
        for (Colonne col : this.schema.getColonnes()) {
            sb.append(" ").append(this.formatString(col.toString())).append(" |");
            separateur.append("-".repeat(Table.MIN_LONGUEUR_TO_STRING+1)).append(" |");
        }
        sb.append("\n").append(separateur).append("\n");

        for (Ligne ligne : this.lignes) {
            sb.append("| ");
            for (int i = 0; i < ligne.getValeurs().size(); i++) {
                Valeur val = ligne.getValeur(i);
                sb.append(" ").append(this.formatString(val.toString())).append(" |");
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}