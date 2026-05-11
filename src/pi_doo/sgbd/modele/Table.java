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
    /**
     * Crée une nouvelle table avec un identifiant et un schéma.
     * @param idTable l'identifiant unique de la table
     * @param schema le schéma définissant la structure des colonnes
     */
 * Gère l'insertion, la suppression et la validation des données.
 */
class Table{

    private String idTable;
    private Schema schema;
    private List<Ligne> lignes;
    /**
     * Vérifie que toutes les colonnes fournies existent dans le schéma de la table.
     * @param colonnes la liste des noms de colonnes à vérifier
     * @return true si toutes les colonnes existent, false sinon
     */
    private Map<String, Integer> compteursSerial; // Relie chaque colonne de type SERIAL à son compteur actuel

    public Table(String idTable, Schema schema) {
        this.idTable = idTable;
        this.schema = schema;
        this.lignes = new ArrayList<>();
        this.compteursSerial = new HashMap<>();
    }

    /**
     * Valide qu'une ligne respecte le schéma de la table.
     * Vérifie que le nombre de valeurs correspond et que tous les types sont corrects.
     * @param ligne la ligne à valider
     * @return true si la ligne est valide, false sinon
     */
    private boolean verifierColonnesInsertion(List<String> colonnes) {
        for (String col : colonnes) {
            if (!schema.contientColonne(col)) {
                return false;
            }
        }
        return true;
    }

    private boolean ligneValide(Ligne ligne) {
        // verif que le nombre de valeurs correspond au nombre de colonnes du schema
        if (ligne.getValeurs().size() != schema.getColonnes().size()) {
            return false;
        }
        // parcourt les colonnes du schema dans lordre
        for (int i = 0; i < ligne.getValeurs().size(); i++) {
            // pour chaque position on compare le type attendu et le type reel
            TypeColonne typeColonne = schema.getColonnes().get(i).getTypeColonne();
    /**
     * Insère une nouvelle ligne dans la table.
     * Les colonnes doivent exister et les valeurs doivent correspondre en nombre et en types.
     * Les colonnes de type SERIAL non fournies sont générées automatiquement.
     * @param colonnes les noms des colonnes à insérer
     * @param valeurs les valeurs correspondantes
     * @throws ColonneInexistanteException si une colonne n'existe pas
     * @throws LigneException si la ligne ne respecte pas le schéma
     * @throws NombreValeursInvalideException si une colonne obligatoire est manquante
     */
            Valeur val = ligne.getValeur(i);
            if (val == null || !val.getType().equals(typeColonne)) {
                // si une valeur est null ou que son type ne correspond pas au type attendu, la ligne n'est pas valide
                return false;
            }
        }        
        return true;
    }

    public void inserer(List<String> colonnes, List<Valeur> valeurs) throws ColonneInexistanteException, LigneException, NombreValeursInvalideException {
        if (!verifierColonnesInsertion(colonnes)) {
    /**
     * Génère automatiquement la prochaine valeur unique pour une colonne de type SERIAL.
     * Incrémente le compteur et retourne la nouvelle valeur.
     * @param idColonne l'identifiant de la colonne SERIAL
     * @return la nouvelle valeur générée de type SERIAL
     */
            throw new ColonneInexistanteException("Une ou plusieurs colonnes n'existent pas dans le schéma de la table " + idTable);
        }
        Ligne ligne = genererLigne(colonnes, valeurs);
        if (!ligneValide(ligne)) {
            throw new LigneException("La ligne ne correspond pas au schéma de la table " + idTable);
        }
        lignes.add(ligne);
    }

    private Valeur genererIndexSerial(String idColonne) {
        // recuperer le compteur courant pour cette colonne SERIAL
        // 0 si c la premiere fois, ce qui fera que le premier id généré sera 1
        int compteur = compteursSerial.getOrDefault(idColonne, 0);
        
    /**
     * Construit une ligne complète alignée sur le schéma de la table.
     * Réordonne les valeurs fournies selon l'ordre des colonnes du schéma.
     * Auto-génère les colonnes SERIAL manquantes.
     * @param colonnes les noms des colonnes fournies
     * @param valeurs les valeurs correspondantes
     * @return la ligne complète prête pour insertion
     * @throws NombreValeursInvalideException si une colonne obligatoire non SERIAL est manquante
     */
        compteur++;
        
        // stocker la nouvelle valeur du compteur dans la map
        compteursSerial.put(idColonne, compteur);
        
        // creer et retourner une Valeur de type SERIAL avec le compteur généré
        return new Valeur(TypeColonne.SERIAL, compteur);
    }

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
    /**
     * Supprime toutes les lignes qui satisfont la condition donnée.
     * @param condition la condition à évaluer sur chaque ligne
     * @return le nombre de lignes supprimées
     */
                // colonne non SERIAL et non fournie, ce n est pas valide
                throw new NombreValeursInvalideException("La colonne " + idColonneSchema + " est obligatoire et n a pas été fournie");
            }
        }
        
        // creer et retourner la ligne complete alignée sur le schema
        return new Ligne(valeursComplete);
    }

    public int supprimer(Condition condition) {
        // initialiser le compteur de lignes supprimées
        int compteur = 0;
        
        // boucler de la fin vers le debut pour eviter problemes d'indices lors de suppression
        for (int i = lignes.size() - 1; i >= 0; i--) {
            Ligne ligne = lignes.get(i);
            
            // evaluer la condition sur cette ligne avec le schema
            if (condition.evaluer(ligne, schema)) {
                // condition est vraie, supprimer la ligne a cet indice
    /**
     * Retourne le schéma de la table.
     * @return le schéma définissant la structure de la table
     */
                lignes.remove(i);
                compteur++;
            }
        }
    /**
     * Retourne toutes les lignes de la table.
     * @return la liste des lignes
     */
        
        // retourner le nombre de lignes supprimées
        return compteur;
    }
    /**
     * Affiche le contenu de la table dans la console.
     * Affiche l'identifiant, le schéma et toutes les lignes.
     */

    public Schema getSchema() {
        return schema;
    }

    public List<Ligne> getLignes() {
        return lignes;
    }
    /**
     * Retourne l'identifiant de la table.
     * @return l'identifiant unique de la table
     */

    public void afficher() {
        System.out.println("Table: " + idTable);
        System.out.println("Schéma: " + schema.getColonnes());
        for (Ligne ligne : lignes) {
            ligne.afficher();
        }
    }

    public String getIdTable() {
        return idTable;
    }

}