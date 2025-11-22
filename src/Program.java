public class Program {
    public static void main(String[] args) {

        Salarie s1 = new Salarie();

        s1.setMatricule(1);
        s1.setNom("Ahmed");
        s1.setAge(24);
        s1.setSalaire(6700);

        // Affichage via getters
        System.out.println("=== Infos via getters de S1 ===");
        System.out.println("Matricule : " + s1.getMatricule());
        System.out.println("Nom : " + s1.getNom());
        System.out.println("Âge : " + s1.getAge());
        System.out.println("Salaire : " + s1.getSalaire());

        // Affichage via toString()
        System.out.println("\n=== Infos via toString() ===");
        System.out.println(s1);


        System.out.println("=== Tests de validation ===");

        s1.setAge(-5);
        s1.setSalaire(0);

        Salarie s2 = new Salarie(2,"Manal",32,7800);

        System.out.println("\n=== Infos du S2 ===");
        System.out.println(s2);
    }
}
