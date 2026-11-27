# PriorityQueue og ArrayDeque

## 1. Kompleksitet

| Struktur | Sætte ind | Tage ud |
|---|---|---|
| `PriorityQueue` | O(log n) | O(log n) |
| `ArrayDeque` som kø | O(1) amortized | O(1) |
| `ArrayDeque` som stak | O(1) amortized | O(1) |

**Amortized:** Er O(1) i gennemsnit over mange kald. Sjældent skal arrayet fordobles (O(n)), men det fordeler sig ud over mange indsættelser.


**Hvilket element tager vi ud?**
- `PriorityQueue`: det mindste element.
- `ArrayDeque som kø`:  det ældste element.
- `ArrayDeque som stak`: det nyeste element.

**Hvad skal strukturen gøre ved ind/ud?**
- `PriorityQueue` er et træ, hvor det mindste tal altid står øverst.

**Indsæt:** Det nye tal sættes nederst og byttes opad, indtil det står det rigtige sted.

**Tag ud:** Det øverste tal tages, og det sidste tal sættes øverst og byttes nedad, indtil det står det rigtige sted.

Træet er kun log n trin højt, så der er få bytninger. Derfor O(log n).

- `ArrayDeque` flytter kun en head- eller tail-indeks. Elementerne skal ikke sorteres, så det er O(1).

**Hvorfor forskel, når begge er køer?**

`PriorityQueue` vælger efter størrelse, så den skal rydde op, hver gang noget ændres. 

`ArrayDeque` vælger efter hvem der kom først (eller sidst), og det ved den allerede, så der er intet at rydde op i.