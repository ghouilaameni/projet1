package pi_doo.sgbd.modele;

public class Colonne{
    private String idColonne;
    private TypeColonne typeColonne;

    public Colonne(String idColonne, TypeColonne typeColonne) {
        this.idColonne = idColonne;
        this.typeColonne = typeColonne;
    }

    public String getIdColonne() {
        return idColonne;
    }
    public TypeColonne getTypeColonne() {
        return typeColonne;
    }
    public void afficher() {
        System.out.println("Colonne: " + idColonne + " Type: " + typeColonne);
    }
}