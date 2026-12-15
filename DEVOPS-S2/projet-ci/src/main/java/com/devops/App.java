
package com.devops;

// Projet CI : test du declenchement automatique Jenkins
public class App {

    public int additionner(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println("Résultat : " + app.additionner(5, 3));
    }
}
