package pi_doo.sgbd.modele;

import java.io.Serializable;

/**
 * Représente les types de colonnes possibles.
 */
public enum TypeColonne implements Serializable {
    /** Type de colonne chaîne de caractères */
    VARCHAR,
    /** Type de colonne entier */
    INT,
    /** Type de colonne séquentielle */
    SERIAL
}