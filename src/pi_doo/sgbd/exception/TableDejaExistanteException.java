package pi_doo.sgbd.exception;
public class TableDejaExistanteException extends TableException {
    public TableDejaExistanteException(String message) {
        super(message);
    }
}