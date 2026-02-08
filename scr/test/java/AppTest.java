import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppTest {

    private App joc;

    @BeforeEach
    public void setUp() {
        joc = new App();
        joc.taulerEscacs = new String[8][8];

        // Inicialitzem el tauler amb "."
        for (int fila = 0; fila < 8; fila++) {
            for (int col = 0; col < 8; col++) {
                joc.taulerEscacs[fila][col] = ".";
            }
        }
    }

    @Test
    public void testNomPecesPeoBlanc() {
        assertEquals("Peó blanc", joc.nomPeces("P"));
    }

    @Test
    public void testNomPecesReiNegre() {
        assertEquals("Rei negre", joc.nomPeces("k"));
    }

    @Test
    public void testNomPecesDesconeguda() {
        assertEquals("Peça desconeguda", joc.nomPeces("X"));
    }

    @Test
    public void testComprovarPosicionsBuida() {
        assertFalse(joc.comprovarPosicions(3, 3, 4, 4));
    }

    @Test
    public void testComprovarPosicionsAmbPeca() {
        joc.taulerEscacs[3][3] = "P";
        assertTrue(joc.comprovarPosicions(3, 3, 4, 4));
    }

    @Test
    public void testControlColorTornsJugadorBlancCorrecte() {
        joc.taulerEscacs[6][0] = "P";
        assertTrue(joc.controlColorTorns(6, 0, 0));
    }

    @Test
    public void testControlColorTornsJugadorBlancIncorrecte() {
        joc.taulerEscacs[1][0] = "p";
        assertFalse(joc.controlColorTorns(1, 0, 0));
    }

    @Test
    public void testControlColorTornsJugadorNegreCorrecte() {
        joc.taulerEscacs[1][0] = "p";
        assertTrue(joc.controlColorTorns(1, 0, 1));
    }

    @Test
    public void testControlColorTornsJugadorNegreIncorrecte() {
        joc.taulerEscacs[6][0] = "P";
        assertFalse(joc.controlColorTorns(6, 0, 1));
    }

    @Test
    public void testNoMatarPecaDelMateixColorBlanques() {
        joc.taulerEscacs[6][0] = "P";
        joc.taulerEscacs[5][0] = "T";

        assertFalse(joc.noMatarPecaDelMateixColor(6, 0, 5, 0));
    }

    @Test
    public void testNoMatarPecaDelMateixColorNegres() {
        joc.taulerEscacs[1][0] = "p";
        joc.taulerEscacs[2][0] = "t";

        assertFalse(joc.noMatarPecaDelMateixColor(1, 0, 2, 0));
    }

    @Test
    public void testNoMatarPecaDelMateixColorCorrecteCaptura() {
        joc.taulerEscacs[6][0] = "P";
        joc.taulerEscacs[5][0] = "p";

        assertTrue(joc.noMatarPecaDelMateixColor(6, 0, 5, 0));
    }
}
