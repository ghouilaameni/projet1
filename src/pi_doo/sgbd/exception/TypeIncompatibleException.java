package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une opération est tentée sur des types de données incompatibles.
 * Par exemple, lors de l'évaluation d'une condition ou de l'insertion de données dans une colonne avec un type incompatible.
 */
public class TypeIncompatibleException extends LigneException {
    /**
     * Constructeur de l'exception de type incompatible
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public TypeIncompatibleException(String message) {
        super(message);
    }
}