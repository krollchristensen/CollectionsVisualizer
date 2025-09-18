import java.util.*;

/**
 * CollectionsVisualizer
 * -----------------------------------------
 * Trinvis introduktion til:
 *  1) List (ArrayList)  -> index-baseret
 *  2) HashMap           -> key/value
 *
 * Fokus:
 *  - Brugerinput (Scanner)
 *  - Visualisering i konsollen
 *  - Metoder opdeler logikken (nemmere at læse)
 *  - Opgaver/idéer til videre arbejde (kommentarer/print)
 *
 * Bemærk:
 *  - Bevidst simpel kode, uden try-catch, for begyndere.
 */
public class Main {

    // Én Scanner til hele programmet (ingen try-with-resources endnu)
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Simpelt menu-loop
        while (true) {
            System.out.println("\n=== Collections Visualizer ===");
            System.out.println("1) List (ArrayList) demo");
            System.out.println("2) HashMap demo");
            System.out.println("0) Afslut");
            System.out.print("Vælg: ");

            int choice = readIntSafe();
            if (choice == 0) {
                System.out.println("Farvel 👋");
                break;
            } else if (choice == 1) {
                runListDemo();
            } else if (choice == 2) {
                runHashMapDemo();
            } else {
                System.out.println("Ugyldigt valg. Prøv igen.");
            }
        }
    }

    // -----------------------------
    // 1) LIST (ArrayList) DEMO
    // -----------------------------

    /**
     * Kører en demo for List:
     * - Laver en ArrayList<String> baseret på brugerinput
     * - Viser index-baseret udskrift
     * - Viser add/get/set/remove og size
     * - Giver "opgaver" undervejs
     */
    private static void runListDemo() {
        System.out.println("\n--- LIST (ArrayList) DEMO ---");

        // 1) Opret liste og udfyld fra bruger
        int size = askSize("Hvor mange elementer vil du have i din liste? ");
        List<String> items = readStringList(size);

        // 2) Visualiser listen pænt med indekser
        printListWithIndices(items);

        // 3) Vis grundlæggende operationer
        System.out.println("\n--- Operationer på List ---");
        System.out.println("Længde (size): " + items.size());

        // Add (tilføj et element)
        System.out.print("Tilføj et element (skriv tekst): ");
        String newItem = input.nextLine();
        items.add(newItem);
        System.out.println("Tilføjet: \"" + newItem + "\"");
        printListWithIndices(items);

        // Get (hent et element via indeks)
        if (!items.isEmpty()) {
            System.out.print("Hent element på et indeks (0.." + (items.size() - 1) + "): ");
            int getIndex = readIntSafe();
            if (isValidIndex(getIndex, items.size())) {
                System.out.println("get(" + getIndex + ") -> " + items.get(getIndex));
            } else {
                System.out.println("⚠️ IndexOutOfBounds (ulovligt indeks).");
            }
        }

        // Set (erstat et element via indeks)
        if (!items.isEmpty()) {
            System.out.print("Erstat et element på indeks (0.." + (items.size() - 1) + "): ");
            int setIndex = readIntSafe();
            if (isValidIndex(setIndex, items.size())) {
                System.out.print("Ny værdi: ");
                String replacement = input.nextLine();
                String old = items.set(setIndex, replacement);
                System.out.println("Erstattede \"" + old + "\" med \"" + replacement + "\"");
                printListWithIndices(items);
            } else {
                System.out.println("⚠️ IndexOutOfBounds (ulovligt indeks).");
            }
        }

        // Remove (fjern via indeks)
        if (!items.isEmpty()) {
            System.out.print("Fjern element på indeks (0.." + (items.size() - 1) + "): ");
            int removeIndex = readIntSafe();
            if (isValidIndex(removeIndex, items.size())) {
                String removed = items.remove(removeIndex);
                System.out.println("Fjernede: \"" + removed + "\"");
                printListWithIndices(items);
            } else {
                System.out.println("⚠️ IndexOutOfBounds (ulovligt indeks).");
            }
        }

        // 4) Opgaver/idéer (vises som tekst i konsollen)
        printListTasks();

        // Tip-boks til typiske fejl
        printListPitfalls();
    }

    /** Læser en liste af strings fra brugeren */
    private static List<String> readStringList(int size) {
        List<String> list = new ArrayList<>();
        System.out.println("Indtast " + size + " elementer (en pr. linje):");
        for (int i = 0; i < size; i++) {
            System.out.print("[" + i + "] -> ");
            String s = input.nextLine();
            list.add(s);
        }
        return list;
    }

    /** Udskriver listen som “indeks -> værdi” for at visualisere rækkefølgen */
    private static void printListWithIndices(List<String> list) {
        System.out.println("\n--- Visualisering (List) ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("[" + i + "] -> " + list.get(i));
        }
        if (list.isEmpty()) {
            System.out.println("(tom liste)");
        }
    }

    /** Små opgaver/idéer til videre arbejde for List */
    private static void printListTasks() {
        System.out.println("\n--- Opgaver (List) ---");
        System.out.println("1) Udskriv kun hver 2. værdi i listen.");
        System.out.println("2) Søg efter et navn i listen og print indekset (eller -1, hvis det ikke findes).");
        System.out.println("3) Kopiér alle elementer til en NY liste, men i omvendt rækkefølge.");
        System.out.println("4) Lav en metode, der fjerner ALLE forekomster af en bestemt tekst (hint: loop + remove).");
        System.out.println("5) Udregn længden af det længste ord i listen.");
    }

    /** Typiske fejl ved List – printes som reminder */
    private static void printListPitfalls() {
        System.out.println("\n⚠️ Typiske fejl med List:");
        System.out.println("- IndexOutOfBounds: Sidste gyldige indeks er size()-1 (ikke size()).");
        System.out.println("- Antagelse om 'hul' i midten: Når du fjerner, rykker efterfølgende elementer frem.");
        System.out.println("- Forveksling af værdier med indeks: List er index-baseret (0..n-1).");
    }

    // -----------------------------
    // 2) HASHMAP DEMO
    // -----------------------------

    /**
     * Kører en demo for HashMap:
     * - Laver Map<String,Integer> (fx gamertag -> level)
     * - put/get/remove + iteration af keySet/entrySet
     * - Visualiserer “key -> value”
     * - Giver opgaver
     */
    private static void runHashMapDemo() {
        System.out.println("\n--- HASHMAP DEMO ---");
        System.out.println("Vi laver et lille 'gamertag -> level' register.");

        int count = askSize("Hvor mange spillere vil du indtaste? ");
        Map<String, Integer> levels = readGamers(count);

        printMap(levels);

        // get (opslag på nøgle)
        System.out.print("Opslag: Skriv et gamertag for at se level: ");
        String tag = input.nextLine();
        Integer lvl = levels.get(tag);
        if (lvl == null) {
            System.out.println("Ingen spiller med gamertag '" + tag + "' fundet.");
        } else {
            System.out.println(tag + " har level " + lvl);
        }

        // put (indsæt/erstat)
        System.out.print("Opdater level: Skriv gamertag: ");
        String tagUpdate = input.nextLine();
        System.out.print("Ny level (heltal): ");
        int newLevel = readIntSafe();
        Integer old = levels.put(tagUpdate, newLevel); // erstatter hvis eksisterer
        if (old == null) {
            System.out.println("Tilføjede ny spiller '" + tagUpdate + "' med level " + newLevel);
        } else {
            System.out.println("Opdaterede '" + tagUpdate + "': " + old + " -> " + newLevel);
        }
        printMap(levels);

        // remove (fjern nøgle)
        System.out.print("Fjern spiller: Skriv gamertag: ");
        String removeTag = input.nextLine();
        Integer removed = levels.remove(removeTag);
        if (removed == null) {
            System.out.println("Ingen spiller '" + removeTag + "' at fjerne.");
        } else {
            System.out.println("Fjernede '" + removeTag + "' (level " + removed + ")");
        }
        printMap(levels);

        // Iterationseksempler
        printKeys(levels);
        printEntries(levels);

        // Opgaver
        printMapTasks();

        // Typiske fejl
        printMapPitfalls();
    }

    /** Læser gamertags + levels fra brugeren */
    private static Map<String, Integer> readGamers(int count) {
        Map<String, Integer> map = new HashMap<>();
        System.out.println("Indtast " + count + " spillere (gamertag + level):");
        for (int i = 0; i < count; i++) {
            System.out.print("Gamertag [" + i + "]: ");
            String tag = input.nextLine();
            System.out.print("Level (heltal)  : ");
            int lvl = readIntSafe();
            map.put(tag, lvl); // samme nøgle overskrives automatisk (bevidst)
        }
        return map;
    }

    /** Udskriver hele mappet pænt (key -> value) */
    private static void printMap(Map<String, Integer> map) {
        System.out.println("\n--- Visualisering (HashMap) ---");
        if (map.isEmpty()) {
            System.out.println("(tom map)");
            return;
        }
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }

    /** Viser alle nøgler (keySet) */
    private static void printKeys(Map<String, Integer> map) {
        System.out.println("\nAlle nøgler (keySet):");
        for (String key : map.keySet()) {
            System.out.println("- " + key);
        }
    }

    /** Viser alle par (entrySet) */
    private static void printEntries(Map<String, Integer> map) {
        System.out.println("\nAlle par (entrySet):");
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println("* " + e.getKey() + " -> " + e.getValue());
        }
    }

    /** Opgaver/idéer til HashMap */
    private static void printMapTasks() {
        System.out.println("\n--- Opgaver (HashMap) ---");
        System.out.println("1) Skriv en metode: findMinLevel(map) -> returnér gamertag med laveste level.");
        System.out.println("2) Skriv en metode, der tæller hvor mange spillere har level >= en grænse.");
        System.out.println("3) Lav en søgning: giv et level, returnér alle gamertags med præcis det level.");
        System.out.println("4) Udvid værdien til en liste: Map<String, List<String>> (achievements).");
        System.out.println("5) Udskriv mappet sorteret på gamertag (hint: kopier keySet til List og sortér).");
    }

    /** Typiske fejl ved HashMap – printes som reminder */
    private static void printMapPitfalls() {
        System.out.println("\n⚠️ Typiske fejl med HashMap:");
        System.out.println("- Forventet rækkefølge: HashMap garanterer ikke rækkefølge ved iteration.");
        System.out.println("- Duplikerede nøgler findes ikke: put(key, value) overskriver eksisterende værdi.");
        System.out.println("- get(key) kan returnere null, hvis nøglen ikke findes (pas på NullPointerException).");
    }

    // -----------------------------
    // Hjælpe-metoder (fælles)
    // -----------------------------

    /** Læs heltal robust uden at forlade Scanner i en dårlig tilstand */
    private static int readIntSafe() {
        // Læs linje som tekst og forsøg at parse til int (uden try-catch-tricks i loopet)
        while (true) {
            String line = input.nextLine().trim();
            boolean ok = isInteger(line);
            if (ok) return Integer.parseInt(line);
            System.out.print("Ikke et heltal. Prøv igen: ");
        }
    }

    /** Simpel integer-validering for begyndere */
    private static boolean isInteger(String s) {
        if (s.isEmpty()) return false;
        int start = (s.charAt(0) == '-' ? 1 : 0);
        if (start == 1 && s.length() == 1) return false;
        for (int i = start; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    /** Spørg efter en størrelse (bruges til både List og Map) */
    private static int askSize(String prompt) {
        System.out.print(prompt);
        int n = readIntSafe();
        if (n < 0) n = 0; // ingen negative størrelser
        return n;
    }

    /** Tjekker om et indeks er gyldigt for en given størrelse */
    private static boolean isValidIndex(int index, int size) {
        return index >= 0 && index < size;
    }
}
