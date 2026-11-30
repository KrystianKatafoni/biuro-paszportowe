---
name: kontrola
description: Kontrola projektu biuro-paszportowe przed wydaniem
disable-model-invocation: true
---

Uruchom równolegle trzech kontrolerów:
- kontroler-zasady: zgodność kodu z zasadami
- kontroler-specyfikacja: sprzeczności w specyfikacji
- kontroler-testy: stan testów
Zbierz ustalenia w jeden raport, pogrupowany według wagi.
