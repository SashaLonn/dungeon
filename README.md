# Dragon Treasure – Del 1

D0019N Programutveckling med Java, Luleå tekniska universitet

**Grupp 8**

- Amada Effio
- Ramiro Grondona
- Oleksandra Soloviova


## Om spelet

Spelaren står utanför Stockholms slott och har hört att det finns en skattkista
i ett av rummen. Spelaren tar sig mellan slottets rum med väderstreck och möter
de som bor där.

Del 1 handlar bara om navigering och beskrivningar av rum. Det finns inga strider
och inga föremål.

## Svenska tecken 'ö'

För att gå österut kan man skriva 'ö' eller 'o'. 'o' fungerar alltid.
För att kunna använda 'ö' kör du kommandot `chcp 65001` i Windows-terminalen innan du startar spelet, så att terminalen använder UTF-8.

## Så kör du spelet

Kräver Java 21 eller senare.
Stå i projektmappen (dungeon) och skriv i terminalen:

``` 
javac src/*.java
java src.DragonTreasure

```
Alternativt: öppna DragonTreasure.java i IntelliJ/VS Code och tryck Run.
Styr med n, s, ö/o eller v och tryck Enter.

Kommandon i spelet:

| Kommando | Betydelse |
|---|---|
| `n` | gå norrut |
| `s` | gå söderut |
| `ö` eller `o`| gå österut |
| `v` | gå västerut |


## Karta
![Karta](bilder/karta.jpg)

| Nr | Rum | Dörrar |
|---|---|---|
| 1 | Utanför slottet (start) | ö → 2,  v → avsluta spelet|
| 2 | Trapphallen | n → 4, s → 3, ö → 5, v → 1 |
| 3 | Kungens korvrum | n → 2 |
| 4 | Drakes rum | s → 2, ö → 5, n → 7 (del 2) |
| 5 | Korridoren, östra flygeln | v → 2, n → 4, ö → 6 |
| 6 | Livrustkammaren | v → 5 |
| 7 | Skattkammaren | _(ej nåbar i del 1)_ |

## Klasser


Klasserna följer klassdiagrammet i uppgiften (figur 2).
`-` betyder privat, `+` betyder publik.

| Klass | Attribut | Metoder |
|---|---|---|
| `DragonTreasure` | – | `+ setupGame(): void`<br>`+ endGame(): void` |
| `Dungeon` | `- currentRoom: Room`<br>`- welcomeMessage: String`<br>`- player: Player` *(tillägg)*<br>`- rooms: ArrayList<Room>` *(tillägg)* | `+ playGame(): void` |
| `Room` | `- roomDesc: String` | `+ doNarrative(): void` |
| `Door` | `- position: char`<br>`- locked: boolean`<br>`- nextRoom: Room` *(tillägg)* | `+ isLocked(): boolean` |
| `Player` | `- name: String` | – |

### Samband mellan klasserna

![Aktivitetsdiagram](bilder/aktivitetsdiagram.png)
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
5. **Hur en dörr vet vart den leder.** Klassen `Door` har fått ett extra fält,
   `nextRoom` av typen `Room`, som pekar direkt på rummet bakom dörren. Vi valde
   en referens till `Room` i stället för ett index eller ett rumsnamn, eftersom
   kompilatorn då kontrollerar att dörren leder till ett riktigt rum och
   `Dungeon` kan byta rum utan att leta i listan.
6. **En dörr per håll.** En passage mellan två rum består av två `Door`-objekt,
   ett i varje rum. Till exempel har trapphallen en dörr åt öster till
   korridoren, och korridoren en dörr åt väster tillbaka till trapphallen.
   Det följer klassdiagrammet, där varje dörr tillhör exakt ett rum.
7. **Spelarens namn kan inte ändras.** `Player` har en getter men ingen setter
   för namnet, eftersom namnet inte ändras under spelet.
8. **Dungeon håller spelaren och rummen.** Klassdiagrammet visar sambanden
   Dungeon–Player och Dungeon–Room som linjer. I koden blir de fälten `player`
   och `rooms` i `Dungeon`. Både spelaren och rumslistan skapas i `setupGame()`
   och skickas in via konstruktorn.
9. **Startrummet skickas in.** `setupGame()` bestämmer var spelet börjar genom
   att skicka in startrummet (utanför slottet) som `currentRoom` i konstruktorn.
   Ordningen i rumslistan spelar därför ingen roll.
10. **Hur spelet slutar.** Spelet slutar när spelaren lämnar slottet genom att
    gå västerut från rummet utanför slottet. Den dörren har `nextRoom` satt
    till `null`, vilket betyder att den leder ut ur spelet. Skattkammaren är
    låst i del 1 och kan därför inte nås. Att nå skattkammaren blir det andra
    sättet att avsluta spelet i del 2.
11. **Fel inmatning.** Om spelaren skriver något annat än n, s, ö, o eller v, eller
    bara trycker [Enter], skrivs ett meddelande ut och spelaren får försöka igen.
    Om spelaren väljer en riktning där det inte finns någon dörr får hen veta
    det och stannar i samma rum.
12. **Reservbokstav för öster.** Eftersom vissa terminaler har problem med att läsa in svenska tecken accepterar spelet både ö och o för österut. Bokstaven "o" omvandlas till "ö" direkt efter läsningen. Dörrtexten visar [ö].

## Planerat för del 2

- Spelaren ger korven från kungen till Drake, som då släpper vidare spelaren
  till skattkammaren.
- Skattkammaren öppnas med nyckeln från Livrustkammaren.

## AI-användning

Vi har använt AI-verktyg som stöd, främst för att
förklara begrepp och felmeddelanden, hjälpa till med git-kommandon och granska koden.
All kod är skriven och testad av gruppen, och alla i gruppen kan
förklara hur den fungerar.