public class Employe {
    private String nom;
    private String prenom;
    private int age;
    private int salaire;

    // Constructeur
    Employe(String nom, int age, String prenom, int salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.salaire = salaire;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAge() {
        return age;
    }

    public int getSalaire() {
        return salaire;
    }

    // Comportement
    public int augmenterSalaire(int pourcentage) {
        salaire += salaire * pourcentage / 100;
        return salaire;
    }

    // setter
    public void setPrenom(String prenom2) {
        prenom = prenom2;
    }
}
