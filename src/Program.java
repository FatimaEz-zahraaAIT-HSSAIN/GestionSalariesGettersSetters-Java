public class Program {
    public static void main(String[] args) {
        //— Créer un premier salarié s1 via le constructeur
        Salarie s1 = new Salarie();

        //— Modifier ses attributs via les setters
        s1.setMatricule(1);
        s1.setNom("Ahmed");
        s1.setAge(24);
        s1.setSalaire(6700);

        //— Afficher ses informations via les getters
        System.out.println("=== Infos via getters de S1 ===");
        System.out.println("Matricule : " + s1.getMatricule());
        System.out.println("Nom : " + s1.getNom());
        System.out.println("Âge : " + s1.getAge());
        System.out.println("Salaire : " + s1.getSalaire());

        //— Afficher ses informations via la méthode toString()
        System.out.println("\n=== Infos via toString() ===");
        System.out.println(s1);

        //— Tester les validations : tenter d’affecter un âge négatif ou un salaire nul
        System.out.println("=== Tests de validation ===");

        s1.setAge(-5);
        s1.setSalaire(0);

        //— Créer un deuxième salarié s2 en utilisant le constructeur avec paramètres et
        //afficher ses informations. Essayer de vérifier s’il accepte un salaire ou age qui
        //contredit les règles de gestion.
        Salarie s2 = new Salarie(2,"Manal",3,-900);

        System.out.println("\n=== Infos du S2 ===");
        System.out.println(s2);
    }
}
