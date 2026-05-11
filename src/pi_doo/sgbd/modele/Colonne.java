package pi_doo.sgbd.modele;

public class Colonne{
    private String idColonne;
    private TypeColonne typeColonne;

    public Colonne(String idColonne, TypeColonne typeColonne) {
        this.idColonne = idColonne;
        this.typeColonne = typeColonne;
    }

    public String getIdColonne() {
        return this.idColonne;
    }
    
    public TypeColonne getTypeColonne() {
        return this.typeColonne;
    }

    public void afficher() {
        System.out.println("Colonne: " + this.idColonne + " Type: " + this.typeColonne);
    }
}