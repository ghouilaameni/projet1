package pi_doo.sgbd.modele;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;

import pi_doo.sgbd.condition.Condition;
import pi_doo.sgbd.exception.ColonneInexistanteException;
import pi_doo.sgbd.exception.LigneException;
import pi_doo.sgbd.exception.NombreValeursInvalideException;
import pi_doo.sgbd.exception.InsertionException;

/**
 * Représente une table d'une base de données.
 * Une table est composée d'un schéma définissant la structure des colonnes
 * et d'une collection de lignes respectant ce schéma.
 * Gère l'insertion, la suppression et la validation des données.
 */
class Table{
    private String idTable;
    private Schema schema;
    private List<Ligne> lignes;
    private Map<String, Integer> compteursSerial; // Relie chaque colonne de type SERIAL à son compteur actuel

    /**
     * Crée une table avec un identifiant et un schéma donnés.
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
     * Vérifie que toutes les colonnes fournies existent dans le schéma.
     * @param colonnes les noms des colonnes à vérifier
     * @return true si toutes les colonnes existent, false sinon
     */
    private boolean colonnesValides(List<String> colonnes) {
        List<Colonne> colonnesSchema = this.schema.getColonnes();
        int count = 0;
        for (Colonne col : colonnesSchema) {
            if (col.getTypeColonne() == TypeColonne.SERIAL
                    && (!colonnes.contains(col.getIdColonne()) && col.getTypeColonne() != TypeColonne.SERIAL)){
                return false;
            } else {
                count++;
            }
        }
        return count == colonnesSchema.size();
    }

    /**
     * Vérifie qu'une ligne respecte le schéma de la table.
     * @param ligne la ligne à valider
     * @return true si la ligne est valide, false sinon
     */
    private boolean ligneValide(Ligne ligne) {
        List<Colonne> colonnes = schema.getColonnes();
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
     * Insère une nouvelle ligne dans la table.
     * @param colonnes les colonnes fournies pour l'insertion
     * @param valeurs les valeurs associées aux colonnes
     * @throws ColonneInexistanteException si une colonne n'existe pas dans le schéma
     * @throws LigneException si la ligne générée ne correspond pas au schéma
     * @throws NombreValeursInvalideException si une colonne obligatoire n'est pas fournie
     */
    public void inserer(List<String> colonnes, List<Valeur> valeurs) {
        Ligne ligne = genererLigne(colonnes, valeurs);
        if (!ligneValide(ligne)) {
            throw new InsertionException("La ligne ne correspond pas au schéma de la table " + idTable);
        }

        lignes.add(ligne);
    }

    /**
     * Génère la prochaine valeur d'une colonne SERIAL.
     * @param idColonne l'identifiant de la colonne SERIAL
     * @return la valeur générée pour la colonne
     */
    private Valeur genererIndexSerial(String idColonne) {
        int compteur = compteursSerial.getOrDefault(idColonne, 0) + 1;
        compteursSerial.put(idColonne, compteur);
        return new Valeur(TypeColonne.SERIAL, compteur);
    }

    /**
     * Construit une ligne complète alignée sur l'ordre des colonnes du schéma.
     * @param colonnes les colonnes fournies par l'utilisateur
     * @param valeurs les valeurs fournies par l'utilisateur
     * @return une ligne complète prête à être insérée
     * @throws NombreValeursInvalideException si une colonne obligatoire manque
     */
    //TODO recheck
    private Ligne genererLigne(List<String> colonnes, List<Valeur> valeurs) {
        if (!colonnesValides(colonnes)) {
            throw new InsertionException("Une ou plusieurs colonnes sont manquantes pour l'insertion");
        }
        List<Valeur> listeValeurs = new ArrayList<>();
        
        for (int i = 0; i < schema.getColonnes().size(); i++) {
            Colonne colonneActuelle = schema.getColonnes().get(i);
            String idColonne = colonneActuelle.getIdColonne();
            TypeColonne typeActuel = colonneActuelle.getTypeColonne();
            
            if (typeActuel.equals(TypeColonne.SERIAL)){
                listeValeurs.add(genererIndexSerial(idColonne));
            } else {
                int indexDansColonnes = colonnes.indexOf(idColonne);
                /*if (indexDansColonnes == -1) {
                    throw new NombreValeursInvalideException("La colonne " + idColonne + " est obligatoire et n'a pas été fournie");
                }*/
                listeValeurs.add(valeurs.get(indexDansColonnes));
            }
        }
        
        return new Ligne(listeValeurs);
    }

    /**
     * Supprime toutes les lignes qui satisfont la condition donnée.
     * @param condition la condition à évaluer sur chaque ligne
     * @return le nombre de lignes supprimées
     */
    public int supprimer(Condition condition) {
        // initialiser le compteur de lignes supprimées
        int compteur = 0;
        
        // boucler de la fin vers le debut pour eviter problemes d'indices lors de suppression
        for (int i = lignes.size() - 1; i >= 0; i--) {
            Ligne ligne = lignes.get(i);
            
            // evaluer la condition sur cette ligne avec le schema
            if (condition.evaluer(ligne, schema)) {
                // condition est vraie, supprimer la ligne a cet indice
                lignes.remove(i);
                compteur++;
            }
        }
        
        // retourner le nombre de lignes supprimées
        return compteur;
    }

    /**
     * Retourne le schéma de la table.
     * @return le schéma de la table
     */
    public Schema getSchema() {
        return this.schema;
    }

    /**
     * Retourne la liste des lignes de la table.
     * @return les lignes de la table
     */
    public List<Ligne> getLignes() {
        return Collections.unmodifiableList(this.lignes);
    }

    /**
     * Affiche le contenu de la table.
     */
    public void afficher() {
        System.out.println("Table: " + idTable);
        System.out.println("Schéma: " + schema.getColonnes());
        for (Ligne ligne : lignes) {
            ligne.afficher();
        }
    }

    /**
     * Retourne l'identifiant de la table.
     * @return l'identifiant de la table
     */
    public String getIdTable() {
        return idTable;
    }

}