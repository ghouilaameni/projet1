package pi_doo.sgbd.modele;

/**
 * Représente une valeur typée stockée dans une ligne.
 * Une valeur est associée à un type de colonne et contient un objet Java brut.
 */
public class Valeur {
    private TypeColonne type;
    private Object valeur;

    /**
     * Crée une valeur typée.
     * @param type le type de la valeur
     * @param valeur l'objet Java représentant la valeur
     */
    public Valeur(TypeColonne type, Object valeur) {
        this.type = type;
        this.valeur = valeur;
    }

    /**
     * Retourne la valeur brute.
     * @return la valeur stockée
     */
    public Object getValeur() {
        return this.valeur;
    }
    
    /**
     * Retourne la valeur sous forme d'entier.
     * @return la valeur convertie en int
     */
    public int getInt() {
        return (int) this.valeur;
    }

    /**
     * Retourne la valeur sous forme de chaîne de caractères.
     * @return la valeur convertie en String
     */
    public String getString() {
        return (String) this.valeur;
    }

    /**
     * Retourne le type de la valeur.
     * @return le type de colonne associé
     */
    public TypeColonne getType() {
        return this.type;
    }
}