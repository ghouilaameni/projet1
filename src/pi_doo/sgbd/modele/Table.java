package pi_doo.sgbd.modele;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pi_doo.sgbd.condition.Condition;
import pi_doo.sgbd.exception.ColonneInexistanteException;
import pi_doo.sgbd.exception.LigneException;
import pi_doo.sgbd.exception.NombreValeursInvalideException;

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
    private boolean verifierColonnesInsertion(List<String> colonnes) {
        for (String col : colonnes) {
            if (!schema.contientColonne(col)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Vérifie qu'une ligne respecte le schéma de la table.
     * @param ligne la ligne à valider
     * @return true si la ligne est valide, false sinon
     */
    private boolean ligneValide(Ligne ligne) {
        // verif que le nombre de valeurs correspond au nombre de colonnes du schema
        if (ligne.getValeurs().size() != schema.getColonnes().size()) {
            return false;
        }
        // parcourt les colonnes du schema dans lordre
        for (int i = 0; i < ligne.getValeurs().size(); i++) {
            // pour chaque position on compare le type attendu et le type reel
            TypeColonne typeColonne = schema.getColonnes().get(i).getTypeColonne();
            Valeur val = ligne.getValeur(i);
            if (val == null || !val.getType().equals(typeColonne)) {
                // si une valeur est null ou que son type ne correspond pas au type attendu, la ligne n'est pas valide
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
    public void inserer(List<String> colonnes, List<Valeur> valeurs) throws ColonneInexistanteException, LigneException, NombreValeursInvalideException {
        if (!verifierColonnesInsertion(colonnes)) {
            throw new ColonneInexistanteException("Une ou plusieurs colonnes n'existent pas dans le schéma de la table " + idTable);
        }
        Ligne ligne = genererLigne(colonnes, valeurs);
        if (!ligneValide(ligne)) {
            throw new LigneException("La ligne ne correspond pas au schéma de la table " + idTable);
        }
        lignes.add(ligne);
    }

    /**
     * Génère la prochaine valeur d'une colonne SERIAL.
     * @param idColonne l'identifiant de la colonne SERIAL
     * @return la valeur générée pour la colonne
     */
    private Valeur genererIndexSerial(String idColonne) {
        // recuperer le compteur courant pour cette colonne SERIAL
        // 0 si c la premiere fois, ce qui fera que le premier id généré sera 1
        int compteur = compteursSerial.getOrDefault(idColonne, 0);
        
        compteur++;
        
        // stocker la nouvelle valeur du compteur dans la map
        compteursSerial.put(idColonne, compteur);
        
        // creer et retourner une Valeur de type SERIAL avec le compteur généré
        return new Valeur(TypeColonne.SERIAL, compteur);
    }

    /**
     * Construit une ligne complète alignée sur l'ordre des colonnes du schéma.
     * @param colonnes les colonnes fournies par l'utilisateur
     * @param valeurs les valeurs fournies par l'utilisateur
     * @return une ligne complète prête à être insérée
     * @throws NombreValeursInvalideException si une colonne obligatoire manque
     */
    private Ligne genererLigne(List<String> colonnes, List<Valeur> valeurs) throws NombreValeursInvalideException {
        // creer une liste vide qui contiendra toutes les valeurs dans lordre du schema
        List<Valeur> valeursComplete = new ArrayList<>();
        
        // parcourir chaque colonne du schema dans son ordre
        for (int i = 0; i < schema.getColonnes().size(); i++) {
            // recuperer la colonne courante du schema
            Colonne colonneSchema = schema.getColonnes().get(i);
            String idColonneSchema = colonneSchema.getIdColonne();
            TypeColonne type = colonneSchema.getTypeColonne();
            
            // chercher si cette colonne est dans la liste de colonnes fournies
            int indexDansColonnes = colonnes.indexOf(idColonneSchema);
            
            if (indexDansColonnes != -1) {
                // colonne trouvée dans la liste fournies, prendre sa valeur
                valeursComplete.add(valeurs.get(indexDansColonnes));
            } 
            else if (type == TypeColonne.SERIAL) {
                // colonne SERIAL non fournie, auto-generer sa valeur
                valeursComplete.add(genererIndexSerial(idColonneSchema));
            }
            else {
                // colonne non SERIAL et non fournie, ce n est pas valide
                throw new NombreValeursInvalideException("La colonne " + idColonneSchema + " est obligatoire et n a pas été fournie");
            }
        }
        
        // creer et retourner la ligne complete alignée sur le schema
        return new Ligne(valeursComplete);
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
        return schema;
    }

    /**
     * Retourne la liste des lignes de la table.
     * @return les lignes de la table
     */
    public List<Ligne> getLignes() {
        return lignes;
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