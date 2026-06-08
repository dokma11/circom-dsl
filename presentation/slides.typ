#import "@preview/touying:0.6.1": *
#import themes.simple: *

#show: simple-theme.with(
  aspect-ratio: "16-9",
  config-info(
    title: [Poređenje jezika za transformaciju modela: ATL i ETL],
    subtitle: [DOMIJ - Prezentacija],
    author: [Vukašin Dokmanović, E2 79/2024],
    date: datetime.today(),
  ),
)

#title-slide[
  #align(left + top)[
    = Poređenje jezika za transformaciju modela: ATL i ETL
    #v(0.8em)
    DOMIJ - Prezentacija
    #v(0.6em)
    Vukašin Dokmanović, E2 79/2024
    #linebreak()
    #datetime.today().display()
  ]
]

== Gde se nalazimo u MDSE-u?

- Modeli nisu samo dokumentacija. U *MDSE-u*, modeli su *primarni razvojni artefakti* (kod).
- *Arhitektura u nivoima*:
  - *Model* (*M1*): konkretan sistem (npr. naš dijagram klasa).
  - *Metamodel* (*M2*): jezik modela (npr. UML pravila, poput: šta je klasa, šta je atribut).
  - *Meta-metamodel* (*M3*): jezik za opisivanje metamodela (npr. Ecore / MOF). @wimmer2011executable.

== Model-to-Model (M2M) transformacije

- *Automatizovani proces* koji iz izvornog modela ($M_S$) generiše ciljni model ($M_T$).
- Pravila transformacije se pišu na nivou metamodela ($MM_S arrow.r MM_T$), a izvršavaju nad *konkretnim modelima*.
- *Klasifikacije transformacija*:
  - *one-to-one* (jedan-na-jedan), *one-to-many* (jedan-na-više), *many-to-one* (više-na-jedan), *many-to-many* (više-na-više)
  - *exogenous* (eksterno generisani model), *endogenous* (interno generisani model)
  - *vertical* (vertikalna), *horizontal* (horizontalna)
  - *out-place* (izvan mesta), *in-place* (unutar istog mesta)

== Jezici za M2M transformacije

- *ATL* (Atlas Transformation Language)
- *ETL* (Epsilon Transformation Language)

= Šta je ATL (Atlas Transformation Language)?

- Razvijen od strane INRIA i LINA (Nantes) u okviru Eclipse GMT inicijative @eclipse_help.
- Odgovor na potrebu za namenskim jezikom (DSL) za transformacije, umesto korišćenja opštih jezika (poput Jave).
- *Hibridni jezik* sa snažnim naglaskom na *deklarativni pristup*.
  - *Deklarativno:* Fokus na mapiranje elemenata (izvor $arrow.r$ cilj).
  - *Imperativno:* Dozvoljeno samo kada deklarativni pristup nije dovoljno izražajan.
- Oslanja se na *OCL* (Object Constraint Language) za navigaciju, filtriranje i upite nad modelima.
- U poređenju sa drugim M2M jezicima, ATL i ETL su često analizirani zajedno u empirijskim studijama @paige2011.

= Struktura i komponente ATL-a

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

= Vrste pravila u ATL modulima

Unutar modula, transformacija se izvršava kroz tri vrste pravila:

- *Matched Rules* (Uparena pravila):
  - Osnova deklarativnog ATL-a.
  - ATL engine automatski prolazi kroz izvorni model, pronalazi poklapanja i kreira ciljne elemente.
- *Lazy Rules* (Lenja pravila):
  - Uparena pravila koja se ne izvršavaju automatski.
  - Izvršavaju se *isključivo* kada ih neko drugo pravilo eksplicitno pozove.
- *Called Rules* (Pozvana pravila):
  - Čisto imperativna pravila (nalik procedurama).
  - Moraju se pozvati ručno, prihvataju parametre i generišu elemente.

= Anatomija ATL datoteke i Režimi rada

Svaki ATL modul (`.atl` fajl) ima strogo definisanu strukturu sekcija:

1. *Header section* (Zaglavlje): Definiše naziv modula, ulazne/izlazne modele i metamodele, kao i režim rada.
   - `module Book2Publication;`
   - `create OUT : Publication from IN : Book;`
2. *Import section* (Uvoz): Omogućava uvoz spoljnih biblioteka (npr. `uses strings;`).
3. *Helpers / Rules section:* Centralni deo koda sa pomoćnim funkcijama i pravilima.

== Režimi izvršavanja (Execution Modes):
- *Normal Mode (`from`):* Klasična *out-place* transformacija. Izvor je zaključan (read-only), a ciljni model se gradi od nule.
- *Refining Mode (`refining`):* Namenski režim za *in-place* modifikacije (refaktorisanje modela). Programer menja samo specifične elemente, dok ATL motor automatski kopira sve ostale nepromenjene elemente u izlazni model.

= Tipovi podataka i OCL operacije

ATL se oslanja na OCL specifikaciju za tipove podataka i operacije nad njima:

- *Primitivni tipovi* (Primitive Data Types):
  - `Boolean`, `Integer`, `Real`, `String`
- *Kolekcije* (Collection Data Types):
  - `Bag` (neuređena zbirka, dozvoljava duplikate)
  - `Set` (neuređena zbirka, bez duplikata)
  - `Sequence` (uređena zbirka, dozvoljava duplikate)
  - `OrderedSet` (uređena zbirka, bez duplikata)

== Ključne OCL operacije nad kolekcijama:
- Navigacija i selekcija: `->select(v | ...)` i `->reject(v | ...)`
- Iteratori: `->collect(v | ...)` (mapiranje elemenata)
- Provera: `->exists(v | ...)` i `->forAll(v | ...)`
- Pristup svim instancama metamodela: `Metamodel!Klasa.allInstances()`

= Primer: Kompletan izgled ATL koda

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
        c : UML!Class (c.isAbstract = false)
    to 
        t : DB!Table (
            name <- c.getCleanName(),
            columns <- c.attributes->select(a | a.isValid)
        )
}
```

#v(1cm)
#align(center)[
*Hvala na pažnji!*

Pitanja?
]

== Reference
Osnovni koncepti MDSE-a i metamodelovanja obrađeni su u @brambilla2017model.

#bibliography("refs.bib", title: [Reference])
