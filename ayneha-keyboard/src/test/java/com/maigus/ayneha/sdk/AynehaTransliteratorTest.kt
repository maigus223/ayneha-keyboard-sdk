// SPDX-License-Identifier: LGPL-3.0-or-later
package com.maigus.ayneha.sdk

import org.junit.Assert.assertEquals
import org.junit.Test

/** Règles alignées sur le transcripteur de ayneha.org (version 4.0, 20 déc. 2026). */
class AynehaTransliteratorTest {
    private fun cps(s: String) = s.codePoints().toArray().toList()

    @Test fun mbEnDebutDeMot() {
        // nbala -> mbala : M muette en premier (sortie inversée pour l'affichage RTL)
        val logique = cps(AynehaTransliterator.transliterate("nbala")).reversed()
        assertEquals(0x10FFB2, logique.first())
    }

    @Test fun pointInterrogationEnMiroir() {
        assertEquals(true, AynehaTransliterator.transliterate("mey ?").contains("\u2E2E"))
    }

    @Test fun voyelleOuverteNasalisee() {
        assertEquals(AynehaTransliterator.transliterate("yẽgey"), AynehaTransliterator.transliterate("yɛ̃gey"))
    }

    private fun logique(t: String) = cps(AynehaTransliterator.transliterate(t)).reversed()

    @Test fun nDevantConsonneEnDebutDeMot() {
        assertEquals(listOf(0x10FFD2, 0x10FF8B, 0x10FF9C), logique("nda"))   // ŋda
        assertEquals(listOf(0x10FFD2, 0x10FF98, 0x10FF9C), logique("nga"))   // ŋga
        assertEquals(listOf(0x10FFB1, 0x10FF9C), logique("nma"))             // mma
        assertEquals(listOf(0x10FFB2, 0x10FF87, 0x10FF9C), logique("npa"))   // mpa
    }
}
