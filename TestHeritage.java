package techstore;

public class TestHeritage {
    public static void main(String[] args) {
    	Adulte a1 = new Adulte("Amine", 35, "20111222", "Ingénieur");
    	a1.afficherIdentite();
    	Enfant e1 = new Enfant("Sami", 10, "50333444", "École primaire");
    	Bebe b1 = new Bebe("Lina",1, "98555666", true);

        System.out.println(a1);
        System.out.println(e1);
        System.out.println(b1);
        
        System.out.println("Nom de l'adulte : " + a1.getNom());
        TypePersonne type = TypePersonne.ADULTE;
        System.out.println(type);
        for (TypePersonne t : TypePersonne.values()) {
            System.out.println(t);
        }
    }
}

