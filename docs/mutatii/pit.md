# Exercițiul 7 · PIT 1.18.2

PIT a generat 24 de mutanți pentru PatratPerfect. Fiecare coloană provine dintr-o rulare separată. Indexul identifică poziția instrucțiunii în metoda compilată. [Date CSV](../pit.csv).

## Scoruri de mutație

Scorul brut este procentul mutanților detectați din totalul generat. Numărăm ca detectări atât eșecurile testelor (U), cât și depășirile limitei de timp (T). S indică un mutant care a supraviețuit.

| Set | U | T | S | Scor brut |
|---|---:|---:|---:|---:|
| 1a · Echivalență | 21 | 1 | 2 | 22/24 (91,67%) |
| 1b · Frontieră | 23 | 1 | 0 | 24/24 (100,00%) |
| 1c · Cauză–efect | 20 | 1 | 3 | 21/24 (87,50%) |
| 1 · Reunit | 23 | 1 | 0 | 24/24 (100,00%) |
| 4 · MC/DC | 22 | 1 | 1 | 23/24 (95,83%) |

## Rezultate pe mutant

| Metodă | Linie | Index | Operator | Descriere PIT | 1a | 1b | 1c | 1 reunit | 4 |
|---|---|---|---|---|---|---|---|---|---|
| calculeaza | 24 | 6 | ConditionalsBoundaryMutator | changed conditional boundary | S | U | S | U | U |
| calculeaza | 24 | 10 | ConditionalsBoundaryMutator | changed conditional boundary | S | U | S | U | S |
| calculeaza | 27 | 24 | ConditionalsBoundaryMutator | changed conditional boundary | T | T | T | T | T |
| calculeaza | 28 | 30 | MathMutator | Replaced integer modulus with multiplication | U | U | U | U | U |
| calculeaza | 29 | 37 | MathMutator | Replaced integer division with multiplication | U | U | U | U | U |
| calculeaza | 30 | 45 | MathMutator | Replaced integer addition with subtraction | U | U | U | U | U |
| calculeaza | 24 | 6 | NegateConditionalsMutator | negated conditional | U | U | U | U | U |
| calculeaza | 24 | 10 | NegateConditionalsMutator | negated conditional | U | U | U | U | U |
| calculeaza | 27 | 24 | NegateConditionalsMutator | negated conditional | U | U | U | U | U |
| calculeaza | 32 | 55 | NegateConditionalsMutator | negated conditional | U | U | U | U | U |
| calculeaza | 33 | 59 | EmptyObjectReturnValsMutator | replaced return value with "" for tss/PatratPerfect::calculeaza | U | U | U | U | U |
| calculeaza | 34 | 64 | EmptyObjectReturnValsMutator | replaced return value with "" for tss/PatratPerfect::calculeaza | U | U | U | U | U |
| calculeaza | 36 | 69 | EmptyObjectReturnValsMutator | replaced return value with "" for tss/PatratPerfect::calculeaza | U | U | U | U | U |
| isPatratPerfect | 6 | 17 | ConditionalsBoundaryMutator | changed conditional boundary | U | U | U | U | U |
| isPatratPerfect | 11 | 53 | ConditionalsBoundaryMutator | changed conditional boundary | U | U | S | U | U |
| isPatratPerfect | 6 | 14 | MathMutator | Replaced integer multiplication with division | U | U | U | U | U |
| isPatratPerfect | 7 | 22 | MathMutator | Replaced integer multiplication with division | U | U | U | U | U |
| isPatratPerfect | 8 | 33 | MathMutator | Replaced integer addition with subtraction | U | U | U | U | U |
| isPatratPerfect | 6 | 17 | NegateConditionalsMutator | negated conditional | U | U | U | U | U |
| isPatratPerfect | 7 | 25 | NegateConditionalsMutator | negated conditional | U | U | U | U | U |
| isPatratPerfect | 11 | 49 | NegateConditionalsMutator | negated conditional | U | U | U | U | U |
| isPatratPerfect | 11 | 53 | NegateConditionalsMutator | negated conditional | U | U | U | U | U |
| isPatratPerfect | 12 | 58 | BooleanFalseReturnValsMutator | replaced Boolean return with False for tss/PatratPerfect::isPatratPerfect | U | U | U | U | U |
| isPatratPerfect | 13 | 64 | BooleanTrueReturnValsMutator | replaced Boolean return with True for tss/PatratPerfect::isPatratPerfect | U | U | U | U | U |

[Explicații și comparație](../../README.md#7d--influența-operatorilor-și-a-testelor) · [Arhiva rapoartelor originale](rapoarte.zip)
