package singleton;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        try {
            List<Future<Singleton>> instances = new ArrayList<>();
            for (int i = 0; i < 16; i++) {
                instances.add(executor.submit(new Callable<Singleton>() {
                    @Override
                    public Singleton call() {
                        return Singleton.getInstance();
                    }
                }));
            }

            Singleton premiereInstance = instances.get(0).get();
            for (Future<Singleton> instance : instances) {
                if (instance.get() != premiereInstance) {
                    throw new AssertionError("Un seul Singleton doit etre cree");
                }
            }

            premiereInstance.x = 4;
            premiereInstance.y = 6;
            premiereInstance.affiche();
            System.out.println("Somme = " + premiereInstance.somme(
                    premiereInstance.x, premiereInstance.y));
            System.out.println("Moyenne = " + premiereInstance.moyenne(
                    premiereInstance.x, premiereInstance.y));
            System.out.println("Produit = " + premiereInstance.Produit(
                    premiereInstance.x, premiereInstance.y));
            System.out.println("16 appels concurrents partagent une instance.");
        } finally {
            executor.shutdown();
        }
    }
}
