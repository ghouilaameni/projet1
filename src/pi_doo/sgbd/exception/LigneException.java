package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une erreur se produit lors de l'exécution d'une opération sur une ligne.
 * Par exemple, lors de l'insertion ou de la mise à jour d'une ligne avec des valeurs invalides.
 */
public class LigneException extends ModelException {
    /**
     * Constructeur de l'exception de ligne
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public LigneException(String message) {
        super(message);
    }
}