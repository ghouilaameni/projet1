package pi_doo.sgbd.condition;
import pi_doo.sgbd.modele.Schema;
import pi_doo.sgbd.modele.TypeColonne;
import pi_doo.sgbd.modele.Valeur;
import pi_doo.sgbd.modele.Ligne;
import pi_doo.sgbd.exception.TypeIncompatibleException;
import pi_doo.sgbd.exception.ConditionInvalideException;
import pi_doo.sgbd.exception.SGBDException;

public class ConditionComparaison implements Condition{
    private Operande gauche;
    private Operande droite;
    private OperateurComparaison operateur;

    public ConditionComparaison(Operande gauche, OperateurComparaison operateur, Operande droite) {
        this.gauche = gauche;
        this.droite = droite;
        this.operateur = operateur;
    }

    public boolean evaluer(Ligne ligne,Schema schema)  {
    
        Valeur valGauche = gauche.evaluer(ligne, schema);
        Valeur valDroite = droite.evaluer(ligne, schema);
        try {
            return comparer(valGauche, valDroite);
        } catch (TypeIncompatibleException | ConditionInvalideException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public boolean comparer(Valeur a, Valeur b) throws TypeIncompatibleException, ConditionInvalideException {

        boolean condA = a.getType() == TypeColonne.INT || a.getType() == TypeColonne.SERIAL;
        boolean condB = b.getType() == TypeColonne.INT || b.getType() == TypeColonne.SERIAL;
        if (a.getType() != b.getType() && !(condA && condB)) {
            throw new TypeIncompatibleException("Types incompatibles pour la comparaison : " + a.getType() + " et " + b.getType());
        }
        if (condA && condB)
        {
        int valA = a.getInt();
        int valB = b.getInt();
        switch (operateur) {
            case EGAL:
                return valA == valB;
            case SUPERIEUR:
                return valA > valB;
            case INFERIEUR:
                return valA < valB;
            default:
                throw new ConditionInvalideException("Opérateur de comparaison invalide: " + operateur);
        }
    }
        else if (a.getType() == TypeColonne.VARCHAR) {
            String strA = a.getString();
            String strB = b.getString();
            if (operateur == OperateurComparaison.EGAL) {
                return strA.equals(strB); 
            } else {
                throw new ConditionInvalideException("Opérateur " + operateur + " impossible sur du texte.");
            }
        }
        else {
            throw new ConditionInvalideException("Type de colonne non supporté pour la comparaison: " + a.getType());
        }
    }
        
}