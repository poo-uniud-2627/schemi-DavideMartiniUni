// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie,
 * in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci
 * giocasse lui,
 * vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        // scrivete qui (e, se vi servono, altri metodi privati)
        Segno mio = partita.getTurno();
        Mossa vinceLaPartita = null; // la mossa che fa vincere la partita
        Mossa vinceUnTris = null; // la mossa che fa vincere un tris piccolo
        Mossa blocca = null; // la mossa che blocca l'avversario
        Mossa qualunque = null; // una mossa valida neutra che non sia vincente o difensiva

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) {
                            Mossa m = new Mossa(rg, cg, r, c);
                            // Mosse neutre
                            if (qualunque == null) {
                                qualunque = m;
                            }
                            // Mosse vincenti
                            if (vinceTrisPiccolo(partita, m, mio)) {
                                if (vinceUnTris == null) {
                                    vinceUnTris = m;
                                }
                                if (vinceLaPartita == null && vinceLaPartita(partita, m, mio)) {
                                    vinceLaPartita = m;
                                }
                            }
                            // Mosse difensive
                            if (blocca == null && vinceTrisPiccolo(partita, m, mio.altro())) {
                                blocca = m;
                            }
                        }
                    }
                }
            }
        }
        if (vinceLaPartita != null) {
            return vinceLaPartita;
        } else if (vinceUnTris != null) {
            return vinceUnTris;
        } else if (blocca != null) {
            return blocca;
        } else {
            return qualunque;
        }
    }

    private boolean vinceTrisPiccolo(UltimateTris partita, Mossa m, Segno segno) {
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = partita.get(m.rigaGrande(), m.colonnaGrande(), r, c);
                if (s != null)
                    copia.metti(r, c, s);
            }
        }
        //Simulo la mossa
        copia.metti(m.riga(), m.colonna(), segno);
        //C'è un tris piccolo?
        return copia.tris() == segno;

    }

    private boolean vinceLaPartita(UltimateTris partita, Mossa m, Segno segno) {
        Griglia<Segno> copiaGrande = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = partita.getVincitore(r, c);
                if (s != null)
                    copiaGrande.metti(r, c, s);
            }
        }
        copiaGrande.metti(m.rigaGrande(), m.colonnaGrande(), segno);
        //C'è un tris grande?
        return copiaGrande.tris() == segno;
    }
}
