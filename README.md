# dungeon

# Dragon Treasure – Del 1

D0019N Programutveckling med Java, Luleå tekniska universitet

**Grupp:** 

## Om spelet

Spelaren står utanför Stockholms slott och har hört att det finns en skattkista
i ett av rummen. Spelaren tar sig mellan slottets rum med väderstreck och möter
de som bor där.

Del 1 handlar bara om navigering och beskrivningar av rum. Det finns inga strider
och inga föremål.

## Så kör du spelet

_(fyll i: vilken klass som har `main`, hur man kompilerar och kör)_

Kommandon i spelet:

| Kommando | Betydelse |
|---|---|
| `n` | gå norrut |
| `s` | gå söderut |
| `ö` | gå österut |
| `v` | gå västerut |

## Karta

| Nr | Rum | Dörrar |
|---|---|---|
| 1 | Utanför slottet (start) | ö → 2 |
| 2 | Trapphallen | n → 4, s → 3, ö → 5, v → 1 |
| 3 | Kungens korvrum | n → 2 |
| 4 | Drakes rum | s → 2, ö → 5, n → 7 (låst) |
| 5 | Korridoren, östra flygeln | v → 2, n → 4, ö → 6 |
| 6 | Livrustkammaren | v → 5 |
| 7 | Skattkammaren | _(ej nåbar i del 1)_ |

## Klasser

Klasserna följer klassdiagrammet i uppgiften (figur 2).
`-` betyder privat, `+` betyder publik.

| Klass | Attribut | Metoder |
|---|---|---|
| `DragonTreasure` | – | `+ setupGame(): void`<br>`+ endGame(): void` |
| `Dungeon` | `- currentRoom: Room`<br>`- welcomeMessage: String` | `+ playGame(): void` |
| `Room` | `- roomDesc: String` | `+ doNarrative(): void` |
| `Door` | `- position: char`<br>`- locked: boolean` | `+ isLocked(): boolean` |
| `Player` | `- name: String` | – |

### Samband mellan klasserna

| Från | Till | Antal | Typ |
|---|---|---|---|
| `DragonTreasure` | `Dungeon` | 1 – 1 | association |
| `Dungeon` | `Player` | 1 – 1 | association |
| `Dungeon` | `Room` | 1 – 1..* | komposition (en dungeon består av rum) |
| `Room` | `Door` | 1 – 1..4 | komposition (ett rum har 1–4 dörrar) |

_(Getters, setters och konstruktorer visas inte i tabellen, men finns i alla klasser enligt uppgiftens krav. Tillägg och ändringar jämfört med diagrammet beskrivs under Antaganden.)_

## Antaganden

1. **Trappan i trapphallen.** Dubbeltrappan åt öster i trapphallen leder upp
   till korridoren i slottets östra flygel. Därför går man österut från
   trapphallen och kommer till korridoren.
2. **Nyckeln i Livrustkammaren.** Spelaren hittar en nyckel i Livrustkammaren,
   men eftersom del 1 inte hanterar föremål förblir dörren till skattkammaren
   låst. Nyckeln används först i del 2.
3. **Den låsta dörren.** Om spelaren försöker gå genom en låst dörr skrivs ett
   meddelande ut och spelaren stannar i samma rum.
4. **Dörrlistan skrivs ut från dörrarna.** Rummens beskrivningar innehåller bara
   berättelsen. Vilka dörrar som finns skrivs ut av `doNarrative()` utifrån
   rummets `Door`-objekt.
5. **Hur en dörr vet vart den leder.** _(ÖPPEN – bestäms senare)_
6. **Hur spelet slutar i del 1.** _(ÖPPEN – bestäms senare)_
7. **Fel inmatning.** _(ÖPPEN – vad händer om spelaren skriver något annat än
   n/s/ö/v, eller en riktning där det inte finns någon dörr?)_

## Planerat för del 2

- Spelaren ger korven från kungen till Drake, som då släpper vidare spelaren
  till skattkammaren.
- Skattkammaren öppnas med nyckeln från Livrustkammaren.