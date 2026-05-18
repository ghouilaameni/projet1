package pi_doo.sgbd.modele;

import java.io.Serializable;

import pi_doo.sgbd.exception.TypeIncompatibleException;

/**
 * Représente une valeur typée stockée dans une ligne.
 * Une valeur est associée à un type de colonne et contient un objet Java brut.
 */
public class Valeur implements Serializable {
    /** Le type de la valeur */
    private TypeColonne type;
    /** L'objet Java brut représentant la valeur */
    private Object valeur;

    /**
     * Crée une valeur typée.
     * @param type le type de la valeur
     * @param valeur l'objet Java représentant la valeur
     */
    public Valeur(TypeColonne type, Object valeur) {
        if ((type == TypeColonne.VARCHAR && !(valeur instanceof String))
            || ((type == TypeColonne.INT || type == TypeColonne.SERIAL) && !(valeur instanceof Integer))) {
            throw new TypeIncompatibleException("Le type en entrée et le type de l'objet sont invalides");
        }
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
    public Integer getInt() {
        if (this.type == TypeColonne.VARCHAR){
            throw new TypeIncompatibleException("Impossible de convertir en int");
        }
        return (Integer)this.valeur;
    }

    /**
     * Retourne la valeur sous forme de chaîne de caractères.
     * @return la valeur convertie en String
     */
    public String getString() {
        if (this.type != TypeColonne.VARCHAR){
            throw new TypeIncompatibleException("Impossible de convertir en String");
        }
        return (String)this.valeur;
    }

    /**
     * Retourne le type de la valeur.
     * @return le type de colonne associé
     */
    public TypeColonne getType() {
        return this.type;
    }

    /**
     * Vérifie si deux valeurs sont égales.
     * @param o l'objet à comparer
     * @return true si les valeurs sont égales, false sinon
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        } else {
            Valeur v = (Valeur) o;
            return this.type == v.type && this.valeur.equals(v.valeur);
        }
    }

    /**
     * Retourne le code de hachage de la valeur
     * @return le code de hachage
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.type, this.valeur);
    }

    /**
     * Retourne une représentation textuelle de la valeur
     * @return la chaîne de caractères représentant la valeur
     */
    @Override
    public String toString() {
        return this.valeur.toString();
    }
}