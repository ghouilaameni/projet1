package pi_doo.sgbd.condition;

import pi_doo.sgbd.exception.ConditionInvalideException;
import pi_doo.sgbd.exception.TypeIncompatibleException;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.TypeColonne;
import pi_doo.sgbd.modele.Valeur;

/**
 * Représente une condition de comparaison entre deux opérandes
 */
public class ConditionComparaison implements Condition{
    private Operande gauche;
    private Operande droite;
    private OperateurComparaison operateur;

    /**
     * Crée une condition de comparaison à partir de deux opérandes et d'un opérateur de comparaison
     * 
     * @param gauche l'opérande de gauche
     * @param operateur l'opérateur de comparaison
     * @param droite l'opérande de droite
     */
    public ConditionComparaison(Operande gauche, OperateurComparaison operateur, Operande droite) {
        this.gauche = gauche;
        this.droite = droite;
        this.operateur = operateur;
    }

    /**
     * Évalue la condition de comparaison pour une ligne donnée et un schéma
     * 
     * @param ligne la ligne à évaluer
     * @param schema le schéma de la table à laquelle appartient la ligne
     * @return true si la condition est satisfaite, false sinon
     * @throws ConditionInvalideException si l'opérateur de comparaison est invalide
     * @throws TypeIncompatibleException si les types des opérandes sont incompatibles pour la comparaison
     */
    public boolean evaluer(Ligne ligne, Schema schema)   {
        Valeur valGauche = gauche.evaluer(ligne, schema);
        Valeur valDroite = droite.evaluer(ligne, schema);
        return comparer(valGauche, valDroite);
    }

    /**
<<<<<<< HEAD
     * Vérifie si deux types de colonnes sont compatibles pour une comparaison
=======
     * Vérifie si les types de deux colonnes sont compatibles pour la comparaison
>>>>>>> 5788195a90be4fa7afba0b5f4a0d68fd949483c3
     * 
     * @param typeA le type de la première colonne
     * @param typeB le type de la deuxième colonne
     * @return true si les types sont compatibles, false sinon
     */
    private boolean typesCompatibles(TypeColonne typeA, TypeColonne typeB) {
        if (typeA.equals(typeB)) {
            return true;
        }
        boolean condA = typeA.equals(TypeColonne.INT) || typeA.equals(TypeColonne.SERIAL);
        boolean condB = typeB.equals(TypeColonne.INT) || typeB.equals(TypeColonne.SERIAL);
        return condA && condB;
    }
<<<<<<< HEAD

    /**
     * Gère la comparaison de deux chaînes de caractères
=======
    /**
     * Gère la comparaison de deux valeurs de type chaîne de caractères.
>>>>>>> 5788195a90be4fa7afba0b5f4a0d68fd949483c3
     * 
     * @param a la première valeur
     * @param b la deuxième valeur
     * @return true si la comparaison est vraie, false sinon
     */
    private boolean gestionComparaisonString(Valeur a, Valeur b) {
        int comparaison = a.getString().compareTo(b.getString());
        return switch (operateur) {
            case EGAL -> comparaison == 0;
            case SUPERIEUR -> comparaison > 0;
            case INFERIEUR -> comparaison < 0;
            default -> throw new ConditionInvalideException("Opérateur de comparaison invalide pour les chaînes de caractères: " + operateur);
        };
    }

    /**
<<<<<<< HEAD
     * Gère la comparaison de deux entiers
=======
     * Gère la comparaison de deux valeurs de type entier.
>>>>>>> 5788195a90be4fa7afba0b5f4a0d68fd949483c3
     * 
     * @param a la première valeur
     * @param b la deuxième valeur
     * @return true si la comparaison est vraie, false sinon
     */
    private boolean gestionComparaisonInt(Valeur a, Valeur b) {
        int valA = a.getInt();
        int valB = b.getInt();
        return switch (operateur) {
            case EGAL -> valA == valB;
            case SUPERIEUR -> valA > valB;
            case INFERIEUR -> valA < valB;
            default -> throw new ConditionInvalideException("Opérateur de comparaison invalide pour les entiers: " + operateur);
        };
    }

    /**
     * Compare deux valeurs en fonction de l'opérateur de comparaison
     * 
     * @param a la première valeur
     * @param b la deuxième valeur
     * @return true si la comparaison est vraie, false sinon
     * @throws TypeIncompatibleException si les types des valeurs sont incompatibles pour la comparaison
     */
    public boolean comparer(Valeur a, Valeur b) {
        if (!typesCompatibles(a.getType(), b.getType())) {
            throw new TypeIncompatibleException(String.format("> Erreur: Types incompatibles pour la comparaison : %s et %s", a.getType(), b.getType()));
        }

        if (a.getType().equals(TypeColonne.VARCHAR)) {
            return this.gestionComparaisonString(a, b);
        } else {
            return this.gestionComparaisonInt(a, b);
        }
    }
}