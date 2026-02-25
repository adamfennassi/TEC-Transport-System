package etatPassager;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests unitaires pour la classe EtatPassager.
 * <p>
 * Couvre tous les états possibles et les méthodes de l'interface IEtatPassager.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class EtatPassagerTest {

    private EtatPassager etatAssis;
    private EtatPassager etatDebout;
    private EtatPassager etatDehors;

    @Before
    public void setUp() {
        etatAssis = new EtatPassager(EtatPassager.Etat.ASSIS);
        etatDebout = new EtatPassager(EtatPassager.Etat.DEBOUT);
        etatDehors = new EtatPassager(EtatPassager.Etat.DEHORS);
    }

    // ========== Tests état ASSIS ==========

    @Test
    public void testEtatAssisEstAssis() {
        assertTrue(etatAssis.estAssis());
    }

    @Test
    public void testEtatAssisNEstPasDebout() {
        assertFalse(etatAssis.estDebout());
    }

    @Test
    public void testEtatAssisEstInterieur() {
        assertTrue(etatAssis.estInterieur());
    }

    @Test
    public void testEtatAssisNEstPasExterieur() {
        assertFalse(etatAssis.estExterieur());
    }

    @Test
    public void testEtatAssisToString() {
        assertEquals("assis", etatAssis.toString());
    }

    // ========== Tests état DEBOUT ==========

    @Test
    public void testEtatDeboutEstDebout() {
        assertTrue(etatDebout.estDebout());
    }

    @Test
    public void testEtatDeboutNEstPasAssis() {
        assertFalse(etatDebout.estAssis());
    }

    @Test
    public void testEtatDeboutEstInterieur() {
        assertTrue(etatDebout.estInterieur());
    }

    @Test
    public void testEtatDeboutNEstPasExterieur() {
        assertFalse(etatDebout.estExterieur());
    }

    @Test
    public void testEtatDeboutToString() {
        assertEquals("debout", etatDebout.toString());
    }

    // ========== Tests état DEHORS ==========

    @Test
    public void testEtatDehorsNEstPasAssis() {
        assertFalse(etatDehors.estAssis());
    }

    @Test
    public void testEtatDehorsNEstPasDebout() {
        assertFalse(etatDehors.estDebout());
    }

    @Test
    public void testEtatDehorsNEstPasInterieur() {
        assertFalse(etatDehors.estInterieur());
    }

    @Test
    public void testEtatDehorsEstExterieur() {
        assertTrue(etatDehors.estExterieur());
    }

    @Test
    public void testEtatDehorsToString() {
        assertEquals("dehors", etatDehors.toString());
    }

    // ========== Tests de validation ==========

    @Test(expected = NullPointerException.class)
    public void testConstructeurEtatNull() {
        new EtatPassager(null);
    }

    // ========== Tests getEtat ==========

    @Test
    public void testGetEtatAssis() {
        assertEquals(EtatPassager.Etat.ASSIS, etatAssis.getEtat());
    }

    @Test
    public void testGetEtatDebout() {
        assertEquals(EtatPassager.Etat.DEBOUT, etatDebout.getEtat());
    }

    @Test
    public void testGetEtatDehors() {
        assertEquals(EtatPassager.Etat.DEHORS, etatDehors.getEtat());
    }

    // ========== Tests equals et hashCode ==========

    @Test
    public void testEqualsMemesEtats() {
        EtatPassager autreAssis = new EtatPassager(EtatPassager.Etat.ASSIS);
        assertEquals(etatAssis, autreAssis);
        assertEquals(etatAssis.hashCode(), autreAssis.hashCode());
    }

    @Test
    public void testNotEqualsEtatsDifferents() {
        assertNotEquals(etatAssis, etatDebout);
        assertNotEquals(etatAssis, etatDehors);
        assertNotEquals(etatDebout, etatDehors);
    }

    @Test
    public void testEqualsNull() {
        assertNotEquals(etatAssis, null);
    }

    @Test
    public void testEqualsMemeObjet() {
        assertEquals(etatAssis, etatAssis);
    }

    @Test
    public void testEqualsAutreClasse() {
        assertNotEquals(etatAssis, "assis");
    }

    // ========== Tests enum Etat ==========

    @Test
    public void testEnumValeurs() {
        EtatPassager.Etat[] valeurs = EtatPassager.Etat.values();
        assertEquals(3, valeurs.length);
    }

    @Test
    public void testEnumValueOf() {
        assertEquals(EtatPassager.Etat.ASSIS, EtatPassager.Etat.valueOf("ASSIS"));
        assertEquals(EtatPassager.Etat.DEBOUT, EtatPassager.Etat.valueOf("DEBOUT"));
        assertEquals(EtatPassager.Etat.DEHORS, EtatPassager.Etat.valueOf("DEHORS"));
    }

    @Test
    public void testEnumLibelle() {
        assertEquals("assis", EtatPassager.Etat.ASSIS.getLibelle());
        assertEquals("debout", EtatPassager.Etat.DEBOUT.getLibelle());
        assertEquals("dehors", EtatPassager.Etat.DEHORS.getLibelle());
    }
}
