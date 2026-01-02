package com.qwertyconverter.domain;

//This class present musical note extracted from MIDI file.
//Pure domain object, no parsing or mapping logic

class Note {
        private final int pitch;
        private final int velocity;
        private final long startTick;
        private final long durationTick;


        public Note (int pitch, int velocity, long startTick, long durationTick) {
            this.pitch = pitch;
            this.velocity = velocity;
            this.startTick = startTick;
            this.durationTick = durationTick;
        }

        public int getPitch() {
            return pitch;
        }

        public int getVelocity() {
            return velocity;
        }

        public long getStartTick() {
            return startTick;
        }

        public long getDurationTick() {
            return durationTick;
        }

        @Override
        public String toString() {
            return "Note{" +
                    "pitch=" + pitch +
                    ", startTick=" + startTick +
                    ", durationTick=" + durationTick +
                    '}';
        }
}