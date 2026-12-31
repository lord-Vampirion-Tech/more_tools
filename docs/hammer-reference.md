# Hammer reference

Справочник параметров молотов, перенесённых из Fabric-версии More Tools.
Изменение этого документа само по себе не меняет игровые характеристики.

| Item ID | Tier | Durability multiplier | Mining speed bonus | Attack damage | Attack speed | SIZE | DEEP |
|---|---|---:|---:|---:|---:|---:|---:|
| `stone_hammer` | `STONE` | 3.5f | +1 | 2f | -2.8f | 1 | 0 |
| `iron_hammer` | `IRON` | 3.5f | +1 | 2f | -2.8f | 1 | 0 |
| `iron_hammer_lvl_2` | `IRON` | 4.5f | +1.5 | 2f | -2.8f | 2 | 0 |
| `golden_hammer` | `GOLD` | 2f | +2 | 2f | -2.8f | 1 | 0 |
| `golden_hammer_lvl_2` | `GOLD` | 3f | +3 | 3f | -1.8f | 2 | 0 |
| `diamond_hammer` | `DIAMOND` | 3.5f | +1 | 2f | -2.8f | 1 | 0 |
| `diamond_hammer_lvl_2` | `DIAMOND` | 4.5f | +1.5 | 2f | -2.8f | 2 | 0 |
| `diamond_hammer_lvl_3` | `DIAMOND` | 5.5f | +2 | 2f | -2.6f | 2 | 2 |
| `netherite_hammer` | `NETHERITE` | 3.5f | +1 | 2f | -2.8f | 1 | 0 |
| `netherite_hammer_lvl_2` | `NETHERITE` | 4.5f | +1.5 | 2f | -2.8f | 2 | 2 |
| `netherite_hammer_lvl_3` | `NETHERITE` | 5.5f | +2 | 2f | -2.6f | 3 | 2 |

## Registration format

The last four constructor arguments are attack damage, attack speed, SIZE, and DEEP:

```java
new ModHammerItem(
    materialTool(Tiers.STONE, 3.5f, 1.0f),
    2.0f,
    -2.8f,
    1,
    0
)
```

- **Durability multiplier** multiplies the durability of the base tier.
- **Mining speed bonus** is added to the base tier's mining speed.
- **SIZE** and **DEEP** are stored as data components on the item stack.
