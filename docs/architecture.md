
---

## domain/
**Purpose:** Core business objects.

- Contains plain Java objects (POJOs)
- No file I/O
- No framework code
- No MIDI or PDF logic

Examples:
- Note
- QwertyKey

Rule:
> If this folder disappears, the business idea disappears.

---

## parser/
**Purpose:** Convert external files into domain objects.

- Handles MIDI/PDF reading
- Uses Java MIDI APIs
- Produces `domain` objects

Examples:
- MusicParser
- MidiParser

Rule:
> Parser translates *formats*, not meaning.

---

## mapper/
**Purpose:** Convert musical meaning into QWERTY output.

- Pitch → key mapping
- No file reading
- No UI logic

Examples:
- QwertyMapper

Rule:
> Mapper translates *meaning*, not format.

---

## service/
**Purpose:** Business workflows and calculations.

- Timing conversion
- Orchestrates parser + mapper
- Stateless logic

Examples:
- TimingService
- ConversionService

Rule:
> Services coordinate, not store data.

---

## controller/ (future)
**Purpose:** API layer.

- REST endpoints
- Spring Boot annotations
- No business logic

Rule:
> Controllers talk to services, never directly to domain internals.
