package tec;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests d'intégration pour le système de transport.
 * <p>
 * Ces tests vérifient le comportement du système complet
 * avec de vrais objets Autobus et PassagerStandard.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class IntegrationTest {

    private Autobus bus;
    private PassagerStandard passager1;
    private PassagerStandard passager2;
    private PassagerStandard passager3;

    @Before
    public void setUp() {
        bus = new Autobus(2, 2); // 2 places assises, 2 debout
        passager1 = new PassagerStandard("Alice", 3);
        passager2 = new PassagerStandard("Bob", 5);
        passager3 = new PassagerStandard("Charlie", 4);
    }

    // ========== Scénarios de montée ==========

    @Test
    public void testMonteeSimple() throws UsagerInvalideException {
        passager1.monterDans(bus);
        
        assertTrue(passager1.estAssis());
        assertEquals(1, bus.getNombrePassagers());
    }

    @Test
    public void testMonteeDeuxPassagers() throws UsagerInvalideException {
        passager1.monterDans(bus);
        passager2.monterDans(bus);
        
        assertTrue(passager1.estAssis());
        assertTrue(passager2.estAssis());
        assertEquals(2, bus.getNombrePassagers());
    }

    @Test
    public void testMonteeQuandPlacesAssisesPleines() throws UsagerInvalideException {
        passager1.monterDans(bus); // assis
        passager2.monterDans(bus); // assis
        passager3.monterDans(bus); // debout
        
        assertTrue(passager1.estAssis());
        assertTrue(passager2.estAssis());
        assertTrue(passager3.estDebout());
    }

    @Test(expected = UsagerInvalideException.class)
    public void testMonteeBusPlein() throws UsagerInvalideException {
        PassagerStandard p1 = new PassagerStandard("P1", 5);
        PassagerStandard p2 = new PassagerStandard("P2", 5);
        PassagerStandard p3 = new PassagerStandard("P3", 5);
        PassagerStandard p4 = new PassagerStandard("P4", 5);
        PassagerStandard p5 = new PassagerStandard("P5", 5);
        
        p1.monterDans(bus); // assis
        p2.monterDans(bus); // assis
        p3.monterDans(bus); // debout
        p4.monterDans(bus); // debout
        p5.monterDans(bus); // Exception!
    }

    // ========== Scénarios de descente ==========

    @Test
    public void testDescenteADestination() throws UsagerInvalideException {
        passager1.monterDans(bus); // destination 3
        
        bus.allerArretSuivant(); // arrêt 1
        assertTrue(passager1.estAssis());
        
        bus.allerArretSuivant(); // arrêt 2
        assertTrue(passager1.estAssis());
        
        bus.allerArretSuivant(); // arrêt 3 - destination!
        assertTrue(passager1.estDehors());
        assertEquals(0, bus.getNombrePassagers());
    }

    @Test
    public void testDescentesPlusieursPassagers() throws UsagerInvalideException {
        passager1.monterDans(bus); // destination 3
        passager2.monterDans(bus); // destination 5
        passager3.monterDans(bus); // destination 4
        
        // Arrêts 1 et 2 - personne ne descend
        bus.allerArretSuivant();
        bus.allerArretSuivant();
        assertEquals(3, bus.getNombrePassagers());
        
        // Arrêt 3 - Alice descend
        bus.allerArretSuivant();
        assertTrue(passager1.estDehors());
        assertEquals(2, bus.getNombrePassagers());
        
        // Arrêt 4 - Charlie descend
        bus.allerArretSuivant();
        assertTrue(passager3.estDehors());
        assertEquals(1, bus.getNombrePassagers());
        
        // Arrêt 5 - Bob descend
        bus.allerArretSuivant();
        assertTrue(passager2.estDehors());
        assertEquals(0, bus.getNombrePassagers());
    }

    // ========== Scénarios de changement de place ==========

    @Test
    public void testChangementDeboutVersAssis() throws UsagerInvalideException {
        PassagerStandard p1 = new PassagerStandard("P1", 10);
        PassagerStandard p2 = new PassagerStandard("P2", 10);
        PassagerStandard p3 = new PassagerStandard("P3", 10);
        PassagerStandard p4 = new PassagerStandard("P4", 3); // descend tôt
        
        // Remplir le bus
        p1.monterDans(bus); // assis
        p2.monterDans(bus); // assis  
        p3.monterDans(bus); // debout
        p4.monterDans(bus); // debout
        
        assertTrue(p3.estDebout());
        
        // Avancer jusqu'à l'arrêt 3 - p4 descend
        bus.allerArretSuivant();
        bus.allerArretSuivant();
        bus.allerArretSuivant();
        
        assertTrue(p4.estDehors());
        // p3 n'a pas de place assise libre, reste debout
        assertTrue(p3.estDebout());
    }

    // ========== Tests de cas limites ==========

    @Test
    public void testBusCapaciteZero() {
        Autobus petitBus = new Autobus(0, 0);
        
        assertTrue(petitBus.estPlein());
        assertTrue(petitBus.estVide());
        assertFalse(petitBus.aPlaceAssise());
        assertFalse(petitBus.aPlaceDebout());
    }

    @Test
    public void testPassagerDestinationZero() throws UsagerInvalideException {
        PassagerStandard p = new PassagerStandard("Test", 0);
        
        p.monterDans(bus);
        assertTrue(p.estAssis());
        
        // Le passager ne descend pas avant l'arrêt 0
        // mais comme on commence à l'arrêt 0, il reste
    }

    @Test
    public void testBusGrandeCapacite() throws UsagerInvalideException {
        Autobus grandBus = new Autobus(100, 200);
        
        for (int i = 0; i < 50; i++) {
            new PassagerStandard("Passager" + i, 10).monterDans(grandBus);
        }
        
        assertEquals(50, grandBus.getNombrePassagers());
        assertTrue(grandBus.aPlaceAssise());
        assertTrue(grandBus.aPlaceDebout());
    }

    // ========== Tests toString ==========

    @Test
    public void testAffichagePassager() throws UsagerInvalideException {
        String strDehors = passager1.toString();
        assertTrue(strDehors.contains("Alice"));
        assertTrue(strDehors.contains("dehors"));
        
        passager1.monterDans(bus);
        String strAssis = passager1.toString();
        assertTrue(strAssis.contains("Alice"));
        assertTrue(strAssis.contains("assis"));
    }

    @Test
    public void testAffichageBus() {
        String str = bus.toString();
        assertTrue(str.contains("arret:0"));
        assertTrue(str.contains("assis:0"));
        assertTrue(str.contains("debout:0"));
    }

    // ========== Tests exception ==========

    @Test
    public void testExceptionContientInfos() {
        try {
            Autobus miniB = new Autobus(0, 0);
            passager1.monterDans(miniB);
            fail("Devrait lever une exception");
        } catch (UsagerInvalideException e) {
            assertNotNull(e.getMessage());
            assertEquals(passager1, e.quelUsager);
        }
    }

    @Test
    public void testUsagerInvalideExceptionToString() {
        UsagerInvalideException e = new UsagerInvalideException("Test message", passager1, bus);
        String str = e.toString();
        assertTrue(str.contains("Test message"));
        assertTrue(str.contains("Alice"));
    }

    // ========== Tests de l'interface Transport ==========

    @Test
    public void testGetArretActuel() {
        assertEquals(0, bus.getArretActuel());
        bus.allerArretSuivant();
        assertEquals(1, bus.getArretActuel());
    }

    // ========== Tests scénario complet ==========

    @Test
    public void testScenarioVoyageComplet() throws UsagerInvalideException {
        // Créer des passagers avec différentes destinations
        PassagerStandard kaylee = new PassagerStandard("Kaylee", 5);
        PassagerStandard jayne = new PassagerStandard("Jayne", 4);
        PassagerStandard inara = new PassagerStandard("Inara", 5);
        
        // Arrêt 1 - départ
        bus.allerArretSuivant();
        assertEquals(1, bus.getArretActuel());
        
        // Kaylee monte
        kaylee.monterDans(bus);
        assertTrue(kaylee.estAssis());
        
        // Arrêt 2
        bus.allerArretSuivant();
        
        // Jayne et Inara montent
        jayne.monterDans(bus);
        inara.monterDans(bus);
        
        assertEquals(3, bus.getNombrePassagers());
        
        // Arrêts 3 et 4
        bus.allerArretSuivant();
        bus.allerArretSuivant();
        
        // Jayne est descendu à l'arrêt 4
        assertTrue(jayne.estDehors());
        assertEquals(2, bus.getNombrePassagers());
        
        // Arrêt 5
        bus.allerArretSuivant();
        
        // Kaylee et Inara sont descendus
        assertTrue(kaylee.estDehors());
        assertTrue(inara.estDehors());
        assertTrue(bus.estVide());
    }

    // ========== Tests 5 passagers, bus capacité 10 (scénario fonctionnel) ==========

    @Test
    public void testScenario5PassagersBusCapacite10() throws UsagerInvalideException {
        Autobus grandBus = new Autobus(5, 5);
        
        for (int i = 1; i <= 5; i++) {
            PassagerStandard p = new PassagerStandard("Passager" + i, 10);
            p.monterDans(grandBus);
        }
        
        assertEquals(5, grandBus.getNombrePassagers());
        // Tous devraient être assis car 5 places assises
        assertEquals(5, grandBus.getPassagersAssis().size());
        assertEquals(0, grandBus.getPassagersDebout().size());
    }

    // ========== Tests 15 passagers, bus capacité 10 (5 refusés) ==========

    @Test
    public void testScenario15PassagersBusCapacite10Refuse5() throws UsagerInvalideException {
        Autobus busLimite = new Autobus(5, 5); // 10 places total
        
        int refuseCount = 0;
        
        for (int i = 1; i <= 15; i++) {
            PassagerStandard p = new PassagerStandard("Passager" + i, 10);
            try {
                p.monterDans(busLimite);
            } catch (UsagerInvalideException e) {
                refuseCount++;
            }
        }
        
        assertEquals(10, busLimite.getNombrePassagers());
        assertEquals(5, refuseCount);
        assertTrue(busLimite.estPlein());
    }
}
