package singleton;

public class Client {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        if (s1 != s2) {
            throw new AssertionError("Les deux references doivent viser la meme instance");
        }

        s1.x = 4;
        s1.y = 6;
        s1.affiche();
        System.out.println("Somme = " + s2.somme(s2.x, s2.y));
        System.out.println("Moyenne = " + s2.moyenne(s2.x, s2.y));
        System.out.println("Produit = " + s2.Produit(s2.x, s2.y));
    }
}
