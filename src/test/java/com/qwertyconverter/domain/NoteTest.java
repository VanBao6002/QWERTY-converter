package com.qwertyconverter.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NoteTest {

    @Test
    void shouldCreateNoteCorrectly() {
        Note note = new Note(60, 100, 200, 600);

        assertEquals(60, note.getPitch());
        assertEquals(100, note.getVelocity());
        assertEquals(200, note.getStartTick());
        assertEquals(600, note.getDurationTick());
    }
}
