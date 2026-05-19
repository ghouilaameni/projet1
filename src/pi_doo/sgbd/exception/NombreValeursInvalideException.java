package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une opération est tentée avec un nombre de valeurs invalide.
 * Par exemple, lors de l'insertion d'une ligne avec un nombre de valeurs différent du nombre de colonnes dans la table.
 */
public class NombreValeursInvalideException extends TableException {
    /**
     * Constructeur de l'exception de nombre de valeurs invalide
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public NombreValeursInvalideException(String message) {
        super(message);
    }
}