#import "@preview/touying:0.6.1": *
#import themes.simple: *

#show: simple-theme.with(
  aspect-ratio: "16-9",
  config-common(slide-level: 2),
  config-info(
    title: [Poređenje jezika za transformaciju modela: ATL i ETL],
    subtitle: [Domensko orijentisano modelovanje i jezici - Prezentacija],
    author: [Vukašin Dokmanović, E2 79/2024],
  ),
)

#set text(size: 20pt)

#show raw.where(block: false): it => box(
  fill: rgb("#f3f3f3"),
  inset: (x: 0.28em, y: 0.10em),
  radius: 0.14em,
  baseline: 15%,
)[
  #text(fill: rgb("#c7254e"), font: "DejaVu Sans Mono")[#it.text]
]

#show raw.where(block: true): it => block(
  width: 100%,
  fill: rgb("#f3f3f3"),
  inset: (x: 0.7em, y: 0.55em),
  radius: 0.18em,
  stroke: 0.4pt + rgb("#dddddd"),
)[
  #set text(font: "DejaVu Sans Mono", size: 0.88em)
  #it
]

#slide[
  #align(left + top)[
    #set text(size: 25pt)
    #text(
      size: 1.5em,
      weight: "bold",
    )[Poređenje jezika za transformaciju modela: ATL i ETL]
    #v(0.8em)
    Domensko orijentisano modelovanje i jezici - Prezentacija
    #v(0.6em)
    Vukašin Dokmanović, E2 79/2024
  ]
]
== Gde se nalazimo u MDSE-u?

- Modeli nisu samo dokumentacija. U *MDSE-u*, modeli su *primarni razvojni artefakti* (kod).
- *Arhitektura u nivoima*:
  - *Model* (*M1*): model konkretnog sistema (npr. naš dijagram klasa).
  - *Metamodel* (*M2*): jezik modela (npr. UML pravila, poput: šta je klasa, šta je atribut).
  - *Meta-metamodel* (*M3*): jezik za opisivanje metamodela (npr. Ecore / MOF). @muller2005executable.

== Model-to-Model (M2M) transformacije

- *Automatizovani proces* koji iz izvornog modela ($M_S$) generiše ciljni model ($M_T$).
- Pravila transformacije se pišu na nivou metamodela ($MM_S arrow.r MM_T$), a izvršavaju nad *konkretnim modelima*.
- *Klasifikacije transformacija*:
  - *one-to-one* (jedan-na-jedan), *one-to-many* (jedan-na-više), *many-to-one* (više-na-jedan), *many-to-many* (više-na-više)
  - *exogenous* (izvorni i ciljni model koriste različite metamodele), *endogenous* (izvorni i ciljni model koriste isti metamodel)
  - *vertical* (različiti nivoi apstrakcije), *horizontal* (isti nivo apstrakcije)
  - *out-place* (izvan mesta), *in-place* (unutar istog mesta)

== Jezici za M2M transformacije

- *ATL* (Atlas Transformation Language)
- *ETL* (Epsilon Transformation Language)

== Šta je ATL (Atlas Transformation Language)?

- Razvijen od strane INRIA i LINA (Nantes) u okviru Eclipse GMT inicijative @eclipse_help, uz kasnije industrijske dorade ATL 3.1 @piers2010atl31.
- Odgovor na potrebu za namenskim jezikom za transformacije, umesto korišćenja opštih jezika (poput Jave).
- *Hibridni jezik* sa snažnim naglaskom na *deklarativni pristup*.
  - *Deklarativno*: fokus na mapiranje elemenata (izvor $arrow.r$ cilj).
  - *Imperativno*: dozvoljeno samo kada deklarativni pristup nije dovoljno izražajan.
- Oslanja se na *OCL* (Object Constraint Language) za navigaciju, filtriranje i upite nad modelima.

== Struktura i komponente ATL-a

ATL datoteke se dele na tri ključne vrste u zavisnosti od uloge:

1. *Modules* (Moduli)
  - Glavne izvršne jedinice za Model-to-Model (M2M) transformacije.
  - Sadrže deklarativna i imperativna pravila mapiranja.
  - Naziv modula mora da se poklapa sa nazivom fajla.
2. *Queries* (Upiti)
  - Nezavisni delovi koda koji računaju jednu specifičnu vrednost nad modelom.
  - Ne prave novi model, rezultat je najčešće primitivni tip ili tekstualni fajl.
3. *Libraries* (Biblioteke)
  - Sadrže pomoćne funkcije (*helpers*) koje se mogu ponovo iskoristiti kroz više modula ili upita.
  - Pomažu u modularizaciji koda.

== Vrste pravila u ATL modulima

Unutar modula, transformacija se izvršava kroz tri vrste pravila:

- *Matched Rules* (Uparena pravila):
  - Osnova deklarativnog ATL-a.
  - ATL engine automatski prolazi kroz izvorni model, pronalazi poklapanja i kreira ciljne elemente.
- *Lazy Rules* (Lenja pravila):
  - Uparena pravila koja se ne izvršavaju automatski.
  - Izvršavaju se *isključivo* kada ih neko drugo pravilo eksplicitno pozove.
- *Called Rules* (Pozvana pravila):
  - Čisto imperativna pravila (nalik procedurama).
  - Moraju se pozvati ručno, mogu kreirati elemente ili izvršavati proizvoljnu imperativnu logiku.

== Anatomija ATL datoteke

Svaki ATL modul (`.atl` fajl) ima strogo definisanu strukturu sekcija:

1. *Header section* (Zaglavlje): definiše naziv modula, ulazne/izlazne modele i metamodele, kao i režim rada.
  - `module Book2Publication;`
  - `create OUT : Publication from IN : Book;`
2. *Import section* (Uvoz): omogućava uvoz spoljnih biblioteka (npr. `uses strings;`).
3. *Helpers / Rules section*: centralni deo koda sa pomoćnim funkcijama i pravilima.

== Režimi izvršavanja (Execution Modes):
- *Normal Mode (`from`)*: klasična *out-place* transformacija. izvor je zaključan (read-only), a ciljni model se gradi od nule.
- *Refining Mode (`refining`)*: namenski režim za *in-place* modifikacije (refaktorisanje modela). Programer menja samo specifične elemente, dok ATL motor automatski kopira sve ostale nepromenjene elemente u izlazni model.

== Tipovi podataka i OCL operacije

ATL se oslanja na OCL specifikaciju za tipove podataka i operacije nad njima:

- *Primitivni tipovi* (Primitive Data Types):
  - `Boolean`, `Integer`, `Real`, `String`
- *Kolekcije* (Collection Data Types):
  - `Bag` (neuređena kolekcija, dozvoljava duplikate)
  - `Set` (neuređena kolekcija, bez duplikata)
  - `Sequence` (uređena kolekcija, dozvoljava duplikate)
  - `OrderedSet` (uređena kolekcija, bez duplikata)

== Ključne OCL operacije nad kolekcijama:
- Navigacija i selekcija: `->select(v | ...)` i `->reject(v | ...)`
- Iteratori: `->collect(v | ...)` (mapiranje elemenata)
- Provera: `->exists(v | ...)` i `->forAll(v | ...)`
- Pristup svim instancama metamodela: `Metamodel!Klasa.allInstances()`

== Primer: Kompletan izgled ATL koda

Napomena: primer pretpostavlja metamodele `UML` i `DB`, kao i mapiranje `UML!Attribute -> DB!Column`.

```atl
-- Header Section
module Class2Table;
create OUT : DB from IN : UML;

-- Import Section
uses MojaBiblioteka;

-- Helper (Primer funkcije na nivou metamodela)
helper context UML!Class def : getCleanName() : String =
    self.name.trim();

-- Rule Section
rule Class2Table {
    from
        c : UML!Class (not c.isAbstract)
    to
        t : DB!Table (
            name <- c.getCleanName(),
            columns <- c.attributes->select(a | a.name <> '')
        )
}

rule Attribute2Column {
    from
        a : UML!Attribute (a.name <> '')
    to
        col : DB!Column (
            name <- a.name
        )
}
```

== Epsilon ekosistem

- *Epsilon* predstavlja sveobuhvatnu platformu i familiju namenskih jezika za upravljanje i rad sa modelima.
- Umesto jednog masivnog alata, Epsilon nudi modularne jezike optimizovane za konkretne faze u MDSE-u (,,jedan jezik za jedan zadatak''):
  - *ETL* (Transformation Language): namenski jezik za transformaciju modela.
  - *EVL* (Validation Language): namenski jezik za definisanje složenih poslovnih pravila i ograničenja nad modelima.
  - *EGL* (Generation Language): namenski jezik za generisanje izvornog programskog koda (Java, Rust, C++) iz modela.
- Svi ovi jezici su integrisani i izgrađeni povrh iste jezičke osnove: *EOL*-a, što drastično smanjuje krivu učenja unutar ekosistema.

== Šta je EOL (Epsilon Object Language)?

- Svi specifični jezici u Epsilonu (za transformacije, validaciju, generisanje koda) izgrađeni su povrh EOL-a.
- Inspirisan *OCL*-om i proširuje ga imperativnim mogućnostima.
- *Ključna razlika u odnosu na OCL:*
  - *OCL* je strogo deklarativan i sporedan (ne može da menja stanje modela, služi samo za upite i ograničenja).
  - *EOL* je *hibridni jezik* koji zadržava ,,_OCL-like_" sintaksu za upite (`.select()`, `.allInstances`), ali donosi _imperativne konstrukte_ (izvorni kod može da stvara objekte, koristi petlje, grana se i direktno menja model).
- Omogućava direktan rad sa heterogenim modelima i pozivanje izvornih Java biblioteka.

== Šta je ETL (Epsilon Transformation Language)?

- Razvijen na Univerzitetu u Jorku (University of York) u okviru *Epsilon* ekosistema @eclipse_epsilon.
- Dizajniran sa akcentom na *fleksibilnost i pragmatičnost* sa ciljem da reši neke od problema čisto deklarativnih jezika.
- *Hibridni jezik* koji prirodno balansira između deklarativnog i imperativnog stila:
  - *Deklarativna struktura pravila:* definiše se mapiranje (transformiši element $X$ u element $Y$).
  - *Imperativno telo pravila:* bilo koji kompleksan algoritam unutar pravila se piše slobodno kroz EOL blokove.

== Anatomija ETL datoteke i Pravila

Struktura ETL modula (`.etl` fajl) sastoji se iz tri jasne sekcije:
1. *Import section* (Uvoz): omogućava uvoz drugih ETL modula ili fajlova iz Epsilon familije (npr. `import "Validacija.evl";`). Podržava nasleđivanje i *redefinisanje (overriding)* uvezenih pravila.
2. *Rules section*: centralni deo sa pravilima transformacije.
3. *Operations section*: EOL metode/operacije kojima se proširuju koncepti metamodela (ekvivalent ATL helperima).

== Napredne karakteristike pravila:
- *Modifikatori (Anotacije)*:
  - `@abstract` (pravilo koje se nasleđuje preko `extends`),
  - `@greedy` (za polimorfna poklapanja tipova),
  - `@lazy` (izvršava se isključivo na poziv) i
  - `@primary` (daje prioritet rezultatu pravila).
- *Inicijalizacija*: ciljni parametri u `to` sekciji mogu primiti izraz za inicijalizaciju radi dinamičkog određivanja konkretnog podtipa u letu na osnovu izvornog modela.

== Životni ciklus i Semantika izvršavanja

ETL motor prati strogo definisan redosled izvršavanja elemenata kroz tri ključne faze:

1. *Izvršavanje PRE blokova*:
  - Pokreću se deklarisani `pre` blokovi (lokalni i nasleđeni) pre bilo kog pravila, a služe za inicijalizaciju globalnog konteksta transformacije ili ispis logova.
2. *Evaluacija i izvršavanje pravila*:
  - Motor prolazi kroz sve elemente. Pravilo se primenjuje ako se tip poklapa (ili je podtip) i ako element zadovoljava `guard` uslov lokalnog pravila i svih pravila koje ono proširuje (`extends`).
3. *Izvršavanje POST blokova*:
  - Nakon što su sva pravila izvršena, pokreću se `post` blokovi. Odlični su za završne proračune ili čuvanje grafa praćenja iz `System.context.transformationTrace`.

== Epsilon (EOL) Tipovi podataka i Izrazi

Svi tipovi i operacije dolaze iz EOL jezika:

- *Primitivni tipovi:* `Boolean`, `Integer`, `Real`, `String`, ali i `Native` (direktno instanciranje Java objekata unutar transformacije).
- *Kolekcije* (Collection Types):
  - `Bag` (neuređena zbirka, sa duplikatima)
  - `Set` (neuređena zbirka, bez duplikata)
  - `Sequence` (uređena zbirka, sa duplikatima)
  - `OrderedSet` (uređena zbirka, bez duplikata)

== Ključne EOL operacije i "Sintaksni šećer":
- *Sintaksa*: za razliku od ATL-a, koristi se obična tačka (`.`), a ne strelica (`->`) (npr. `.select()`, `.reject()`).
- *Iteracija*: pored `.collect()`, dozvoljene su klasične imperativne `for` i `while` petlje.
- *Interaktivnost*: podržana komunikacija sa korisnikom tokom izvršavanja (npr. `UserInput.confirm()` unutar guard-a).

== Napredna rezolucija i Ekvivalentni operator

- *Mehanizam praćenja kroz `.equivalent()` i `.equivalents()`:*
  - Pozivom nad izvornim elementom, engine pretražuje uspostavljeni graf praćenja. Ako element nije transformisan, engine pokreće odgovarajuće (i lenje) pravilo da izračuna par u ciljnom modelu.

== Specijalni operator dodele (`::=`)
- Najčešći šablon u transformacijama jeste dodela ekvivalentnog elementa. ETL uvodi ugrađeni sintaksni šećer preko operatora `::=` koji automatski poziva `.equivalent()` nad desnom stranom pre nego što izvrši dodelu:
  - `t.columns ::= c.attributes.select(a | a.name.isDefined() and a.name <> "");`
  - Gornji izraz zamenjuje potrebu za eksplicitnim pisanjem `.equivalent()` poziva na kraju filtriranja, što znatno skraćuje kod i povećava čitljivost specifikacije.

== Primer: Kompletan izgled ETL koda

```etl
-- Import Section
import "KonverzijaStringova.eol";

-- Pre Block
pre { "Zapoceto mapiranje modela...".println(); }

-- Rule Section: Transformacija klase u tabelu
rule Class2Table
    transform c : UML!Class
    to t : DB!Table {

    -- Uslov unutar pravila (Guard)
    guard : not c.isAbstract

    -- Imperativno telo pravila uz koriscenje ::= operatora
    t.name = c.getCleanName();
    t.columns ::= c.attributes.select(a | a.name.isDefined() and a.name <> "");
}

rule Attribute2Column
    transform a : UML!Attribute
    to col : DB!Column {
    guard : a.name.isDefined() and a.name <> ""
    col.name = a.name;
}

-- Operations Section (Ekvivalent ATL helperima)
operation UML!Class getCleanName() : String {
    return self.name.trim();
}
```

== Direktno poređenje: ATL vs. ETL

#table(
  columns: (1.2fr, 2fr, 2fr),
  inset: 8pt,
  align: horizon,
  stroke: 0.5pt + luma(120),
  [Kriterijum], [ATL (Eclipse)], [ETL (Epsilon)],
  [Upitni jezik],
  [Strogi OCL (čisto funkcionalni)],
  [EOL (OCL proširen imperativom)],

  [Sintaksa dodele],
  [Deklarativne strelice ($arrow.l$)],
  [Imperativno (`=`) i ekvivalentno (`::=`)],

  [Životni ciklus], [Nema pre/post faze], [Eksplicitni pre i post blokovi],
  [Modularnost],
  [Helperi i fiksne biblioteke],
  [Nasleđivanje modula, pravila i redefinisanje],

  [Interaktivnost],
  [Nemoguća (striktno batch režim)],
  [Podržana (korisnički unos tokom izvršavanja)],

  [Heterogenost], [Primarno EMF (Ecore)], [EMF, XML, CSV, Relacione baze],
)

== Izvršavanje: Traceability i Modifikacija modela

- *Mehanizam praćenja (Traceability)*:

  - *ATL*: kreira internu, nevidljivu mapu transformisanih elemenata. Ako se pravila ciklično preklapaju, debagovanje i održavanje koda postaju izuzetno kompleksni.

  - *ETL*: koristi eksplicitni Traceability Graph. Kroz operacije .equivalent() i .equivalents(), programer u svakom trenutku može programski da ispita i promeni tok istorije transformacije.

- *Modifikacija ulaznog modela (In-place / In-flight)*:

  - *ATL Normal Mode*: izvor je striktno Read-Only.

  - *ATL Refining Mode*: omogućava in-place modifikaciju, ali motor vrši kopiranje celog modela u pozadini.

  - *ETL*: nema poseban režim rada; dopušta in-flight izmene. Možete modifikovati izvorni element direktno u telu pravila dok transformacija traje.

== Šta kaže literatura? Empirijska analiza

- Nalazi empirijskih studija (@struber2016empirical):

- Kriva učenja (*learning curve*) i ljudski faktori:

  - *ETL* je znatno intuitivniji za inženjere koji dolaze iz sveta tradicionalnog programiranja (Java, C++), zbog hibridnog/imperativnog stila @struber2016empirical.

  - *ATL* zahteva kognitivnu promenu paradigme ka čistom funkcionalnom razmišljanju i OCL logici.

- Održavanje koda i kvalitet u praksi:

  - Za jednostavne transformacije, *ATL* kod je kraći i formalno elegantniji.

  - Pri skaliranju na kompleksne industrijske sisteme, programeri u praksi preferiraju hibridni i eksplicitni pristup (*ETL*) zbog lakšeg debagovanja i održavanja koda.

== Zaključak

- *ATL* ostaje ,,zlatni standard" i sigurna luka za formalno čiste, striktno deklarativne transformacije unutar standardnog Eclipse/EMF ekosistema (kako je i prikazano u Poglavlju 8 knjige @brambilla2017model).

- *ETL* predstavlja evoluciju ka pragmatičnom inženjerstvu, samim time je idealan izbor za heterogene sisteme, kompleksnu biznis logiku i timove koji žele bržu adaptaciju.

- Izbor jezika direktno zavisi od kompleksnosti samog metamodela i stvarne potrebe za integracijom sa nesrodnim tehnologijama @muller2005executable.

#centered-slide()[
  #align(center)[
    = Hvala na pažnji!
    #v(1cm)
    Pitanja?
  ]
]

== Reference
Osnovni koncepti MDSE-a i metamodelovanja obrađeni su u @brambilla2017model.

#bibliography("refs.bib", title: [Reference])
