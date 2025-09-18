
### 1) List (ArrayList) demo
- Brugeren vælger hvor mange elementer der skal være i en liste.
- Elementerne indtastes og vises sammen med deres **indeks**.
- Viser operationerne:
    - `add` – tilføj et element
    - `get` – hent et element via indeks
    - `set` – erstat et element på et indeks
    - `remove` – fjern et element via indeks
    - `size` – længden af listen
- Indeholder små opgaver som fx:
    - Udskriv kun hver 2. værdi.
    - Find et element og udskriv indekset.
    - Kopiér alle elementer i omvendt rækkefølge.

### 2) HashMap demo
- Brugeren vælger hvor mange spillere (gamertags) og levels der skal indtastes.
- Data gemmes i en `HashMap<String, Integer>`.
- Viser operationerne:
    - `put` – indsæt/erstat værdi
    - `get` – hent en værdi via nøgle
    - `remove` – fjern en nøgle/værdi
    - Iteration med `keySet` og `entrySet`
- Indeholder små opgaver som fx:
    - Find gamertag med laveste level.
    - Tæl hvor mange spillere der har level over en grænse.
    - Søg efter alle spillere med et bestemt level.
    - Udvid værdien til en liste (achievements).

---

## 🧑‍💻 Opgaver til dig
Når du kører programmet, så prøv at:

1. **Eksperimentere med List**
    - Hvad sker der, hvis du forsøger at tilgå et indeks uden for listen?
    - Kan du ændre koden så listen bruger `Integer` i stedet for `String`?
    - Kan du lave en metode der returnerer det længste ord i listen?

2. **Eksperimentere med HashMap**
    - Hvad sker der, hvis du indsætter to gange med samme nøgle?
    - Kan du lave en metode, der finder alle spillere over level 50?
    - Kan du ændre værdien fra `Integer` til `List<String>` og gemme achievements?

---

## 🔧 Ekstra udfordringer
- Kombinér List og HashMap: `Map<String, List<String>>` hvor nøglen er gamertag, og værdien er spillerens achievements.
- Lav en metode der returnerer alle spillere sorteret alfabetisk efter gamertag.
- Lav en metode der returnerer alle spillere sorteret efter level (højeste først).
- Tilføj en søgefunktion i listen: giv et navn, returnér om det findes eller ej.

---

## 🎓 Læringsmål
- Forstå forskellen på **List (index-baseret)** og **HashMap (key/value-baseret)**.
- Bruge de vigtigste operationer på begge collections.
- Håndtere input fra brugeren til at udfylde collections.
- Lære hvordan man visualiserer data i konsollen.
- Eksperimentere med egne metoder og udvidelser.

---

### 📌 Typiske fejl
- **List**: `IndexOutOfBoundsException` → sidste gyldige indeks er `size()-1`.
- **HashMap**: Ingen rækkefølge garanteret. `get(key)` kan returnere `null` hvis nøglen ikke findes.

---

## ▶️ Sådan kører du programmet
1. Gem filen som `CollectionsVisualizer.java`.
2. Kompiler og kør:
   ```bash
   javac CollectionsVisualizer.java
   java CollectionsVisualizer
