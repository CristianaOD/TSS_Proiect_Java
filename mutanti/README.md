# Testarea prin mutații

## Punctul 5 Mutant echivalent de ordinul 1

[01-echivalent.patch](01-echivalent.patch) înlocuiește doar operatorul `>` cu `!=` în condiția `while (nr > 0)`. La fiecare evaluare, `nr` este nenegativ. [Demonstrația și verificarea](../README.md#exercițiul-5--mutant-echivalent-de-ordinul-1) se află în rezolvarea exercițiului 5.

## Punctul 6 Mutanți neechivalenți

Testul ales este `calculeaza(1789)` din clasele de echivalență. Suma cifrelor este 25, deci rezultatul așteptat este `"DA"`.

| Mutant | Modificare unică | Rezultat pentru 1789 | Concluzie |
|---|---|---|---|
| [02-ucis-la-1789.patch](02-ucis-la-1789.patch) | `n >= 25` devine `n > 25` în `isPatratPerfect` | `"NU"` | Testul ucide mutantul. |
| [03-supravietuitor-la-1789.patch](03-supravietuitor-la-1789.patch) | `n <= 99999` devine `n < 99999` în `calculeaza` | `"DA"` | Mutantul supraviețuiește testului ales. Este neechivalent. Pentru 99999, originalul întoarce `"NU"`, iar mutantul întoarce `"Numarul nu este valid"`. |

Fiecare patch descrie o modificare separată, aplicată asupra aceleiași surse originale. Verificarea a comparat fiecare variantă compilată cu specificația pentru toate cele 99.000 de intrări valide și cele două valori imediat exterioare intervalului.

## Punctul 7 Rularea Major

Major 3.0.1 generează mutanții la nivelul arborelui sintactic. Configurația `all.mml.bin` din distribuție activează operatorii disponibili. Scriptul compilează sursa cu pluginul Major, activează pe rând mutanții și rulează aceleași clase JUnit 5 ca PIT. Fiecare mutant rulează într-un proces separat, iar fiecare set primește o limită de cinci secunde. Fișierele `mutants.log` și `matrice.csv` apar în `target/major/<rulare>/`.

Pentru reproducere în PowerShell, din directorul proiectului, indică directorul în care ai extras [Major 3.0.1](https://mutation-testing.org/downloads/), instalarea JDK 11 și arhiva [JUnit Platform Console Standalone 1.12.2](https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.12.2/).

```powershell
./tools/ruleaza-major.ps1 -MajorHome 'C:/unelte/major' `
    -Jdk11Home 'C:/unelte/jdk-11' `
    -JUnitConsoleJar 'C:/unelte/junit-platform-console-standalone-1.12.2.jar'
```

Parametrul `-JUnitConsoleJar` acceptă și o listă de căi către arhivele locale JUnit Jupiter 5.12.2, JUnit Platform 1.12.2 (inclusiv launcher), OpenTest4J și API Guardian. Această opțiune a fost folosită la rularea offline.

[Scoruri, comparație și demonstrațiile de echivalență](../README.md#exercițiul-7--testarea-prin-mutații-cu-pit-și-major)
