package jauge;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests unitaires pour la classe JaugeNaturel.
 * <p>
 * Couvre tous les états de la jauge (bleu, vert, rouge) et les opérations.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class JaugeNaturelTest {

    private JaugeNaturel jauge;

    @Before
    public void setUp() {
        jauge = new JaugeNaturel(0, 10, 5);
    }

    // ========== Tests états de la jauge ==========

    @Test
    public void testEstVertValeurIntermediaire() {
        assertTrue(jauge.estVert());
        assertFalse(jauge.estBleu());
        assertFalse(jauge.estRouge());
    }

    @Test
    public void testEstBleuValeurMinimale() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 0);
        assertTrue(j.estBleu());
        assertFalse(j.estVert());
        assertFalse(j.estRouge());
    }

    @Test
    public void testEstRougeValeurMaximale() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 10);
        assertTrue(j.estRouge());
        assertFalse(j.estVert());
        assertFalse(j.estBleu());
    }

    @Test
    public void testEstBleuApresDecrementation() {
        JaugeNaturel j = new JaugeNaturel(5, 10, 6);
        j.decrementer();
        assertTrue(j.estBleu());
    }

    @Test
    public void testEstRougeApresIncrementation() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 9);
        j.incrementer();
        assertTrue(j.estRouge());
    }

    // ========== Tests incrémentation/décrémentation ==========

    @Test
    public void testIncrementer() {
        long valeurInitiale = jauge.getValeur();
        jauge.incrementer();
        assertEquals(valeurInitiale + 1, jauge.getValeur());
    }

    @Test
    public void testDecrementer() {
        long valeurInitiale = jauge.getValeur();
        jauge.decrementer();
        assertEquals(valeurInitiale - 1, jauge.getValeur());
    }

    @Test
    public void testIncrementerPlusieursfois() {
        for (int i = 0; i < 5; i++) {
            jauge.incrementer();
        }
        assertEquals(10, jauge.getValeur());
        assertTrue(jauge.estRouge());
    }

    @Test
    public void testDecrementerPlusieursfois() {
        for (int i = 0; i < 5; i++) {
            jauge.decrementer();
        }
        assertEquals(0, jauge.getValeur());
        assertTrue(jauge.estBleu());
    }

    @Test
    public void testIncrementerAuDelaMax() {
        JaugeNaturel j = new JaugeNaturel(0, 5, 5);
        j.incrementer();
        j.incrementer();
        assertEquals(7, j.getValeur());
        assertTrue(j.estRouge());
    }

    @Test
    public void testDecrementerEnDessousMin() {
        JaugeNaturel j = new JaugeNaturel(0, 5, 0);
        j.decrementer();
        j.decrementer();
        assertEquals(-2, j.getValeur());
        assertTrue(j.estBleu());
    }

    // ========== Tests getters ==========

    @Test
    public void testGetValeur() {
        assertEquals(5, jauge.getValeur());
    }

    @Test
    public void testGetMin() {
        assertEquals(0, jauge.getMin());
    }

    @Test
    public void testGetMax() {
        assertEquals(10, jauge.getMax());
    }

    // ========== Tests de validation constructeur ==========

    @Test(expected = IllegalArgumentException.class)
    public void testConstructeurMinSuperieurMax() {
        new JaugeNaturel(10, 5, 7);
    }

    @Test
    public void testConstructeurMinEgalMax() {
        JaugeNaturel j = new JaugeNaturel(5, 5, 5);
        // Avec min == max, la valeur est à la fois bleue et rouge
        assertTrue(j.estBleu());
        assertTrue(j.estRouge());
        assertFalse(j.estVert());
    }

    @Test
    public void testConstructeurDeuxParams() {
        JaugeNaturel j = new JaugeNaturel(0, 10);
        assertEquals(0, j.getValeur());
        assertTrue(j.estBleu());
    }

    @Test
    public void testConstructeurValeursNegatives() {
        JaugeNaturel j = new JaugeNaturel(-10, -5, -7);
        assertEquals(-7, j.getValeur());
        assertEquals(-10, j.getMin());
        assertEquals(-5, j.getMax());
        assertTrue(j.estVert());
    }

    // ========== Tests transitions d'état ==========

    @Test
    public void testTransitionBleuVert() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 0);
        assertTrue(j.estBleu());
        
        j.incrementer();
        assertTrue(j.estVert());
    }

    @Test
    public void testTransitionVertRouge() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 9);
        assertTrue(j.estVert());
        
        j.incrementer();
        assertTrue(j.estRouge());
    }

    @Test
    public void testTransitionRougeVert() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 10);
        assertTrue(j.estRouge());
        
        j.decrementer();
        assertTrue(j.estVert());
    }

    @Test
    public void testTransitionVertBleu() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 1);
        assertTrue(j.estVert());
        
        j.decrementer();
        assertTrue(j.estBleu());
    }

    // ========== Tests toString ==========

    @Test
    public void testToStringFormat() {
        String str = jauge.toString();
        assertTrue(str.contains("5"));
        assertTrue(str.contains("0"));
        assertTrue(str.contains("10"));
        assertTrue(str.contains("VERT"));
    }

    @Test
    public void testToStringEtatBleu() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 0);
        assertTrue(j.toString().contains("BLEU"));
    }

    @Test
    public void testToStringEtatRouge() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 10);
        assertTrue(j.toString().contains("ROUGE"));
    }

    // ========== Tests cas limites ==========

    @Test
    public void testJaugeAvecGrandesValeurs() {
        JaugeNaturel j = new JaugeNaturel(Long.MIN_VALUE + 1, Long.MAX_VALUE - 1, 0);
        assertEquals(0, j.getValeur());
        assertTrue(j.estVert());
    }

    @Test
    public void testValeurExactementMin() {
        JaugeNaturel j = new JaugeNaturel(5, 10, 5);
        assertTrue(j.estBleu());
        assertFalse(j.estVert());
    }

    @Test
    public void testValeurExactementMax() {
        JaugeNaturel j = new JaugeNaturel(5, 10, 10);
        assertTrue(j.estRouge());
        assertFalse(j.estVert());
    }

    @Test
    public void testValeurJusteAuDessusMin() {
        JaugeNaturel j = new JaugeNaturel(5, 10, 6);
        assertTrue(j.estVert());
        assertFalse(j.estBleu());
    }

    @Test
    public void testValeurJusteEnDessousMax() {
        JaugeNaturel j = new JaugeNaturel(5, 10, 9);
        assertTrue(j.estVert());
        assertFalse(j.estRouge());
    }
}
