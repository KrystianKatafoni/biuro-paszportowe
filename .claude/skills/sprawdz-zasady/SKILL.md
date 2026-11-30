---
name: sprawdz-zasady
description: Porównuje zasady wydawania paszportów ze specyfikacji
  z kodem. Używaj, gdy ktoś pyta, czy system stosuje aktualne
  zasady, po zmianie zasad albo przed wydaniem oprogramowania.
allowed-tools: Read, Grep, Glob
---

Porównaj specyfikacja/zasady-paszportowe.md
z kodem w src/main/java/pl/paszporty/zasady/.
Dla każdej pozycji podaj: pozycję, wartość w dokumencie,
wartość w kodzie (plik:linia), wynik: zgodna albo NIEZGODNA.
Osobno wypisz pozycje, których nie ma w kodzie.
Nie zmieniaj żadnych plików.
