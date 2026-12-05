# JaCoCo · Clase de echivalență

Date din `jacoco.xml` pentru `mvn -Pechivalenta verify`. Valorile indică elementele acoperite din total. Semnul „–” indică absența ramurilor.

| Metodă | Instrucțiuni | Linii | Ramuri |
|---|---:|---:|---:|
| Constructor implicit | 0/3 | 0/1 | – |
| isPatratPerfect | 43/43 | 7/7 | 7/8 |
| calculeaza | 44/44 | 10/10 | 8/8 |
| Total clasă | 87/90 | 17/18 | 15/16 |

## Acoperire pe linie

| Linie | Cod Java | Instrucțiuni | Ramuri |
|---:|---|---:|---:|
| 3 | `public class PatratPerfect {` | 0/3 | – |
| 5 | `Integer gasit = 0;` | 3/3 | – |
| 6 | `for (int i = 1; i * i <= n; i++) {` | 10/10 | 2/2 |
| 7 | `if (i * i == n) {` | 6/6 | 2/2 |
| 8 | `gasit++;` | 10/10 | – |
| 11 | `if (gasit == 1 && n >= 25)` | 8/8 | 3/4 |
| 12 | `return true;` | 3/3 | – |
| 13 | `else return false;` | 3/3 | – |
| 24 | `if (n >= 1000 && n <= 99999) {` | 8/8 | 4/4 |
| 25 | `Integer nr = n, sum = 0;` | 5/5 | – |
| 27 | `while (nr > 0) {` | 3/3 | 2/2 |
| 28 | `c = nr % 10;` | 5/5 | – |
| 29 | `nr = nr / 10;` | 6/6 | – |
| 30 | `sum = sum + c;` | 7/7 | – |
| 32 | `if (isPatratPerfect(sum))` | 4/4 | 2/2 |
| 33 | `return "DA";` | 2/2 | – |
| 34 | `else return "NU";` | 2/2 | – |
| 36 | `return "Numarul nu este valid";` | 2/2 | – |

## Raport HTML interactiv

Deschide [arhiva celor patru rapoarte](rapoarte.zip), apasă **Download raw file**, extrage tot conținutul și deschide `echivalenta/index.html` în browser.
