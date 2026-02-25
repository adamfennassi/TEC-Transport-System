package tec;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

/**
 * Tests unitaires avec Mockito pour la classe Autobus.
 * <p>
 * Ces tests utilisent des mocks pour isoler le comportement de l'autobus
 * sans dépendre de l'implémentation réelle du Passager.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
@RunWith(MockitoJUnitRunner.class)
public class AutobusMockitoTest {

    @Mock
    private Passager mockPassager1;
    
    @Mock
    private Passager mockPassager2;
    
    @Mock
    private Passager mockPassager3;

    private Autobus bus;

    @Before
    public void setUp() {
        bus = new Autobus(2, 3); // 2 places assises, 3 debout
    }

    // ========== Tests de capacité ==========

    /**
     * Test: Bus vide a des places assises disponibles.
     */
    @Test
    public void testAPlaceAssiseInitial() {
        assertTrue(bus.aPlaceAssise());
        assertEquals(2, bus.getPlacesAssisesLibres());
    }

    /**
     * Test: Bus vide a des places debout disponibles.
     */
    @Test
    public void testAPlaceDeboutInitial() {
        assertTrue(bus.aPlaceDebout());
        assertEquals(3, bus.getPlacesDeboutLibres());
    }

    /**
     * Test: Bus plein de passagers assis n'a plus de place assise.
     */
    @Test
    public void testPlusPlaceAssise() {
        bus.demanderPlaceAssise(mockPassager1);
        bus.demanderPlaceAssise(mockPassager2);
        
        assertFalse(bus.aPlaceAssise());
        assertEquals(0, bus.getPlacesAssisesLibres());
    }

    /**
     * Test: Bus plein de passagers debout n'a plus de place debout.
     */
    @Test
    public void testPlusPlaceDebout() {
        bus.demanderPlaceDebout(mockPassager1);
        bus.demanderPlaceDebout(mockPassager2);
        bus.demanderPlaceDebout(mockPassager3);
        
        assertFalse(bus.aPlaceDebout());
        assertEquals(0, bus.getPlacesDeboutLibres());
    }

    // ========== Tests de demande de place ==========

    /**
     * Test: Demander une place assise ajoute le passager et appelle accepterPlaceAssise.
     */
    @Test
    public void testDemanderPlaceAssise() {
        bus.demanderPlaceAssise(mockPassager1);
        
        verify(mockPassager1).accepterPlaceAssise();
        assertEquals(1, bus.getPassagersAssis().size());
        assertTrue(bus.aPlaceAssise());
    }

    /**
     * Test: Demander une place debout ajoute le passager et appelle accepterPlaceDebout.
     */
    @Test
    public void testDemanderPlaceDebout() {
        bus.demanderPlaceDebout(mockPassager1);
        
        verify(mockPassager1).accepterPlaceDebout();
        assertEquals(1, bus.getPassagersDebout().size());
        assertTrue(bus.aPlaceDebout());
    }

    /**
     * Test: Demander place assise quand c'est plein n'ajoute pas le passager.
     */
    @Test
    public void testDemanderPlaceAssiseQuandPlein() {
        // Remplir les places assises
        bus.demanderPlaceAssise(mockPassager1);
        bus.demanderPlaceAssise(mockPassager2);
        
        // Créer un nouveau mock pour le 3ème passager
        Passager mockPassager3 = mock(Passager.class);
        bus.demanderPlaceAssise(mockPassager3);
        
        // Le 3ème passager ne doit pas avoir reçu d'appel
        verify(mockPassager3, never()).accepterPlaceAssise();
        assertEquals(2, bus.getPassagersAssis().size());
    }

    /**
     * Test: Passager déjà assis ne peut pas re-demander une place assise.
     */
    @Test(expected = IllegalStateException.class)
    public void testDemanderPlaceAssiseDejaAssis() {
        when(mockPassager1.estAssis()).thenReturn(true);
        
        bus.demanderPlaceAssise(mockPassager1);
    }

    /**
     * Test: Passager déjà debout ne peut pas demander une place debout.
     */
    @Test(expected = IllegalStateException.class)
    public void testDemanderPlaceDeboutDejaDebout() {
        when(mockPassager1.estDebout()).thenReturn(true);
        
        bus.demanderPlaceDebout(mockPassager1);
    }

    /**
     * Test: Passager null lève NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void testDemanderPlaceAssiseNull() {
        bus.demanderPlaceAssise(null);
    }

    /**
     * Test: Passager null pour place debout lève NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void testDemanderPlaceDeboutNull() {
        bus.demanderPlaceDebout(null);
    }

    // ========== Tests de changement de place ==========

    /**
     * Test: Changer de debout à assis quand place disponible.
     */
    @Test
    public void testDemanderChangerEnAssis() {
        bus.demanderPlaceDebout(mockPassager1);
        
        bus.demanderChangerEnAssis(mockPassager1);
        
        verify(mockPassager1).accepterPlaceAssise();
        assertEquals(1, bus.getPassagersAssis().size());
        assertEquals(0, bus.getPassagersDebout().size());
    }

    /**
     * Test: Changer de assis à debout quand place disponible.
     */
    @Test
    public void testDemanderChangerEnDebout() {
        bus.demanderPlaceAssise(mockPassager1);
        
        bus.demanderChangerEnDebout(mockPassager1);
        
        verify(mockPassager1).accepterPlaceDebout();
        assertEquals(0, bus.getPassagersAssis().size());
        assertEquals(1, bus.getPassagersDebout().size());
    }

    /**
     * Test: Changer de debout à assis quand plus de place assise.
     */
    @Test
    public void testDemanderChangerEnAssisQuandPlein() {
        bus.demanderPlaceDebout(mockPassager1);
        bus.demanderPlaceAssise(mockPassager2);
        bus.demanderPlaceAssise(mockPassager3);
        
        // Plus de place assise
        Passager mock = mock(Passager.class);
        bus.demanderPlaceDebout(mock);
        bus.demanderChangerEnAssis(mock);
        
        // Le passager ne doit pas avoir changé
        verify(mock, never()).accepterPlaceAssise();
        assertEquals(1, bus.getPassagersDebout().size());
    }

    /**
     * Test: Changer passager qui n'est pas dans le bus.
     */
    @Test
    public void testDemanderChangerPassagerPasDansBus() {
        Passager passagerExterne = mock(Passager.class);
        
        bus.demanderChangerEnAssis(passagerExterne);
        
        verify(passagerExterne, never()).accepterPlaceAssise();
    }

    // ========== Tests de sortie ==========

    /**
     * Test: Demander sortie d'un passager assis.
     */
    @Test
    public void testDemanderSortiePassagerAssis() {
        bus.demanderPlaceAssise(mockPassager1);
        
        bus.demanderSortie(mockPassager1);
        
        verify(mockPassager1).accepterSortie();
        assertEquals(0, bus.getPassagersAssis().size());
        assertTrue(bus.estVide());
    }

    /**
     * Test: Demander sortie d'un passager debout.
     */
    @Test
    public void testDemanderSortiePassagerDebout() {
        bus.demanderPlaceDebout(mockPassager1);
        
        bus.demanderSortie(mockPassager1);
        
        verify(mockPassager1).accepterSortie();
        assertEquals(0, bus.getPassagersDebout().size());
    }

    /**
     * Test: Demander sortie d'un passager qui n'est pas dans le bus.
     */
    @Test
    public void testDemanderSortiePassagerPasDansBus() {
        Passager passagerExterne = mock(Passager.class);
        
        bus.demanderSortie(passagerExterne);
        
        // accepterSortie ne doit PAS être appelé si le passager n'était pas dans le bus
        verify(passagerExterne, never()).accepterSortie();
    }

    /**
     * Test: Sortie null lève NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void testDemanderSortieNull() {
        bus.demanderSortie(null);
    }

    // ========== Tests allerArretSuivant ==========

    /**
     * Test: Aller à l'arrêt suivant incrémente le compteur.
     */
    @Test
    public void testAllerArretSuivant() {
        assertEquals(0, bus.getArretActuel());
        
        bus.allerArretSuivant();
        
        assertEquals(1, bus.getArretActuel());
    }

    /**
     * Test: Aller à l'arrêt suivant notifie tous les passagers.
     */
    @Test
    public void testAllerArretSuivantNotifiePassagers() {
        bus.demanderPlaceAssise(mockPassager1);
        bus.demanderPlaceDebout(mockPassager2);
        
        bus.allerArretSuivant();
        
        verify(mockPassager1).nouvelArret(bus, 1);
        verify(mockPassager2).nouvelArret(bus, 1);
    }

    /**
     * Test: Plusieurs arrêts successifs.
     */
    @Test
    public void testPlusieursArrets() {
        bus.allerArretSuivant();
        bus.allerArretSuivant();
        bus.allerArretSuivant();
        
        assertEquals(3, bus.getArretActuel());
    }

    // ========== Tests de validation du constructeur ==========

    /**
     * Test: Capacité assise négative lève exception.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testCapaciteAssiseNegative() {
        new Autobus(-1, 5);
    }

    /**
     * Test: Capacité debout négative lève exception.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testCapaciteDeboutNegative() {
        new Autobus(5, -1);
    }

    /**
     * Test: Capacités à zéro sont valides.
     */
    @Test
    public void testCapacitesZero() {
        Autobus petitBus = new Autobus(0, 0);
        
        assertFalse(petitBus.aPlaceAssise());
        assertFalse(petitBus.aPlaceDebout());
        assertTrue(petitBus.estPlein());
    }

    /**
     * Test: Constructeur avec une seule capacité.
     */
    @Test
    public void testConstructeurUneCapacite() {
        Autobus b = new Autobus(5);
        
        assertEquals(5, b.getCapaciteAssise());
        assertEquals(5, b.getCapaciteDebout());
    }

    // ========== Tests des getters ==========

    /**
     * Test: getNombrePassagers retourne le total correct.
     */
    @Test
    public void testGetNombrePassagers() {
        assertEquals(0, bus.getNombrePassagers());
        
        bus.demanderPlaceAssise(mockPassager1);
        assertEquals(1, bus.getNombrePassagers());
        
        bus.demanderPlaceDebout(mockPassager2);
        assertEquals(2, bus.getNombrePassagers());
    }

    /**
     * Test: getTousLesPassagers retourne une liste non modifiable.
     */
    @Test
    public void testGetTousLesPassagers() {
        bus.demanderPlaceAssise(mockPassager1);
        bus.demanderPlaceDebout(mockPassager2);
        
        List<Passager> tous = bus.getTousLesPassagers();
        
        assertEquals(2, tous.size());
        assertTrue(tous.contains(mockPassager1));
        assertTrue(tous.contains(mockPassager2));
    }

    /**
     * Test: estPlein retourne vrai quand toutes les places sont prises.
     */
    @Test
    public void testEstPlein() {
        assertFalse(bus.estPlein());
        
        // Remplir toutes les places
        bus.demanderPlaceAssise(mockPassager1);
        bus.demanderPlaceAssise(mockPassager2);
        
        Passager m3 = mock(Passager.class);
        Passager m4 = mock(Passager.class);
        Passager m5 = mock(Passager.class);
        
        bus.demanderPlaceDebout(m3);
        bus.demanderPlaceDebout(m4);
        bus.demanderPlaceDebout(m5);
        
        assertTrue(bus.estPlein());
    }

    /**
     * Test: estVide retourne vrai quand aucun passager.
     */
    @Test
    public void testEstVide() {
        assertTrue(bus.estVide());
        
        bus.demanderPlaceAssise(mockPassager1);
        assertFalse(bus.estVide());
        
        bus.demanderSortie(mockPassager1);
        assertTrue(bus.estVide());
    }

    /**
     * Test: toString retourne une représentation correcte.
     */
    @Test
    public void testToString() {
        bus.demanderPlaceAssise(mockPassager1);
        bus.allerArretSuivant();
        
        String str = bus.toString();
        
        assertTrue(str.contains("arret:1"));
        assertTrue(str.contains("assis:1"));
    }

    // ========== Tests de scénarios complexes ==========

    /**
     * Test: Scénario complet avec montée, changement et descente.
     */
    @Test
    public void testScenarioComplet() {
        // Montée
        bus.demanderPlaceDebout(mockPassager1);
        bus.demanderPlaceAssise(mockPassager2);
        
        assertEquals(2, bus.getNombrePassagers());
        
        // Changement de place
        bus.demanderChangerEnAssis(mockPassager1);
        assertEquals(2, bus.getPassagersAssis().size());
        assertEquals(0, bus.getPassagersDebout().size());
        
        // Descente d'un passager
        bus.demanderSortie(mockPassager1);
        assertEquals(1, bus.getNombrePassagers());
        assertTrue(bus.aPlaceAssise());
    }

    /**
     * Test: Passager déjà dans le bus ne peut pas être ajouté à nouveau (assis).
     */
    @Test(expected = IllegalStateException.class)
    public void testPassagerDejaAssisDansBus() {
        bus.demanderPlaceAssise(mockPassager1);
        bus.demanderPlaceAssise(mockPassager1); // Doit lever une exception
    }

    /**
     * Test: Passager déjà dans le bus ne peut pas être ajouté à nouveau (debout).
     */
    @Test(expected = IllegalStateException.class)
    public void testPassagerDejaDeboutDansBus() {
        bus.demanderPlaceDebout(mockPassager1);
        bus.demanderPlaceDebout(mockPassager1); // Doit lever une exception
    }
}
