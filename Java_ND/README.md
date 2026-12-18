# Java namų darbai

Kiekvienas paketas turi savo Main klasę. Paleiskite pasirinktą klasę ir įveskite skaičius, atskirtus tarpais.

| Paketas | Įvesties tvarka | Pavyzdys | Rezultatas |
|---|---|---|---|
| uzduotis1 | Knygos per mėnesį, lankytojai | 15 8 | 22.5 knygos per metus vienam lankytojui |
| uzduotis2 | Ilgis ir plotis metrais, kaina už m² | 5 4 12,50 | 262.50 EUR su 5 % atsarga |
| uzduotis3 | x1 y1 x2 y2 | 0 5 4 0 | Plotas 20, perimetras 18 |
| uzduotis4 | Trys trikampio kraštinės | 3 4 5 | Plotas 6 |

## Paleidimas terminale su JDK

Projekto aplanke sukompiliuokite programas ir paleiskite norimą užduotį.

```
javac -encoding UTF-8 -d out src/uzduotis1/Main.java src/uzduotis2/Main.java src/uzduotis3/Main.java src/uzduotis4/Main.java
java -cp out uzduotis1.Main
```

Kitoms užduotims pakeiskite uzduotis1 į uzduotis2, uzduotis3 arba uzduotis4.
