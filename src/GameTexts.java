package src;
/**
 * Samlar alla texter i spelet Dragon Treasure: välkomsttexter och rumsbeskrivningar.
 * Varje text är en konstant (public static final) och används som
 * roomDesc när rummen skapas i setupGame(), till exempel:
 * new Room(GameTexts.OUTSIDE_CASTLE)
 */
public class GameTexts {

    // ===== Välkomsttexter =====

    /** Visas först, innan spelaren har skrivit sitt namn. */
    public static final String GAME_TITLE = """
            ==========================================
                Välkommen, %s, till Dragon Treasure
                en skattjakt på Stockholms slott.
                Lycka till  du kommer att behöva det.
            ==========================================""";

    /** Ber spelaren skriva sitt namn. */
    public static final String ASK_NAME =
            "Skriv ditt namn och tryck på [Enter] för att starta ett nytt spel...";

    /**
     * Välkomnar spelaren med namn. %s byts ut mot namnet med String.format,
     * till exempel: String.format(GameTexts.WELCOME_PLAYER, player.getName())
     */
    public static final String WELCOME_PLAYER =
            "Välkommen %s till din skattjakt! Lycka till  du kommer att behöva det.";

    // ===== Rumsbeskrivningar =====

    /** Rum 1: utanför slottet, där spelet börjar. */
    public static final String OUTSIDE_CASTLE = """
            Du står utanför slottet i Stockholm. Det är en vanlig höstdag: regnigt, grått
            och mörkt. Du vill komma in i slottet eftersom du har hört att det finns en
            skattkista i ett av rummen. Men vägen dit kan vara farligare än morgonrusningen
            i tunnelbanan. Vågar du träffa alla som bor i slottet, gå österut?""";

    /** Rum 2: trapphallen. */
    public static final String STAIR_HALL = """
            Du kliver in i en storslagen hall. En dammig kristallkrona hänger från det höga
            taket och dina steg ekar över marmorgolvet. Porträtt av gamla kungligheter
            följer dig med blicken.
            Åt öster reser sig en bred dubbeltrappa med ett utsmyckat räcke. En lyxig och
            något sliten röd matta försvinner upp i mörkret. I den norra väggen finns en
            smal sidodörr av mörkt trä. En liknande dörr leder söderut, där ett svagt ljus
            sipprar genom springan och du tycker att du känner en svag doft av korv.
            Bakom dig, åt väster, står slottets entré fortfarande öppen.""";

    /** Rum 3: kungens korvrum. */
    public static final String KING_ROOM = """
            Du kommer in i ett rum där du ser en person med en korv med bröd-hatt bakom en
            grilldisk. Personen vänder sig om och du ser att det är ingen mindre än
            Carl XVI Gustaf, kung över hela Sveriges rike, som står där.
            "Ers Majestät!" utbrister du.
            "Ja", svarar han. "I mitt rike får alla äta så många korv med bröd som de vill.
            Här, ta en och gå vidare och utforska slottet."
            Du tackar så mycket.""";

    /** Rum 4: Drakes rum. */
    public static final String DRAKE_ROOM = """
            Du kliver in i ett rum som är en kontrast mot det man vanligtvis ser på
            Kungliga slottet. Väggarna är täckta av guldskivor, rosa neonljus lyser över en
            gigantisk sammetssoffa och ur högtalarna strömmar melankolisk hiphop.
            Mitt i rummet står Drake, klädd i svart skinnjacka. Han betraktar dig med ett
            snett, gåtfullt leende, som om han redan vet hur ditt äventyr kommer att sluta.
            "Letar du efter draken?" frågar han.
            "Ja!" svarar du.
             "Bro, jag heter Drake. Inte draken. Men jag vet var han håller till."
            Han pekar mot dörren i norr.
            "Där inne. Men var försiktig. Han har betydligt sämre temperament än mina ex.""";

    /** Rum 5: korridoren i östra flygeln. */
    public static final String CORRIDOR = """
            Du kliver ut i en lång korridor i slottets östra flygel. Höga fönster släpper
            in ett blekt dagsljus som faller över välpolerade rustningar.
            Åt öster står en tung dubbeldörr med järnbeslag. Ovanför den sitter en skylt
            med texten "Livrustkammaren". I den norra väggen öppnar sig en smal passage
            till en liten spiraltrappa. Därifrån skymtar du blinkande ljus i skrikiga
            färger och hör hög musik.""";

    /** Rum 6: Livrustkammaren. */
    public static final String ARMOURY = """
            Nu hittar du äntligen ett rum som ser normalt ut för ett slott:
            Livrustkammaren. Du går runt bland gamla kläder, vagnar och vapen. Allt ser så
            elegant och vackert ut. Du undrar om kungarna förr också bjöd på korv. Sedan
            ser du kläder som man får prova. Du tar på dig en gammal dräkt, och i fickan
            hittar du en nyckel som du bestämmer dig för att behålla.""";

    /** Rum 7: skattkammaren. Används först i del 2. */
    public static final String TREASURE_ROOM = """
            (Beskrivning av skattkammaren kommer i del 2.)""";
}