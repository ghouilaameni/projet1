package pi_doo.sgbd.exception ;

public class ColonneDejaExistanteException extends TableException {
    public ColonneDejaExistanteException(String message) {
        super(message);
    }
}