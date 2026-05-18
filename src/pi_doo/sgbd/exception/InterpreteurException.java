package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une erreur se produit lors de l'interprétation d'une requête SQL.
 * Par exemple, lorsque la syntaxe de la requête est incorrecte ou lorsque des éléments référencés dans la requête n'existent pas.
 */
public class InterpreteurException extends RuntimeException {
    /**
     * Constructeur de l'exception d'interprétation
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public InterpreteurException(String message) {
        super(message);
    }
}