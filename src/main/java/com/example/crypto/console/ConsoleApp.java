package com.example.crypto.console;

import com.example.crypto.core.CryptoService;
import java.util.Scanner;

public class ConsoleApp {

    public static void main(String[] args) {
        CryptoService service = new CryptoService();
        Scanner scanner = new Scanner(System.in);
        String lastEncrypted = "";

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Chiffrer un texte");
            System.out.println("2. Déchiffrer le texte");
            System.out.println("3. Calculer SHA-256");
            System.out.println("4. Comparer deux hashes");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            String choix = scanner.nextLine();

            try {
                switch (choix) {
                    case "1":
                        System.out.print("Texte à chiffrer : ");
                        String texte = scanner.nextLine();
                        lastEncrypted = service.encrypt(texte);
                        System.out.println("Résultat : " + lastEncrypted);
                        break;

                    case "2":
                        System.out.print("Texte chiffré : ");
                        String chiffre = scanner.nextLine();
                        System.out.println("Résultat : " + service.decrypt(chiffre));
                        break;

                    case "3":
                        System.out.print("Texte : ");
                        String t = scanner.nextLine();
                        System.out.println("SHA-256 : " + service.sha256(t));
                        break;

                    case "4":
                        System.out.print("Hash 1 : ");
                        String h1 = scanner.nextLine();
                        System.out.print("Hash 2 : ");
                        String h2 = scanner.nextLine();
                        System.out.println(service.compareHashes(h1, h2) ? "✔ Identiques" : "✘ Différents");
                        break;

                    case "0":
                        System.out.println("Au revoir !");
                        return;

                    default:
                        System.out.println("Option invalide.");
                }
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }
}