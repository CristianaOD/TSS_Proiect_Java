# Testarea sumei cifrelor

## Cerința programului

Se dă un număr întreg `n`, cuprins între 1000 și 99999 inclusiv. Să se verifice dacă suma cifrelor lui `n` este un pătrat perfect mai mare sau egal cu 25.

Programul va întoarce un `String` astfel:

- Dacă n < 1000 sau n > 99999, întoarce `Numarul nu este valid` fără a calcula suma.
- Dacă 1000 ≤ n ≤ 99999 și suma respectă cerința, întoarce `DA`.
- Pentru orice alt număr din interval, întoarce `NU`.

**?** Presupunem că argumentul metodei Java [PatratPerfect.calculeaza(Integer n)](src/main/java/tss/PatratPerfect.java) este diferit de `null`.

Notăm suma cu S. Pentru numerele valide, 1 ≤ S ≤ 5 × 9 = 45. Cum 5² = 25, 6² = 36 și 7² = 49 > 45, singurele sume acceptate sunt **25 și 36**.

## Exercițiul 1 · Testare funcțională

**Date de intrare** — numărul întreg `n`.

**Date de ieșire** — `Numarul nu este valid`, `DA` sau `NU`.

În testarea funcțională alegem intrările și stabilim ieșirile așteptate pornind de la cerința programului. Folosim trei tehnici pentru a construi seturile de teste. În JUnit comparăm rezultatul fiecărui apel cu șirul așteptat. Semnul „–” indică o valoare neevaluată.

### 1a · [Clase de echivalență](src/test/java/tss/ClaseEchivalentaTest.java)

#### Clasele intrărilor

- **N₁** = {n ∈ ℤ | 1000 ≤ n ≤ 99999}, numere valide
- **N₂** = {n ∈ ℤ | n < 1000}, numere sub limita inferioară
- **N₃** = {n ∈ ℤ | n > 99999}, numere peste limita superioară

#### Clasele ieșirilor

- **I₁** = `"DA"`
- **I₂** = `"NU"`
- **I₃** = `"Numarul nu este valid"`

#### Clasele de echivalență finale

Partiționarea în clase de echivalență grupează intrările pentru care se aplică aceeași regulă și se așteaptă aceeași ieșire. Separăm N₂ și N₃ deoarece încalcă limite diferite, chiar dacă produc același mesaj.

**?** Alegem câte un reprezentant din fiecare clasă.

- **C₁** = {n ∈ N₁ | ieșirea este I₁}. Suma este 25 sau 36. Alegem n = 1789.
- **C₂** = {n ∈ N₁ | ieșirea este I₂}. Suma nu este nici 25, nici 36. Alegem n = 1233.
- **C₃** = {n ∈ N₂ | ieșirea este I₃}. Alegem n = 27.
- **C₄** = {n ∈ N₃ | ieșirea este I₃}. Alegem n = 102000.

#### Teste JUnit pentru clasele de echivalență

| Clasă | n | S | Ieșire așteptată |
|---|---:|---:|---|
| C₁ | 1789 | 25 | DA |
| C₂ | 1233 | 9 | NU |
| C₃ | 27 | – | Numarul nu este valid |
| C₄ | 102000 | – | Numarul nu este valid |

**Exemplu cu ieșirea DA.** Pentru 1789, suma este 1 + 7 + 8 + 9 = 25 = 5². Pragul de 25 este inclus.

**Exemplu cu ieșirea NU.** Pentru 1233, suma este 1 + 2 + 3 + 3 = 9 = 3². Deși este pătrat perfect, suma este sub pragul de 25.

### 1b · [Analiza valorilor de frontieră](src/test/java/tss/ValoriFrontieraTest.java)

Verifică dacă programul acceptă sau respinge corect valorile de la capetele intervalului. Intrarea este numărul întreg `n`. Pentru fiecare limită inclusă alegem și vecinul ei din afara intervalului.

- **Limita inferioară** - 999 și 1000.
- **Limita superioară** - 99999 și 100000.
- **Caz special inclus în teste** - 1699 are suma 25. Verificăm astfel că pragul sumei este inclus și obținem `DA`.

#### Teste JUnit pentru valorile de frontieră

| Alegere | n | S | Ieșire |
|---|---:|---:|---|
| Imediat sub minim | 999 | – | Numarul nu este valid |
| Minim | 1000 | 1 | NU |
| Maxim | 99999 | 45 | NU |
| Imediat peste maxim | 100000 | – | Numarul nu este valid |
| Pragul sumei | 1699 | 25 | DA |

### 1c · [Graf cauză–efect](src/test/java/tss/CauzaEfectTest.java)

Graful cauză–efect leagă condițiile de intrare (cauzele) de rezultatele posibile (efectele). Din aceste legături construim un tabel de decizie și alegem o intrare pentru fiecare regulă.

#### Cauze

- **C1** — `n` este valid, adică 1000 ≤ n ≤ 99999
- **C2** — `n` satisface cerința: suma cifrelor lui `n` este un pătrat perfect mai mare sau egal cu 25. Pentru o intrare validă, suma trebuie să fie 25 sau 36

#### Efecte

- **E1** — mesajul de eroare `Numarul nu este valid`
- **E2** — răspunsul `DA`
- **E3** — răspunsul `NU`

#### Legăturile dintre cauze și efecte

| Regulă | Relație logică | Când apare efectul? |
|---|---|---|
| R1 | `NOT C1 → E1` | Numărul este în afara intervalului |
| R2 | `C1 AND C2 → E2` | Numărul este valid și suma respectă cerința |
| R3 | `C1 AND NOT C2 → E3` | Numărul este valid, dar suma nu respectă cerința |

```mermaid
flowchart LR
    C1 --> A[NEGARE] --> E1["E1 · Numarul nu este valid"]
    C1 --> B[ȘI] --> E2["E2 · DA"]
    C2 --> B
    C1 --> D[ȘI] --> E3["E3 · NU"]
    C2 --> F[NEGARE] --> D
```

#### Construirea tabelului de decizie

Alocăm cinci rânduri celor două cauze și celor trei efecte. Pentru fiecare efect stabilim ce valori ale cauzelor îl produc. Folosim 1 pentru adevărat și 0 pentru fals.

- **E1 = 1** cere C1 = 0. Marcăm C2 cu 0 deoarece programul respinge intrarea înainte să calculeze suma
- **E2 = 1** cere C1 = 1 și C2 = 1
- **E3 = 1** cere C1 = 1 și C2 = 0

| Cauză / efect | R1 | R2 | R3 |
|---|---|---|---|
| C1 | 0 | 1 | 1 |
| C2 | 0 | 1 | 0 |
| E1 = ¬C1 | 1 | 0 | 0 |
| E2 = C1 ∧ C2 | 0 | 1 | 0 |
| E3 = C1 ∧ ¬C2 | 0 | 0 | 1 |
| n | 43 | 9999 | 1899 |
| S | – | 36 | 27 |
| Ieșire | Numarul nu este valid | DA | NU |

Pentru 9999 verificăm al doilea pătrat acceptat, 36. Pentru 1899, suma depășește pragul, dar 25 < 27 < 36, deci nu este pătrat perfect.

## Exercițiul 2 · Acoperirea codului

Să se măsoare separat acoperirea obținută de fiecare set de la exercițiul 1 și să se compare rezultatele.

### Rularea și măsurarea

Rulăm fiecare set funcțional separat pentru a măsura contribuția lui. Fiecare profil scrie propriul fișier de execuție și propriul raport.

```sh
mvn -Pechivalenta verify
mvn -Pfrontiera verify
mvn -Pcauza-efect verify
```

Fiecare profil selectează o singură clasă JUnit. JaCoCo folosește `append=false`, deci datele unei rulări anterioare nu se adaugă la cele curente. Pentru fiecare indicator calculăm procentul ca **100 × numărul de elemente acoperite / numărul total de elemente**, folosind contoarele din `jacoco.xml`.

### Condiții individuale și decizii

Pentru a explica ramurile acoperite, urmărim valoarea fiecărei condiții și rezultatul deciziei din care face parte. În metoda auxiliară, parametrul `n` reprezintă suma S. În tabele, 1 înseamnă adevărat, 0 fals și „–” neevaluat. La operatorul `&&`, dacă prima condiție este falsă, a doua nu se evaluează.

| Metodă | Prima condiție | A doua condiție | Decizie |
|---|---|---|---|
| `calculeaza` | C1 = n ≥ 1000 | C2 = n ≤ 99999 | D1 = C1 ∧ C2 |
| `isPatratPerfect` | C3 = `gasit == 1` | C4 = S ≥ 25 | D2 = C3 ∧ C4 |

Fiecare metodă are 8 ramuri în JaCoCo. Patru corespund celor două condiții din decizia compusă. Celelalte patru corespund continuării sau opririi buclei și celor două rezultate ale testului simplu (`isPatratPerfect(sum)`, respectiv `i * i == n`). Tabelele urmăresc deciziile compuse, unde apar toate diferențele dintre seturi.

### 2a · Clase de echivalență

| n | S | C1 | C2 | D1 | C3 | C4 | D2 |
|---:|---:|---|---|---|---|---|---|
| 1789 | 25 | 1 | 1 | 1 | 1 | 1 | 1 |
| 1233 | 9 | 1 | 1 | 1 | 1 | 0 | 0 |
| 27 | – | 0 | – | 0 | – | – | – |
| 102000 | – | 1 | 0 | 0 | – | – | – |

Cele două intrări valide au sumele 25 și 9. Ambele sunt pătrate perfecte, așa că lipsește rezultatul fals al condiției `gasit == 1`.

### 2b · Valori de frontieră

| n | S | C1 | C2 | D1 | C3 | C4 | D2 |
|---:|---:|---|---|---|---|---|---|
| 999 | – | 0 | – | 0 | – | – | – |
| 1000 | 1 | 1 | 1 | 1 | 1 | 0 | 0 |
| 99999 | 45 | 1 | 1 | 1 | 0 | – | 0 |
| 100000 | – | 1 | 0 | 0 | – | – | – |
| 1699 | 25 | 1 | 1 | 1 | 1 | 1 | 1 |

Intrările 999 și 100000 sunt respinse la verificarea unor limite diferite. Intrările valide cu sumele 1, 45 și 25 acoperă toate ramurile din verificarea proprietății. Toate cele patru condiții iau ambele valori.

### 2c · Graf cauză–efect

| n | S | C1 | C2 | D1 | C3 | C4 | D2 |
|---:|---:|---|---|---|---|---|---|
| 43 | – | 0 | – | 0 | – | – | – |
| 9999 | 36 | 1 | 1 | 1 | 1 | 1 | 1 |
| 1899 | 27 | 1 | 1 | 1 | 0 | – | 0 |

Intrarea invalidă 43 oprește verificarea la limita inferioară. Setul nu testează nici respingerea unei valori peste limita superioară, nici un pătrat perfect sub prag. Lipsesc C2 = 0 și C4 = 0.

### Rezultatele JaCoCo pe metode

O instrucțiune este o operație din codul compilat Java. O linie de sursă este acoperită dacă se execută cel puțin o instrucțiune asociată ei. Pentru ramuri, JaCoCo numără separat căile de execuție parcurse la fiecare bifurcație.

Rapoartele de mai jos indică **elemente acoperite / total**. Numărul de linii și de instrucțiuni acoperite este identic în cele trei rulări. Ultimele trei coloane arată ramurile acoperite separat de seturile de echivalență (1a), de frontieră (1b) și cauză–efect (1c). Semnul „–” indică absența ramurilor.

| Metodă | Linii | Instrucțiuni | 1a | 1b | 1c |
|---|---:|---:|---:|---:|---:|
| `calculeaza` | 10/10 | 44/44 | 8/8 | 8/8 | 7/8 |
| `isPatratPerfect` | 7/7 | 43/43 | 7/8 | 8/8 | 7/8 |
| Constructor implicit | 0/1 | 0/3 | – | – | – |

### Acoperirea ramurilor pe linii de cod

Tabelul cuprinde toate cele șase linii din clasa `PatratPerfect` la care JaCoCo înregistrează ramuri. Pe liniile 6, 7 și 11, `n` reprezintă suma cifrelor. Pe linia 24, `n` este numărul de intrare.

| Linie | Condiție evaluată | 1a | 1b | 1c |
|---:|---|---:|---:|---:|
| 6 | `i * i <= n` | 2/2 | 2/2 | 2/2 |
| 7 | `i * i == n` | 2/2 | 2/2 | 2/2 |
| 11 | `gasit == 1 && n >= 25` | 3/4 | 4/4 | 3/4 |
| 24 | `n >= 1000 && n <= 99999` | 4/4 | 4/4 | 3/4 |
| 27 | `nr > 0` | 2/2 | 2/2 | 2/2 |
| 32 | `isPatratPerfect(sum)` | 2/2 | 2/2 | 2/2 |

### Compararea rezultatelor pentru clasa PatratPerfect

| Set | Linii | Instrucțiuni | Ramuri |
|---|---:|---:|---:|
| Clase de echivalență | 17/18 (94,44%) | 87/90 (96,67%) | 15/16 (93,75%) |
| Valori de frontieră | 17/18 (94,44%) | 87/90 (96,67%) | 16/16 (100%) |
| Graf cauză–efect | 17/18 (94,44%) | 87/90 (96,67%) | 14/16 (87,50%) |

Cele trei seturi execută toate cele 17 linii ale metodelor. Linia neacoperită din raportul clasei aparține constructorului implicit, deoarece metoda testată este statică. Constructorul conține și cele 3 instrucțiuni neexecutate. Dacă luăm doar cele două metode, fiecare set acoperă 17/17 linii și 87/87 instrucțiuni.

În toate cele trei seturi, D1 și D2 iau atât valoarea 0, cât și valoarea 1. Totuși, o decizie cu `&&` poate fi falsă din două motive diferite. Numai setul de frontieră le verifică pe amândouă pentru fiecare decizie și atinge 16/16 ramuri. Concluzia privește reprezentanții aleși la exercițiul 1. Criteriul MC/DC se verifică separat la punctul 4.

## Exercițiul 3 · Graful orientat și complexitatea ciclomatică

Să se construiască graful orientat al programului, să se calculeze complexitatea ciclomatică a grafului derivat și să se identifice un set de circuite liniar independente care acoperă toate arcele.

### 3a · De la program la graf

Numerotăm pașii algoritmului și îi legăm prin săgeți care arată ordinea posibilă de execuție. Fiecare expresie cu `&&` este reprezentată printr-o singură decizie. În codul de mai jos, numerele din comentariile din stânga identifică pașii din graf. Coloana „Linii Java” din tabel indică pozițiile din fișierul sursă, folosite și în rapoartele JaCoCo de la exercițiul 2.

#### Codul Java cu pașii numerotați

```java
           package tss;

           public class PatratPerfect {
/*  1   */     static Boolean isPatratPerfect(Integer n) {
/*  2   */         Integer gasit = 0;
/*  3   */         for (int i = 1; i * i <= n; i++) {
/*  4   */             if (i * i == n) {
/*  5   */                 gasit++;
                       }
/*  6   */         }
/*  7   */         if (gasit == 1 && n >= 25)
/*  8   */             return true;
/*  9   */         else return false;
               }

/*  10  */     public static String calculeaza(Integer n) {
/*  11  */         if (n >= 1000 && n <= 99999) {
/*  12  */             Integer nr = n, sum = 0;
/*  13  */             int c;
/*  14  */             while (nr > 0) {
/*  15  */                 c = nr % 10;
/*  16  */                 nr = nr / 10;
/*  17  */                 sum = sum + c;
                       }
/*  18  */             if (isPatratPerfect(sum))
/*  19  */                 return "DA";
/*  20  */             else return "NU";
                   } else {
/*  21  */             return "Numarul nu este valid";
                   }
/*  22  */     }
           }
```

În bucla `for`, inițializăm `i = 1` o singură dată. La pasul **3** verificăm condiția `i * i <= n`. Pasul **6** marchează acolada care închide corpul buclei. La sfârșitul fiecărei iterații se execută `i++` din antetul buclei, apoi revenim la pasul **3**.

#### Corespondența dintre cod și graf

| Pași | Linii Java | Operații în ordinea numerotării |
|---|---|---|
| 10–13 | 23–26 | Intrare, verificarea intervalului, inițializarea lui `nr` și `sum`, declararea lui `c`. |
| 14–17 | 27–30 | Testăm `nr > 0`, extragem ultima cifră, o eliminăm din număr și o adunăm la sumă. |
| 18 | 32 | Apelăm `isPatratPerfect(sum)`. |
| 1–3 | 4–6 | Intrare în metoda auxiliară, inițializarea lui `gasit` și a lui `i`, testul i² ≤ S. |
| 4–6 | 7, 8, 10 | Testăm i² = S, incrementăm `gasit` dacă există egalitate și ajungem la sfârșitul corpului buclei. |
| 7–9 | 11–13 | Testăm `gasit == 1 && n >= 25`, unde n este suma S. Întoarcem `true` (8) sau `false` (9). |
| 18–20 | 32–34 | Testăm rezultatul apelului și întoarcem DA (19) sau NU (20). |
| 21–22 | 36, 38 | Mesaj pentru intrare invalidă (21) și ieșire comună (22). |

#### Graful orientat

![Graful numerotat pe două coloane](docs/graf-laborator.png)

Pornim la 10. Pasul **18** reprezintă instrucțiunea `if (isPatratPerfect(sum))` de la linia 32. Citim aceeași etichetă în două momente.

- **La apel**, din 14 coborâm la 18 în stânga și continuăm de la 18 sus în dreapta spre 1.
- **La întoarcere**, urmăm 8 → 18 → 19 pentru `true` sau 9 → 18 → 20 pentru `false`.

### 3b · Graful derivat și complexitatea ciclomatică

Desenul de la 3a arată pașii individuali. Pentru calcul folosim graful de flux G cu pașii grupați. Simpla repetare a etichetei 18 nu stabilește complexitatea. Contează cum reprezentăm apelul și întoarcerea.

- Începem la 11, prima decizie după intrarea 10. Grupăm pașii consecutivi 12–13, 15–17 și 1–2.
- La apel, traseul 14 → 18 → 1–2 devine arcul 14 → 1–2.
- La întoarcere, decizia de la 7 determină deja răspunsul. Grupăm 8 → 18 → 19 în blocul **DA (8, 19)** și 9 → 18 → 20 în blocul **NU (9, 20)**. Astfel, în G nu numărăm încă o bifurcație la 18.

| Nod în G | Succesorii în G |
|---|---|
| 11 | 12–13, 21 |
| 12–13 | 14 |
| 14 | 15–17, 1–2 |
| 15–17 | 14 |
| 1–2 | 3 |
| 3 | 4, 7 |
| 4 | 5, 6 |
| 5 | 6 |
| 6 | 3 |
| 7 | DA, NU |
| DA | 22 |
| NU | 22 |
| 21 | 22 |
| 22 | – |

Numărăm rândurile și succesorii din tabel. Graful G are **14 noduri** și **18 arce**. Cele 5 noduri de decizie au câte două arce de ieșire, 8 noduri au câte unul, iar nodul 22 nu are niciunul. Obținem 5 × 2 + 8 = 18.

Adăugăm arcul fictiv **22 → 11** doar pentru calcul, în afara desenului. Acesta închide drumurile de la intrare la ieșire. Graful derivat G′ are **19 arce**, **14 noduri** și este **tare conex**. Din orice nod putem ajunge la ieșirea 22, reveni la 11 prin arcul fictiv și continua spre orice alt nod.

**Complexitatea ciclomatică V(G)** este numărul maxim de circuite liniar independente în G′. În graful deschis G notăm cu n numărul de noduri și cu e numărul de arce. Avem **n = 14** și **e = 18**.

| Calcul | Rezultat |
|---|---|
| Rangul ciclomatic al grafului închis G′ | 19 − 14 + 1 = **6** |
| Formula McCabe aplicată grafului de flux G | V(G) = e − n + 2 = 18 − 14 + 2 = **6** |
| Verificare prin deciziile binare 11, 14, 3, 4 și 7 | V(G) = număr de decizii binare + 1 = 5 + 1 = **6** |

### 3c · Circuite liniar independente

Un set de circuite este liniar independent dacă niciun vector de arce al unui circuit nu se poate scrie ca o combinație liniară a celorlalți. Căutăm **V(G) = 6** astfel de circuite.

Parantezele delimitează pașii grupați într-un singur nod. Blocul (8, 19) produce DA, iar (9, 20) produce NU.

| Circuit | Succesiunea nodurilor | Arc prezent numai în acest circuit |
|---|---|---|
| c1 | 11 → 21 → 22 → 11 | 11 → 21 |
| c2 | 14 → (15–17) → 14 | 14 → (15–17) |
| c3 | 3 → 4 → 6 → 3 | 4 → 6 |
| c4 | 3 → 4 → 5 → 6 → 3 | 4 → 5 |
| c5 | 11 → (12–13) → 14 → (1–2) → 3 → 7 → (8, 19) → 22 → 11 | 7 → (8, 19) |
| c6 | 11 → (12–13) → 14 → (1–2) → 3 → 7 → (9, 20) → 22 → 11 | 7 → (9, 20) |

**Independență.** Reprezentăm fiecare circuit printr-un vector cu 19 poziții, câte una pentru fiecare arc. Scriem 1 dacă arcul apare și 0 în caz contrar. Pe cele șase poziții din ultima coloană, vectorii formează matricea identitate. Prin urmare sunt liniar independenți. Numărul lor este egal cu rangul ciclomatic, deci formează o bază.

**Acoperire.** c1, c5 și c6 acoperă împreună 12 arce distincte, inclusiv arcul fictiv. c2 adaugă 2, c3 adaugă 3, iar c4 adaugă 2. În total acoperim **12 + 2 + 3 + 2 = 19 din 19 arce**.

**Legătura cu execuția.** c5 și c6 omit iterațiile buclelor. Pentru o intrare validă ambele bucle se execută cel puțin o dată. De exemplu, pentru `1789` avem S = 25. Urmărim traseul c5 și inserăm c2 de patru ori la nodul 14, apoi c3 de patru ori și c4 o dată la nodul 3. Programul întoarce `DA` și se oprește la 22. Arcul 22 → 11 servește exclusiv calculului pe graf.

## Exercițiul 4 · Acoperirea MC/DC

Să se găsească un set de teste care satisface criteriul *Modified Condition/Decision Coverage* (MC/DC) pentru programul reprezentat la exercițiul 3.

Fiecare decizie și fiecare condiție individuală trebuie să ia ambele valori de adevăr. Pentru a demonstra influența independentă a unei condiții, alegem două teste în care se schimbă atât valoarea ei, cât și rezultatul deciziei, iar celelalte condiții ale aceleiași decizii își păstrează valoarea logică.

Păstrăm notația C1–C4 și D1–D2 de la exercițiul 2. În tabele, `true` înseamnă adevărat și `false` înseamnă fals. Asteriscul marchează valoarea dedusă din date pentru al doilea operand al lui `&&`. Java omite evaluarea lui când primul operand este fals.

### 4a · Verificarea intervalului la nodul 11

**Instrucțiunea analizată** este `if (n >= 1000 && n <= 99999)`.

Condițiile individuale sunt C1 = `n >= 1000` și C2 = `n <= 99999`. Decizia D1 = C1 ∧ C2 stabilește dacă se calculează suma cifrelor.

Combinația (false, false) este imposibilă. Un număr nu poate fi simultan sub 1000 și peste 99999. Celelalte trei combinații dau următoarele cazuri MC/DC.

| Test | n | C1 | C2 | D1 |
|---|---:|---:|---:|---:|
| T3 | 1699 | true | true | true |
| T2 | 100000 | true | false | false |
| T1 | 999 | false | true\* | false |

- **C1, perechea T3–T1.** Ambele numere sunt cel mult 99999. Numai 999 este sub 1000, deci D1 trece de la true la false.
- **C2, perechea T3–T2.** Ambele numere sunt cel puțin 1000. Numai 100000 depășește 99999, deci D1 trece de la true la false.

### 4b · Verificarea sumei la nodul 7

**Instrucțiunea analizată** este `if (gasit == 1 && n >= 25)`.

În `isPatratPerfect`, parametrul `n` este suma S. Condițiile sunt C3 = `gasit == 1` (S este pătrat perfect) și C4 = `n >= 25` (S ≥ 25). Decizia D2 = C3 ∧ C4 stabilește rezultatul metodei auxiliare. T1 și T2 nu ajung la acest nod.

#### Criterii de acoperire pentru D2

1. **Instrucțiuni.** Executăm ambele instrucțiuni de întoarcere. T3 ajunge la `return true`, iar T4 la `return false`.
2. **Decizie.** Cerem ca D2 să ia ambele valori. T3 și T4 sunt suficiente, deși în ambele C3 este adevărată.
3. **Condiții.** Fiecare condiție trebuie evaluată atât ca adevărată, cât și ca falsă. Pentru C3 folosim T3 și T5. Pentru C4 folosim T3 și T4.
4. **Decizie și condiții.** Verificăm împreună ambele valori ale lui D2 și ale fiecărei condiții. T3, T4 și T5 îndeplinesc aceste cerințe.
5. **Condiții multiple.** Enumerăm toate combinațiile logice posibile. Pentru D2 există patru. Tabelul arată și ce operand omite Java.

| D2 | C3 | C4 | Intrare | S |
|---|---|---|---:|---:|
| true | true | true | 1699 | 25 |
| false | true | false | 1000 | 1 |
| false | false | true\* | 1899 | 27 |
| false | false | false\* | 1001 | 2 |

**6. Acoperire modificată a condițiilor și deciziei (MC/DC).** Pornim de la (true, true). Schimbăm pe rând câte o condiție și verificăm că D2 devine falsă. Din (false, false), schimbarea unei singure condiții lasă D2 falsă. De aceea, 1001 ilustrează a patra combinație și rămâne în afara setului MC/DC.

| Test | n inițial | S | C3 | C4 | D2 |
|---|---:|---:|---:|---:|---:|
| T3 | 1699 | 25 | true | true | true |
| T4 | 1000 | 1 | true | false | false |
| T5 | 1899 | 27 | false | true\* | false |

- **C3, perechea T3–T5.** Ambele sume sunt cel puțin 25. Suma 25 este 5², iar 27 este între 5² și 6². D2 trece de la true la false.
- **C4, perechea T3–T4.** Ambele sume sunt pătrate perfecte (5² și 1²). Numai 1 este sub prag. D2 trece de la true la false.

### 4c · Deciziile cu o singură condiție

Pentru fiecare dintre cele patru decizii simple din cod, condiția determină singură rezultatul. Verificăm și rezultatul apelului de la 18, reprezentat în graful grupat prin blocurile DA și NU. În bucle, cele două valori pot apărea în aceeași execuție.

| Nod și condiție | Exemplu pentru adevărat | Exemplu pentru fals |
|---|---|---|
| 14 · `nr > 0` | T3, la început, nr = 1699 | T3, după patru iterații, nr = 0 |
| 3 · i² ≤ S | T3, i = 5, 25 ≤ 25 | T3, i = 6, 36 > 25 |
| 4 · i² = S | T3, i = 5 | T3, i = 1 |
| 18 · rezultatul apelului | T3, `true` | T4, `false` |

### 4d · Setul final de teste JUnit

| Test | Intrare | Ieșire așteptată |
|---|---:|---|
| T1 | 999 | Numarul nu este valid |
| T2 | 100000 | Numarul nu este valid |
| T3 | 1699 | DA |
| T4 | 1000 | NU |
| T5 | 1899 | NU |

**Cinci intrări sunt suficiente și necesare.** D1 cere două intrări invalide distincte, una de fiecare parte a intervalului. D2 cere trei combinații distincte și se evaluează o singură dată pentru fiecare intrare validă. T3 servește drept caz adevărat pentru ambele decizii. Setul acoperă și intrarea și ieșirea din ambele metode.

Am rulat separat clasa `McdcTest` cu `mvn -Pmcdc verify`. Cele 5 teste au trecut, iar JaCoCo a raportat 16/16 ramuri acoperite. Demonstrația MC/DC se bazează pe perechile de independență și pe verificarea deciziilor simple.

## Exercițiul 5 · Mutant echivalent de ordinul 1

Să se scrie un mutant de ordinul 1 al programului și să se demonstreze că este echivalent cu originalul.

### 5a · Mutația

La nodul 14 din graf, în metoda `calculeaza`, înlocuim o singură apariție a operatorului `>` cu `!=`. Prin urmare, mutantul M1 este de ordinul 1. [Fișierul de modificare pentru M1](mutanti/01-echivalent.patch) păstrează mutația separat de sursa originală.

```diff
- while (nr > 0) {
+ while (nr != 0) {
```

### 5b · Demonstrația echivalenței

| Valoarea lui nr | Originalul, nr > 0 | M1, nr ≠ 0 | Se poate ajunge aici? |
|---|---|---|---|
| Pozitivă | adevărat | adevărat | Da, cât timp mai sunt cifre |
| Zero | fals | fals | Da, după eliminarea ultimei cifre |
| Negativă | fals | adevărat | Nu |

Pentru o intrare invalidă, inclusiv una negativă, ambele versiuni întorc `Numarul nu este valid` înainte de a ajunge la buclă.

Pentru o intrare validă, inițial `nr = n ≥ 1000`. La fiecare iterație, împărțirea întreagă `nr / 10` micșorează valoarea pozitivă și produce un rezultat nenegativ. Astfel **nr ≥ 0 la fiecare evaluare a condiției**. Cele două versiuni extrag aceleași cifre și se opresc când nr ajunge la zero. Suma și rezultatul final sunt identice.

De exemplu, pentru 1789, valorile succesive ale lui nr sunt 1789 → 178 → 17 → 1 → 0. În ambele versiuni obținem 9 + 8 + 7 + 1 = 25 și răspunsul `DA`.

**Niciun test din domeniul specificat nu poate ucide M1** prin compararea ieșirilor, deoarece singurul caz în care condițiile diferă este imposibil la nodul 14.

### 5c · Verificarea prin execuție

Am aplicat modificarea pe o copie temporară și am compilat separat originalul și mutantul. Pentru fiecare intrare am comparat ambele rezultate cu specificația, calculând independent suma din reprezentarea zecimală și verificând dacă este 25 sau 36.

| Intrări verificate | Număr | Diferențe |
|---|---:|---:|
| Toate numerele de la 1000 la 99999 inclusiv | 99.000 | 0 |
| `Integer.MIN_VALUE`, −1, 0, 999, 100000, `Integer.MAX_VALUE` | 6 | 0 |

Verificarea este exhaustivă pe intervalul valid. Pentru toate celelalte intrări întregi, echivalența rezultă din verificarea intervalului, care precedă bucla.

## Exercițiul 6 · Doi mutanți neechivalenți

Să se aleagă un test de la exercițiul 1 sau 4 și să se construiască doi mutanți neechivalenți. Același test trebuie să îl ucidă pe primul și să îl lase în viață pe al doilea.

### 6a · Testul ales

Folosim primul caz din [ClaseEchivalentaTest](src/test/java/tss/ClaseEchivalentaTest.java), de la exercițiul 1a. Pentru `n = 1789`, suma este 1 + 7 + 8 + 9 = 25 = 5². Rezultatul așteptat este `DA`. Un test ucide mutantul dacă trece pe original și eșuează pe mutant.

### 6b · M2 este ucis de testul ales

La nodul 7, în `isPatratPerfect`, parametrul `n` reprezintă **suma cifrelor**. [M2](mutanti/02-ucis-la-1789.patch) schimbă un singur operator.

```diff
- if (gasit == 1 && n >= 25)
+ if (gasit == 1 && n > 25)
```

Pentru 1789, `gasit == 1` este adevărat. În original, 25 ≥ 25 este adevărat. În M2, 25 > 25 este fals. M2 întoarce `NU`, deci testul îl ucide și demonstrează că este neechivalent.

### 6c · M3 supraviețuiește testului ales

La nodul 11, în `calculeaza`, parametrul `n` reprezintă **numărul de intrare**. [M3](mutanti/03-supravietuitor-la-1789.patch) schimbă un singur operator.

```diff
- if (n >= 1000 && n <= 99999) {
+ if (n >= 1000 && n < 99999) {
```

Pentru 1789, ambele variante acceptă numărul și întorc `DA`. Pentru a demonstra neechivalența lui M3, alegem suplimentar `99999` din [ValoriFrontieraTest](src/test/java/tss/ValoriFrontieraTest.java), exercițiul 1b. Originalul acceptă numărul și întoarce `NU`, deoarece 45 nu este pătrat perfect. M3 respinge numărul înainte să calculeze suma.

### 6d · Verificare cu JUnit

| Intrare | Original | M2 | M3 |
|---:|---|---|---|
| 1789 · test ales | DA | NU · ucis | DA · supraviețuiește |
| 99999 · test suplimentar | NU | NU · supraviețuiește | Numarul nu este valid · ucis |

Pentru reproducere, copiem `pom.xml` și directorul `src` în trei directoare de lucru separate. Păstrăm prima copie intactă. În celelalte două aplicăm cu `git apply` câte un singur patch, M2 sau M3. Rulăm în fiecare director aceeași comandă.

```sh
mvn "-Dtest=ClaseEchivalentaTest,ValoriFrontieraTest" "-Djacoco.skip=true" test
```

Cele două clase conțin 9 cazuri. Pe original trec toate. Pe M2 eșuează 1789 și 1699, ambele cu suma 25. Pe M3 eșuează doar 99999. Eșecurile de aserțiune pe copiile modificate sunt așteptate. Verdictul cerut la exercițiul 6 se stabilește numai pe rândul pentru **1789**.

## Exercițiul 7 · Testarea prin mutații cu PIT și Major

Să se genereze automat mutanți cu două instrumente, să se calculeze scorurile pentru testele de la exercițiile 1 și 4 și să se explice diferențele dintre rezultate.

Pornim în ambele cazuri de la clasa originală. Păstrăm testele și rezultatele așteptate. Comparăm cele 12 cazuri de la exercițiul 1 cu cele 5 cazuri MC/DC de la exercițiul 4. Analizăm și fiecare set funcțional separat.

### Rapoartele exercițiului 7

- [Raport PIT](docs/mutatii/pit.md) cu scorurile și rezultatele pentru fiecare dintre cei 24 de mutanți.
- [Raport Major](docs/mutatii/major.md) cu scorurile brute și ajustate și rezultatele pentru fiecare dintre cei 52 de mutanți.
- [Arhiva rapoartelor originale](docs/mutatii/rapoarte.zip) cu paginile HTML și fișierele XML pentru cele cinci profiluri PIT, matricea CSV și jurnalul Major.

Primele două documente se citesc direct pe GitHub. Pentru varianta interactivă PIT, descarcă arhiva cu **Download raw file**, extrage tot conținutul și deschide `PIT/functionala/index.html` sau `PIT/mcdc/index.html`. Fișierele Major sunt în folderul `Major` din arhivă. Documentele reflectă rulările descrise mai jos și nu se actualizează automat.

### 7a · PIT

PIT 1.18.2 generează mutanți pentru clasa `tss.PatratPerfect`. Comanda dezactivează JaCoCo pe durata mutațiilor pentru a păstra măsurătorile de acoperire ale programului original.

```sh
mvn -Pechivalenta "-Djacoco.skip=true" test-compile org.pitest:pitest-maven:mutationCoverage
mvn -Pfrontiera "-Djacoco.skip=true" test-compile org.pitest:pitest-maven:mutationCoverage
mvn -Pcauza-efect "-Djacoco.skip=true" test-compile org.pitest:pitest-maven:mutationCoverage
mvn -Pfunctionala "-Djacoco.skip=true" test-compile org.pitest:pitest-maven:mutationCoverage
mvn -Pmcdc "-Djacoco.skip=true" test-compile org.pitest:pitest-maven:mutationCoverage
```

Rapoartele HTML și XML se găsesc în `target/pit-reports/<profil>/`.

| Set | Generați | Uciși prin teste | Timp depășit | Supraviețuitori | Scor PIT |
|---|---:|---:|---:|---:|---:|
| Clase de echivalență | 24 | 21 | 1 | 2 | 22/24 (91,67%) |
| Valori de frontieră | 24 | 23 | 1 | 0 | 24/24 (100%) |
| Graf cauză–efect | 24 | 20 | 1 | 3 | 21/24 (87,50%) |
| Testarea funcțională cumulată | 24 | 23 | 1 | 0 | 24/24 (100%) |
| MC/DC | 24 | 22 | 1 | 1 | 23/24 (95,83%) |

Scorul raportat de PIT include mutantul cu timp depășit. Mutantul înlocuiește `nr > 0` cu `nr >= 0`, astfel că împărțirea repetată a lui zero la 10 nu mai poate opri bucla. Frontierele 1000 și 99999 detectează mutațiile care scot capetele din interval, iar cazul 1699 detectează înlocuirea lui `>= 25` cu `> 25`.

### 7b · Major

Folosim Major 3.0.1 cu configurația `all.mml.bin`, JDK 11 și JUnit 5. [Scriptul PowerShell](tools/ruleaza-major.ps1) compilează sursa cu pluginul Major. [Programul de rulare](tools/RuleazaMajor.java) activează fiecare mutant într-un proces separat și înregistrează rezultatul fiecărui set. [Instrucțiuni de reproducere](mutanti/README.md#punctul-7-rularea-major).

### 7c · Calculul scorurilor

Scorul brut este numărul mutanților detectați împărțit la numărul mutanților generați. Numărul detectat include mutanții care provoacă un eșec și mutanții care depășesc limita de timp. PIT a avut un timeout per set, iar Major a avut șapte per set. Setul funcțional reunit detectează un mutant dacă îl detectează cel puțin unul dintre seturile de la punctul 1.

| Set | PIT 1.18.2 | Major 3.0.1 brut | Major fără cei 5 echivalenți |
|---|---:|---:|---:|
| Clase de echivalență | 22/24 (91,67%) | 39/52 (75,00%) | 39/47 (82,98%) |
| Valori de frontieră | 24/24 (100,00%) | 45/52 (86,54%) | 45/47 (95,74%) |
| Graf cauză–efect | 21/24 (87,50%) | 39/52 (75,00%) | 39/47 (82,98%) |
| Punctul 1 reunit | 24/24 (100,00%) | 46/52 (88,46%) | 46/47 (97,87%) |
| Punctul 4 MC/DC | 23/24 (95,83%) | 44/52 (84,62%) | 44/47 (93,62%) |

### 7d · Influența operatorilor și a testelor

PIT a generat 24 de mutanți asupra bytecode-ului, inclusiv deplasarea granițelor condițiilor, negarea condițiilor, înlocuirea operațiilor aritmetice și înlocuirea valorilor de retur. Major a generat 52 de mutanți asupra sursei prin înlocuirea operatorilor aritmetici (AOR, 20), logici (COR, 10) și relaționali (ROR, 19), precum și ștergerea unor instrucțiuni (STD, 3). De exemplu, mutantul Major 18 (ROR) înlocuiește `n >= 25` cu `n == 25`. Din seturile rulate, numai cel derivat din graful cauză–efect îl detectează prin `9999`, a cărui sumă este 36. Acest mutant nu apare în configurația PIT rulată. [Documentația Major](https://mutation-testing.org/docs.html)

Cinci mutanți Major care au supraviețuit tuturor seturilor sunt echivalenți față de metoda testată:

| ID | Modificare | Motiv |
|---:|---|---|
| 2 | Limita buclei folosește `i + i <= n` | Pentru sume de cel puțin 25, bucla include în continuare toate rădăcinile posibile. Sumele sub 25 dau `"NU"` în ambele variante. |
| 12 | `i * i == n` devine `i * i >= n` | Corpul buclei se execută numai când `i * i <= n`, deci noua condiție este adevărată exact la egalitate. |
| 16 | `gasit == 1` devine `gasit >= 1` | Între valorile pozitive ale lui `i` există cel mult o rădăcină care satisface egalitatea. |
| 31 | Conjuncția dintre limite devine egalitate booleană | Cele două comparații nu pot fi simultan false. Egalitatea lor este deci adevărată exact când ambele sunt adevărate. |
| 35 | `nr > 0` devine `nr != 0` | `nr` începe pozitiv și rămâne nenegativ după împărțirile întregi succesive. |

Mutantul Major 21 rămâne neechivalent după rularea setului funcțional reunit și a MC/DC. El înlocuiește conjuncția din `isPatratPerfect` cu o egalitate booleană. Pentru `1001`, suma este 2, deci ambele condiții sunt false. Egalitatea devine adevărată și mutantul întoarce `"DA"`, în timp ce rezultatul specificat este `"NU"`.

**Legătura cu exercițiile 5 și 6.** În jurnalul Major, M1 are ID 35, M2 are ID 19, iar M3 are ID 28. PIT generează și el modificarea limitei superioare din M3. Setul MC/DC nu conține 99999 și lasă mutantul în viață în ambele instrumente. Acoperirea tuturor ramurilor la exercițiul 4 nu garantează detectarea unei erori la limita intervalului.

**Calcul pentru cele două seturi cerute.** La PIT obținem (23 + 1)/24 pentru exercițiul 1 și (22 + 1)/24 pentru exercițiul 4. La Major obținem (39 + 7)/52 și (37 + 7)/52. Al doilea termen din fiecare sumă numără depășirile de timp, separat de eșecurile JUnit. După excluderea celor cinci echivalenți demonstrați la Major, numitorul devine 52 − 5 = 47. Procentele se calculează înmulțind fiecare raport cu 100.

**Concluzie.** Exercițiul 1 detectează un mutant în plus la PIT și doi în plus la Major față de MC/DC. Diferența vine din 99999 și, pentru Major, din 9999. Scorurile celor două instrumente se raportează la populații diferite de mutanți. Intrarea 1001 rămâne un exemplu suplimentar, în afara seturilor măsurate.

[Rezultate PIT pe mutant](docs/pit.csv) · [Matrice Major](docs/major.csv) · [Modificări generate de Major](docs/major.txt)

## Rulare

Folosește JDK 17 sau ulterior și Maven 3.9. Comenzile se rulează din directorul `proiect-java`. Prima rulare poate descărca dependențele din Maven Central.

```sh
mvn verify
```

Comanda compilează proiectul și rulează cele 17 cazuri JUnit, dintre care 12 pentru testarea funcțională și 5 pentru MC/DC. Profilurile Maven permit selectarea testelor:

| Profil | Clasă sau grup | Cazuri |
|---|---|---:|
| `echivalenta` | `ClaseEchivalentaTest` | 4 |
| `frontiera` | `ValoriFrontieraTest` | 5 |
| `cauza-efect` | `CauzaEfectTest` | 3 |
| `functionala` | Toate cele trei clase de la punctul 1 | 12 |
| `mcdc` | `McdcTest` | 5 |

## Utilizarea instrumentelor AI

| Instrument și scop | Solicitare și rezultat | Verificare |
|---|---|---|
| ChatGPT, pentru specificație și testare funcțională | Formularea unei probleme cu două metode. La solicitările utilizatoarei, soluția a fost adaptată la suma cifrelor, pragul 25 și mesajul de eroare din ultimul `else`. | Rularea celor trei seturi JUnit separat și verificarea valorilor așteptate. |
| ChatGPT, pentru proiect și documentație | Separarea documentației Word de codul Java și completarea proiectului cu testele structurale, configurarea acoperirii și testarea de mutație. | Rulare Maven cu 17 cazuri și verificarea rapoartelor JaCoCo și PIT. |

### Lucrul în proiect cu ChatGPT / Codex

Tabelul consemnează solicitările și verificările efectuate de asistent în această etapă. Ultima coloană propune verificări pentru echipă. Stadiul lor este **neconfirmat**. Consemnăm rezultatele personale în fișa de mai jos.

| Scop și solicitare | Rezultat și verificare efectuată de asistent | Verificare propusă pentru echipă |
|---|---|---|
| Evaluarea temei pentru doi membri și adaptarea exercițiului 1 | Specificație, tabele și graf cauză–efect. Cele 12 cazuri funcționale existente au trecut în JUnit. | Diana și Mirela · compară cele 12 rezultate cu sumele calculate manual și cu regulile din tabelul de decizie. |
| Ex. 2 · Compararea acoperirii pentru cele trei seturi | Rulări separate și verificarea contoarelor JaCoCo din rapoartele XML. | Diana și Mirela · rulează cele trei profiluri separat și compară ramurile acoperite cu 15/16, 16/16 și 14/16. |
| Ex. 3 · Desenarea grafului și revenirea la eticheta unică 18, la cererea utilizatoarei | Desen SVG și PNG, calcul și șase circuite în graful grupat. Verificare prin cod a acoperirii arcelor și a unui arc nou pentru fiecare circuit. | Diana și Mirela · urmărește pasul 18, renumără nodurile și arcele din graful grupat și verifică baza de șase circuite. |
| Ex. 4 · Demonstrarea MC/DC | Perechi de independență și etichete T1–T5. Rulare JUnit separată și verificarea ramurilor în JaCoCo. | Diana și Mirela · rulează cele cinci teste și verifică separat cele patru perechi de independență din tabele. |
| Ex. 5 · Construirea unui mutant echivalent de ordinul 1 | Schimbarea unui operator, demonstrație și comparație pe 99.006 intrări. | Diana și Mirela · verifică de ce nr rămâne nenegativ și de ce M1 păstrează rezultatul. |
| Ex. 6 · Alegerea și verificarea a doi mutanți pentru același test | Testul 1789 și contraexemplul 99999. Verificare în rapoartele JUnit pentru original și copiile modificate. | Diana și Mirela · compară originalul, M2 și M3 pentru 1789 și 99999. |
| Ex. 7 · Calcularea și explicarea scorurilor PIT și Major | Adaptarea scriptului Major pentru arhive locale, rularea instrumentelor și verificarea scorurilor din rapoartele pe mutant. | Diana și Mirela · recalculează scorurile din rapoartele PIT și Major și verifică tratamentul depășirilor de timp și al celor cinci echivalenți. |
| Compararea rezolvării cu notițele de laborator și verificarea cerințelor de predare | Explicarea diferenței dintre cele două grafuri și pregătirea declarației de contribuție. | Diana și Mirela · confruntă documentația cu enunțul și confirmă repartizarea și procentele. |

### Fișa de validare a rezultatelor AI · schiță

Pentru fiecare utilizare din cele două tabele, inclusiv cele anterioare, completăm câte o înregistrare după verificare. La fiecare exercițiu precizăm ce a verificat fiecare. Dacă am păstrat o soluție integral, scriem „fără modificări”.

> Pentru [exercițiul sau solicitarea], eu, [nume], am verificat [rezultatul AI] prin [calcul, rulare sau comparație]. Am obținut [rezultatul observat], pe care l-am comparat cu [specificația, tabelul sau raportul]. Am păstrat sau modificat [detalii]. Concluzia mea este [validat / de corectat, cu motiv].

## Declarația de contribuție

Noi, **Ojoc Diana-Cristiana** și **Ruka Mirela**, declarăm că am lucrat împreună la fiecare dintre cele șapte exerciții ale proiectului.

| Membră | Exerciții realizate în comun | Contribuție propusă la întregul proiect |
|---|---|---:|
| Ojoc Diana-Cristiana | 1, 2, 3, 4, 5, 6 și 7 | 50% |
| Ruka Mirela | 1, 2, 3, 4, 5, 6 și 7 | 50% |

Procentele însumează 100% și rămân de confirmat de ambele membre înainte de predare.
