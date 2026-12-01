package singleton;

public class Singleton {
    private static Singleton instance;
    public int x;
    public int y;

    private Singleton() {
        this(0, 0);
    }

    private Singleton(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public float moyenne(int x, int y) {
        return (x + y) / 2f;
    }

    public int somme(int x, int y) {
        return x + y;
    }

    public int Produit(int x, int y) {
        return x * y;
    }

    public void affiche() {
        System.out.println("x = " + x + ", y = " + y);
    }
}
