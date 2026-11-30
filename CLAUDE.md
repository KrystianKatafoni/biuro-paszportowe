# biuro-paszportowe

Zasady wydawania paszportów w urzędzie. Java 17, Maven, JUnit 5.
Kod, nazwy i komentarze w kodzie po polsku, w identyfikatorach bez polskich znaków.

## Budowanie
- mvn verify przed każdym commitem
- testy jednej klasy: mvn test -Dtest=NazwaKlasyTest

## Konwencje
- klasy w pakiecie pl.paszporty.<moduł>
- daty i okresy jako java.time
- każda zasada ze specyfikacji ma test

## Specyfikacja
- specyfikacja/zasady-paszportowe.md jest źródłem zasad
- przy rozbieżności między specyfikacją a kodem rozstrzyga specyfikacja
