import tec.*;

/**
 * Programme principal démontrant le fonctionnement du système de transport.
 * <p>
 * Simule un trajet d'autobus avec plusieurs passagers montant et descendant
 * à différents arrêts.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 2.0
 */
public class Simple {

    /**
     * Affiche l'état d'un transport et d'un usager.
     *
     * @param t le transport à afficher
     * @param p l'usager à afficher
     */
    private static void deboguerEtat(Transport t, Usager p) {
        System.out.println("  " + p);
        System.out.println("  " + t);
    }

    /**
     * Affiche un séparateur visuel.
     */
    private static void separateur() {
        System.out.println("─".repeat(50));
    }

    /**
     * Affiche l'état de tous les passagers.
     *
     * @param passagers tableau des usagers à afficher
     */
    private static void afficherEtatPassagers(Usager... passagers) {
        for (Usager p : passagers) {
            System.out.println("  → " + p);
        }
    }

    /**
     * Point d'entrée du programme.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║     SIMULATION DE TRANSPORT EN COMMUN            ║");
        System.out.println("║     Système TEC - Version Finale                 ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        try {
            // Création de l'autobus : 2 places assises, 3 places debout
            Autobus serenity = new Autobus(2, 3);
            System.out.println("🚌 Création du bus 'Serenity'");
            System.out.println("   Capacité: 2 places assises, 3 places debout");
            separateur();

            // Création des passagers avec leurs destinations
            PassagerStandard kaylee = new PassagerStandard("Kaylee", 5);
            PassagerStandard jayne = new PassagerStandard("Jayne", 4);
            PassagerStandard inara = new PassagerStandard("Inara", 5);
            PassagerStandard mal = new PassagerStandard("Mal", 6);
            PassagerStandard wash = new PassagerStandard("Wash", 3);

            System.out.println("👥 Passagers créés:");
            System.out.println("   - Kaylee (destination: arrêt 5)");
            System.out.println("   - Jayne (destination: arrêt 4)");
            System.out.println("   - Inara (destination: arrêt 5)");
            System.out.println("   - Mal (destination: arrêt 6)");
            System.out.println("   - Wash (destination: arrêt 3)");
            separateur();

            // === ARRÊT 1 ===
            serenity.allerArretSuivant();
            System.out.println("\n📍 ARRÊT 1");
            System.out.println("   État du bus: " + serenity);

            // Montée de Kaylee
            System.out.println("\n   🚶 Kaylee monte dans le bus...");
            kaylee.monterDans(serenity);
            System.out.println("   " + kaylee);

            // === ARRÊT 2 ===
            serenity.allerArretSuivant();
            System.out.println("\n📍 ARRÊT 2");
            System.out.println("   État du bus: " + serenity);

            // Montée de Jayne et Wash
            System.out.println("\n   🚶 Jayne monte dans le bus...");
            jayne.monterDans(serenity);
            System.out.println("   " + jayne);

            System.out.println("   🚶 Wash monte dans le bus...");
            wash.monterDans(serenity);
            System.out.println("   " + wash);

            System.out.println("\n   État actuel des passagers:");
            afficherEtatPassagers(kaylee, jayne, wash);

            // === ARRÊT 3 ===
            serenity.allerArretSuivant();
            System.out.println("\n📍 ARRÊT 3");
            System.out.println("   État du bus: " + serenity);

            // Montée d'Inara
            System.out.println("\n   🚶 Inara monte dans le bus...");
            inara.monterDans(serenity);
            System.out.println("   " + inara);

            // Wash descend à son arrêt
            System.out.println("\n   📢 Wash est arrivé à destination!");
            System.out.println("   État actuel des passagers:");
            afficherEtatPassagers(kaylee, jayne, wash, inara);

            // === ARRÊT 4 ===
            serenity.allerArretSuivant();
            System.out.println("\n📍 ARRÊT 4");
            System.out.println("   État du bus: " + serenity);

            // Mal essaie de monter
            System.out.println("\n   🚶 Mal essaie de monter dans le bus...");
            try {
                mal.monterDans(serenity);
                System.out.println("   ✅ " + mal);
            } catch (UsagerInvalideException e) {
                System.out.println("   ❌ Mal n'a pas pu monter: " + e.getMessage());
            }

            // Jayne descend à son arrêt
            System.out.println("\n   📢 Jayne est arrivé à destination!");
            System.out.println("   État actuel des passagers:");
            afficherEtatPassagers(kaylee, jayne, inara, mal);

            // === ARRÊT 5 ===
            serenity.allerArretSuivant();
            System.out.println("\n📍 ARRÊT 5");
            System.out.println("   État du bus: " + serenity);

            // Kaylee et Inara descendent
            System.out.println("\n   📢 Kaylee et Inara sont arrivées à destination!");
            System.out.println("   État actuel des passagers:");
            afficherEtatPassagers(kaylee, jayne, inara, mal);

            // === ARRÊT 6 ===
            serenity.allerArretSuivant();
            System.out.println("\n📍 ARRÊT 6");
            System.out.println("   État du bus: " + serenity);

            // Mal descend
            System.out.println("\n   📢 Mal est arrivé à destination!");
            System.out.println("   État final des passagers:");
            afficherEtatPassagers(kaylee, jayne, wash, inara, mal);

            separateur();
            System.out.println("\n✅ Simulation terminée avec succès!");
            System.out.println("   État final du bus: " + serenity);

        } catch (UsagerInvalideException e) {
            System.err.println("\n❌ ERREUR: " + e.getMessage());
            if (e.quelUsager != null) {
                System.err.println("   Usager concerné: " + e.quelUsager.nom());
            }
        }
    }
}
