package tec;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.MockitoJUnitRunner;

/**
 * Tests unitaires avec Mockito pour la classe PassagerStandard.
 * <p>
 * Ces tests utilisent des mocks pour isoler le comportement du passager
 * sans dépendre de l'implémentation réelle du Bus.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
@RunWith(MockitoJUnitRunner.class)
public class PassagerStandardMockitoTest {

    @Mock
    private Bus mockBus;
    
    @Mock
    private Transport mockTransport;

    private PassagerStandard passager;

    @Before
    public void setUp() {
        passager = new PassagerStandard("Alice", 5);
    }

    // ========== Tests de montée dans le bus ==========

    /**
     * Test: Monter dans un bus avec place assise disponible.
     * Le passager doit demander une place assise.
     */
    @Test
    public void testMonterDansBusAvecPlaceAssise() throws UsagerInvalideException {
        // Arrange
        when(mockBus.aPlaceAssise()).thenReturn(true);
        
        // Simuler que le bus accepte la demande et change l'état
        doAnswer(invocation -> {
            Passager p = invocation.getArgument(0);
            p.accepterPlaceAssise();
            return null;
        }).when(mockBus).demanderPlaceAssise(any(Passager.class));
        
        // Act
        passager.monterDans((Transport) mockBus);
        
        // Assert
        verify(mockBus).aPlaceAssise();
        verify(mockBus).demanderPlaceAssise(passager);
        verify(mockBus, never()).demanderPlaceDebout(any());
        assertTrue(passager.estAssis());
    }

    /**
     * Test: Monter dans un bus sans place assise mais avec place debout.
     * Le passager doit demander une place debout.
     */
    @Test
    public void testMonterDansBusSansPlaceAssiseAvecPlaceDebout() throws UsagerInvalideException {
        // Arrange
        when(mockBus.aPlaceAssise()).thenReturn(false);
        when(mockBus.aPlaceDebout()).thenReturn(true);
        
        doAnswer(invocation -> {
            Passager p = invocation.getArgument(0);
            p.accepterPlaceDebout();
            return null;
        }).when(mockBus).demanderPlaceDebout(any(Passager.class));
        
        // Act
        passager.monterDans((Transport) mockBus);
        
        // Assert
        verify(mockBus).aPlaceAssise();
        verify(mockBus).aPlaceDebout();
        verify(mockBus).demanderPlaceDebout(passager);
        assertTrue(passager.estDebout());
    }

    /**
     * Test: Monter dans un bus plein doit lever une exception.
     */
    @Test(expected = UsagerInvalideException.class)
    public void testMonterDansBusPlein() throws UsagerInvalideException {
        // Arrange
        when(mockBus.aPlaceAssise()).thenReturn(false);
        when(mockBus.aPlaceDebout()).thenReturn(false);
        
        // Act - doit lever une exception
        passager.monterDans((Transport) mockBus);
    }

    /**
     * Test: Monter dans un transport null doit lever une exception.
     */
    @Test(expected = UsagerInvalideException.class)
    public void testMonterDansTransportNull() throws UsagerInvalideException {
        passager.monterDans(null);
    }

    /**
     * Test: Un passager déjà monté ne peut pas remonter.
     */
    @Test(expected = UsagerInvalideException.class)
    public void testMonterDejaMonteLeveException() throws UsagerInvalideException {
        // Arrange - passager déjà assis
        passager.accepterPlaceAssise();
        
        when(mockBus.aPlaceAssise()).thenReturn(true);
        
        // Act - doit lever une exception
        passager.monterDans((Transport) mockBus);
    }

    // ========== Tests de nouvelArret ==========

    /**
     * Test: Passager descend à son arrêt de destination.
     */
    @Test
    public void testNouvelArretDestinationAtteinte() {
        // Arrange
        passager.accepterPlaceAssise();
        
        doAnswer(invocation -> {
            Passager p = invocation.getArgument(0);
            p.accepterSortie();
            return null;
        }).when(mockBus).demanderSortie(any(Passager.class));
        
        // Act
        passager.nouvelArret(mockBus, 5); // destination = 5
        
        // Assert
        verify(mockBus).demanderSortie(passager);
        assertTrue(passager.estDehors());
    }

    /**
     * Test: Passager debout essaie de s'asseoir si une place se libère.
     */
    @Test
    public void testNouvelArretPassagerDeboutEssaieDeAsseoir() {
        // Arrange
        passager.accepterPlaceDebout();
        when(mockBus.aPlaceAssise()).thenReturn(true);
        
        doAnswer(invocation -> {
            Passager p = invocation.getArgument(0);
            p.accepterPlaceAssise();
            return null;
        }).when(mockBus).demanderChangerEnAssis(any(Passager.class));
        
        // Act
        passager.nouvelArret(mockBus, 3); // avant destination
        
        // Assert
        verify(mockBus).demanderChangerEnAssis(passager);
        assertTrue(passager.estAssis());
    }

    /**
     * Test: Passager debout reste debout si pas de place assise.
     */
    @Test
    public void testNouvelArretPassagerDeboutResteDebout() {
        // Arrange
        passager.accepterPlaceDebout();
        when(mockBus.aPlaceAssise()).thenReturn(false);
        
        // Act
        passager.nouvelArret(mockBus, 3);
        
        // Assert
        verify(mockBus, never()).demanderChangerEnAssis(any());
        assertTrue(passager.estDebout());
    }

    /**
     * Test: Passager assis reste assis avant destination.
     */
    @Test
    public void testNouvelArretPassagerAssisResteAssis() {
        // Arrange
        passager.accepterPlaceAssise();
        
        // Act
        passager.nouvelArret(mockBus, 3); // avant destination
        
        // Assert
        verify(mockBus, never()).demanderSortie(any());
        verify(mockBus, never()).demanderChangerEnAssis(any());
        assertTrue(passager.estAssis());
    }

    /**
     * Test: nouvelArret avec bus null lève une exception.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testNouvelArretBusNull() {
        passager.accepterPlaceAssise();
        passager.nouvelArret(null, 5);
    }

    // ========== Tests des états ==========

    /**
     * Test: Passager est dehors initialement.
     */
    @Test
    public void testEtatInitialDehors() {
        assertTrue(passager.estDehors());
        assertFalse(passager.estAssis());
        assertFalse(passager.estDebout());
    }

    /**
     * Test: accepterPlaceAssise change l'état correctement.
     */
    @Test
    public void testAccepterPlaceAssise() {
        passager.accepterPlaceAssise();
        
        assertTrue(passager.estAssis());
        assertFalse(passager.estDehors());
        assertFalse(passager.estDebout());
    }

    /**
     * Test: accepterPlaceDebout change l'état correctement.
     */
    @Test
    public void testAccepterPlaceDebout() {
        passager.accepterPlaceDebout();
        
        assertTrue(passager.estDebout());
        assertFalse(passager.estDehors());
        assertFalse(passager.estAssis());
    }

    /**
     * Test: accepterSortie remet l'état à dehors.
     */
    @Test
    public void testAccepterSortie() {
        passager.accepterPlaceAssise();
        passager.accepterSortie();
        
        assertTrue(passager.estDehors());
        assertFalse(passager.estAssis());
        assertFalse(passager.estDebout());
    }

    // ========== Tests des getters ==========

    /**
     * Test: nom() retourne le bon nom.
     */
    @Test
    public void testNom() {
        assertEquals("Alice", passager.nom());
    }

    /**
     * Test: getDestination() retourne la bonne destination.
     */
    @Test
    public void testGetDestination() {
        assertEquals(5, passager.getDestination());
    }

    /**
     * Test: toString() retourne une représentation correcte.
     */
    @Test
    public void testToString() {
        String str = passager.toString();
        assertTrue(str.contains("Alice"));
        assertTrue(str.contains("dehors"));
    }

    // ========== Tests de validation des paramètres ==========

    /**
     * Test: Nom null lève NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void testNomNull() {
        new PassagerStandard(null, 5);
    }

    /**
     * Test: Nom vide lève IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testNomVide() {
        new PassagerStandard("", 5);
    }

    /**
     * Test: Nom avec espaces seulement lève IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testNomEspaces() {
        new PassagerStandard("   ", 5);
    }

    /**
     * Test: Destination négative lève IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testDestinationNegative() {
        new PassagerStandard("Bob", -1);
    }

    /**
     * Test: Destination zéro est valide.
     */
    @Test
    public void testDestinationZero() {
        PassagerStandard p = new PassagerStandard("Bob", 0);
        assertEquals(0, p.getDestination());
    }

    // ========== Tests equals et hashCode ==========

    /**
     * Test: Deux passagers identiques sont égaux.
     */
    @Test
    public void testEquals() {
        PassagerStandard p1 = new PassagerStandard("Alice", 5);
        PassagerStandard p2 = new PassagerStandard("Alice", 5);
        
        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    /**
     * Test: Passagers avec noms différents ne sont pas égaux.
     */
    @Test
    public void testNotEqualsNom() {
        PassagerStandard p1 = new PassagerStandard("Alice", 5);
        PassagerStandard p2 = new PassagerStandard("Bob", 5);
        
        assertNotEquals(p1, p2);
    }

    /**
     * Test: Passagers avec destinations différentes ne sont pas égaux.
     */
    @Test
    public void testNotEqualsDestination() {
        PassagerStandard p1 = new PassagerStandard("Alice", 5);
        PassagerStandard p2 = new PassagerStandard("Alice", 10);
        
        assertNotEquals(p1, p2);
    }

    /**
     * Test: Constructeur alternatif avec destination seule.
     */
    @Test
    public void testConstructeurAlternatif() {
        PassagerStandard p = new PassagerStandard(7);
        
        assertEquals("Passager_7", p.nom());
        assertEquals(7, p.getDestination());
    }
}
