# Exercițiul 7 · Major 3.0.1

Major a generat 52 de mutanți. Pentru exercițiul 1 reunit, un mutant este detectat dacă îl detectează cel puțin una dintre suitele 1a–1c. Scorul ajustat exclude din numitor cei cinci echivalenți demonstrați în proiect (ID 2, 12, 16, 31 și 35). [Matrice CSV](../major.csv) · [Jurnal](../major.txt).

## Scoruri de mutație

Scorul brut este procentul mutanților detectați din totalul generat. Numărăm ca detectări atât eșecurile testelor (U), cât și depășirile limitei de timp (T). S indică un mutant care a supraviețuit.

| Set | U | T | S | Scor brut | Fără echivalenți |
|---|---:|---:|---:|---:|---:|
| 1a · Echivalență | 32 | 7 | 13 | 39/52 (75,00%) | 39/47 (82,98%) |
| 1b · Frontieră | 38 | 7 | 7 | 45/52 (86,54%) | 45/47 (95,74%) |
| 1c · Cauză–efect | 32 | 7 | 13 | 39/52 (75,00%) | 39/47 (82,98%) |
| 1 · Reunit | 39 | 7 | 6 | 46/52 (88,46%) | 46/47 (97,87%) |
| 4 · MC/DC | 37 | 7 | 8 | 44/52 (84,62%) | 44/47 (93,62%) |

## Rezultate pe mutant

| ID | Linie | Operator | Modificare | 1a | 1b | 1c | 1 reunit | 4 |
|---|---|---|---|---|---|---|---|---|
| 1 | 6 | AOR | `i * i` → `i % i` | T | T | T | T | T |
| 2 | 6 | AOR | `i * i` → `i + i` | S | S | S | S | S |
| 3 | 6 | AOR | `i * i` → `i - i` | T | T | T | T | T |
| 4 | 6 | AOR | `i * i` → `i / i` | T | T | T | T | T |
| 5 | 6 | ROR | `i * i <= n` → `i * i < n` | U | U | U | U | U |
| 6 | 6 | ROR | `i * i <= n` → `i * i == n` | U | U | U | U | U |
| 7 | 7 | AOR | `i * i` → `i % i` | U | U | U | U | U |
| 8 | 7 | AOR | `i * i` → `i + i` | U | U | U | U | U |
| 9 | 7 | AOR | `i * i` → `i - i` | U | U | U | U | U |
| 10 | 7 | AOR | `i * i` → `i / i` | U | U | U | U | U |
| 11 | 7 | ROR | `i * i == n` → `i * i <= n` | U | U | U | U | U |
| 12 | 7 | ROR | `i * i == n` → `i * i >= n` | S | S | S | S | S |
| 13 | 7 | ROR | `i * i == n` → `false` | U | U | U | U | U |
| 14 | 8 | STD | `gasit++;` → `<NO-OP>` | U | U | U | U | U |
| 15 | 11 | ROR | `gasit == 1` → `gasit <= 1` | S | U | U | U | U |
| 16 | 11 | ROR | `gasit == 1` → `gasit >= 1` | S | S | S | S | S |
| 17 | 11 | ROR | `gasit == 1` → `false` | U | U | U | U | U |
| 18 | 11 | ROR | `n >= 25` → `n == 25` | S | S | U | U | S |
| 19 | 11 | ROR | `n >= 25` → `n > 25` | U | U | S | U | U |
| 20 | 11 | ROR | `n >= 25` → `true` | U | U | S | U | U |
| 21 | 11 | COR | `gasit == 1 && n >= 25` → `gasit == 1 == n >= 25` | S | S | S | S | S |
| 22 | 11 | COR | `gasit == 1 && n >= 25` → `false` | U | U | U | U | U |
| 23 | 11 | COR | `gasit == 1 && n >= 25` → `gasit == 1` | U | U | S | U | U |
| 24 | 11 | COR | `gasit == 1 && n >= 25` → `n >= 25` | S | U | U | U | U |
| 25 | 24 | ROR | `n >= 1000` → `n == 1000` | U | U | U | U | U |
| 26 | 24 | ROR | `n >= 1000` → `n > 1000` | S | U | S | U | U |
| 27 | 24 | ROR | `n >= 1000` → `true` | U | U | U | U | U |
| 28 | 24 | ROR | `n <= 99999` → `n < 99999` | S | U | S | U | S |
| 29 | 24 | ROR | `n <= 99999` → `n == 99999` | U | U | U | U | U |
| 30 | 24 | ROR | `n <= 99999` → `true` | U | U | S | U | U |
| 31 | 24 | COR | `n >= 1000 && n <= 99999` → `n >= 1000 == n <= 99999` | S | S | S | S | S |
| 32 | 24 | COR | `n >= 1000 && n <= 99999` → `false` | U | U | U | U | U |
| 33 | 24 | COR | `n >= 1000 && n <= 99999` → `n >= 1000` | U | U | S | U | U |
| 34 | 24 | COR | `n >= 1000 && n <= 99999` → `n <= 99999` | U | U | U | U | U |
| 35 | 27 | ROR | `nr > 0` → `nr != 0` | S | S | S | S | S |
| 36 | 27 | ROR | `nr > 0` → `nr >= 0` | T | T | T | T | T |
| 37 | 28 | AOR | `nr % 10` → `nr * 10` | U | U | U | U | U |
| 38 | 28 | AOR | `nr % 10` → `nr + 10` | S | U | U | U | U |
| 39 | 28 | AOR | `nr % 10` → `nr - 10` | U | U | U | U | U |
| 40 | 28 | AOR | `nr % 10` → `nr / 10` | S | U | U | U | U |
| 41 | 29 | AOR | `nr / 10` → `nr % 10` | T | T | T | T | T |
| 42 | 29 | AOR | `nr / 10` → `nr * 10` | U | U | U | U | U |
| 43 | 29 | AOR | `nr / 10` → `nr + 10` | T | T | T | T | T |
| 44 | 29 | AOR | `nr / 10` → `nr - 10` | U | U | U | U | U |
| 45 | 29 | STD | `nr = nr / 10;` → `<NO-OP>` | T | T | T | T | T |
| 46 | 30 | AOR | `sum + c` → `sum % c` | U | U | U | U | U |
| 47 | 30 | AOR | `sum + c` → `sum * c` | U | U | U | U | U |
| 48 | 30 | AOR | `sum + c` → `sum - c` | U | U | U | U | U |
| 49 | 30 | AOR | `sum + c` → `sum / c` | U | U | U | U | U |
| 50 | 30 | STD | `sum = sum + c;` → `<NO-OP>` | U | U | U | U | U |
| 51 | 32 | COR | `isPatratPerfect(sum)` → `false` | U | U | U | U | U |
| 52 | 32 | COR | `isPatratPerfect(sum)` → `true` | U | U | U | U | U |

[Explicații și comparație](../../README.md#7d--influența-operatorilor-și-a-testelor) · [Arhiva rapoartelor originale](rapoarte.zip)
