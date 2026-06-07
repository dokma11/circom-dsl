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
  - *Meta-metamodel* (*M3*): jezik za opisivanje metamodela (npr. Ecore / MOF).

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

== Reference
