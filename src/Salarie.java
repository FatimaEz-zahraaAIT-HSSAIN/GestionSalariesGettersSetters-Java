public class Salarie {

    //— matricule, nom, age, salaire : tous les attributs doivent être private
    private int matricule;
    private String nom;
    private int age;
    private double salaire;

    // Constructeur
    public Salarie() {}
    public Salarie(int matricule, String nom, int age, double salaire) {
        this.matricule = matricule;
        this.nom = nom;
        this.age = age;
        this.salaire = salaire;
    }

    // Getters et Setters
    public int getMatricule() {
        return matricule;
    }

    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
        return age;
    }

    public double getSalaire() {
        return salaire;
    }

    //— Ajouter une règle de gestion pour que le salaire doit être supérieur à 0
    public void setSalaire(double salaire) {
        if (salaire > 0) {
            this.salaire = salaire;
        } else {
            System.out.println("\nSalaire invalide : " + salaire + ".\nLe salaire doit être > 0.");
        }
    }

    //— Ajouter une règle pour que l’âge doit être compris entre 18 et 65 ans
    public void setAge(int age) {
        if (age >= 18 && age <= 65) {
            this.age = age;
        } else {
            System.out.println("\nÂge invalide : " + age + ".\nL'âge doit être entre 18 et 65 ans.");
        }
    }

    //— Ajouter (redéfinir) la méthode toString() qui retourne le détail d’un salarié
    @Override
    public String toString() {
        return "Salarié : \n" +
                "Matricule = " + matricule + "\n" +
                "Nom = " + nom + "\n" +
                "Âge = " + age + " ans\n" +
                "Salaire = " + salaire + " DH\n";
    }

}
