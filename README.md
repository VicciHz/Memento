Detta är en exempelapplikation för designmönstret **Memento**
---

# Memento (Minne)

## Introduktion

Memento är ett **beteendemönster** som låter dig spara och återställa ett objekts tidigare tillstånd utan att avslöja detaljerna i dess implementation.

---

## Problem

Du bygger en textredigerare med ångra-funktion. För att spara tillstånd behöver du komma åt objektets interna fält — men om du exponerar dem bryter du inkapslingen och klientkoden blir beroende av implementationsdetaljer.

## Lösning

**Memento** låter objektet självt skapa en ögonblicksbild (*snapshot*) av sitt tillstånd i ett *Memento*-objekt. Bara det ursprungliga objektet kan läsa data ur mementot — andra klasser ser bara ett ogenomskinligt skal.

## När ska Memento användas?

- När du behöver ångra/gör om (*undo/redo*) utan att bryta inkapslingen.
- När direktåtkomst till ett objekts fält bryter mot inkapslingen.
- För att implementera transaktioner som kan rullas tillbaka.

## Struktur

| Roll | Ansvar |
|------|--------|
| **Originator** | Skapar mementos av sitt eget tillstånd och återställer från dem. |
| **Memento** | Lagrar tillståndet; exponerar ingenting till omvärlden. |
| **Caretaker** | Håller mementohistoriken men rör aldrig innehållet. |

---

## Exempel — Avancerad textredigerare (Java)

Scenariot: En textredigerare som sparar hela sitt tillstånd (text, markörposition, urklipp) per ångrasteg.
