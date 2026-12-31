# Item stats reference

Полный справочник характеристик предметов старой Fabric-версии More Tools.
Источник: `src/main/java/net/zif_tech/more_tools/item/ModItems.java`, ветка
`master` репозитория `more-tools-1.21.x`.

Значения ниже перенесены из исходного кода. Это справочная таблица, а не
генератор регистрации: изменение документа не меняет игровые характеристики.

## Поля

- **Class** — класс предмета в старой реализации Fabric.
- **Durability ×** — множитель прочности базового материала.
- **Mining speed +** — прибавка к скорости добычи базового материала.
- **Attack damage** — значение урона, передаваемое конструктору инструмента.
- **Attack speed** — значение скорости атаки, передаваемое конструктору.
- **SIZE / DEEP** — значения компонентов области обработки. `—` означает,
  что старый предмет не задавал эти компоненты через `toolSettings`.

## Регистрация в NeoForge

Для молотов последние четыре аргумента конструктора:

```java
new ModHammerItem(
    materialTool(Tiers.STONE, 3.5f, 1.0f),
    2.0f,  // attack damage
    -2.8f, // attack speed
    1,     // SIZE
    0      // DEEP
)
```

Для остальных типов инструментов используй соответствующие конструкторы и
передавай значения в том же порядке, что и в исходной Fabric-регистрации.
Значения `Durability ×` и `Mining speed +` идут в `materialTool(...)`.

## Исходные зарегистрированные предметы

В старом `ModItems.java` найдено **63 зарегистрированных предметов**.

## STONE

| Item ID | Class | Durability × | Mining speed + | Attack damage | Attack speed | SIZE | DEEP |
|---|---|---:|---:|---:|---:|---:|---:|
| `stone_big_shovel` | `ModShovelItem` | 3.5f | 1.0f | 2.0F | -2.8F | 1 | 0 |
| `stone_cleaver` | `ModCleaverItem` | 3.5f | 1.0f | 8.0F | -3.5F | 1 | 0 |
| `stone_hammer` | `ModHammerItem` | 3.5f | 1.0f | 2.0F | -2.8F | 1 | 0 |
| `stone_big_hoe` | `ModHoeItem` | 3.5f | 1.0f | -1.0F | -1.5F | 1 | 0 |
| `stone_omni_tool` | `ModOmniToolItem` | 3.5f | 1.0f | 5.0F | -2.8F | — | — |
| `stone_broadsword` | `ModSwordItem` | 2.0f | 0.0f | 8 | -3.5f | — | — |
| `stone_dagger` | `ModSwordItem` | 0.5f | 0.0f | 0 | -1.5f | — | — |

## IRON

| Item ID | Class | Durability × | Mining speed + | Attack damage | Attack speed | SIZE | DEEP |
|---|---|---:|---:|---:|---:|---:|---:|
| `iron_big_shovel` | `ModShovelItem` | 3.5f | 1.0f | 2.0F | -2.8F | 1 | 0 |
| `iron_cleaver` | `ModCleaverItem` | 3.5f | 1.0f | 8.0F | -3.5F | 1 | 0 |
| `iron_hammer` | `ModHammerItem` | 3.5f | 1.0f | 2.0F | -2.8F | 1 | 0 |
| `iron_big_hoe` | `ModHoeItem` | 3.5f | 1.0f | -1.0F | -1.5F | 1 | 0 |
| `iron_big_shovel_lvl_2` | `ModShovelItem` | 4.5f | 1.5f | 2.0F | -2.8F | 2 | 0 |
| `iron_cleaver_lvl_2` | `ModCleaverItem` | 4.5f | 1.5f | 9.0F | -3.7F | 2 | 0 |
| `iron_hammer_lvl_2` | `ModHammerItem` | 4.5f | 1.5f | 2.0F | -2.8F | 2 | 0 |
| `iron_big_hoe_lvl_2` | `ModHoeItem` | 4.5f | 1.5f | 0.0F | -1.8F | 2 | 0 |
| `iron_big_omni_tool` | `ModBigOmniToolItem` | 4.0f | 2.0f | 6.0F | -3.0F | — | — |
| `iron_omni_tool` | `ModOmniToolItem` | 3.5f | 1.0f | 5.0F | -2.0F | — | — |
| `iron_broadsword` | `ModSwordItem` | 2.0f | 0.0f | 8 | -3.5f | — | — |
| `iron_dagger` | `ModSwordItem` | 0.5f | 0.0f | 0 | -1.5f | — | — |

## GOLD

| Item ID | Class | Durability × | Mining speed + | Attack damage | Attack speed | SIZE | DEEP |
|---|---|---:|---:|---:|---:|---:|---:|
| `golden_big_shovel` | `ModShovelItem` | 2.0f | 2.0f | 2.0F | -2.8F | 1 | 0 |
| `golden_cleaver` | `ModCleaverItem` | 2.0f | 2.0f | 8.0F | -3.5F | 1 | 0 |
| `golden_hammer` | `ModHammerItem` | 2.0f | 2.0f | 2.0F | -2.8F | 1 | 0 |
| `golden_big_hoe` | `ModHoeItem` | 2.0f | 2.0f | 0.0F | -1.5F | 1 | 0 |
| `golden_big_shovel_lvl_2` | `ModShovelItem` | 3.0f | 3.0f | 1.0F | -1.8F | 2 | 0 |
| `golden_cleaver_lvl_2` | `ModCleaverItem` | 3.0f | 3.0f | 9.0F | -2.5F | 2 | 0 |
| `golden_hammer_lvl_2` | `ModHammerItem` | 3.0f | 3.0f | 3.0F | -1.8F | 2 | 0 |
| `golden_big_hoe_lvl_2` | `ModHoeItem` | 3.0f | 3.0f | 1.0F | -0.5F | 2 | 0 |
| `golden_big_omni_tool` | `ModBigOmniToolItem` | 4.0f | 2.0f | 6.0F | -3.0F | — | — |
| `golden_omni_tool` | `ModOmniToolItem` | 2.0f | 2.0f | 5.0F | -2.0F | — | — |
| `golden_broadsword` | `ModSwordItem` | 2.0f | 0.0f | 8 | -3.5f | — | — |
| `golden_dagger` | `ModSwordItem` | 0.5f | 0.0f | 0 | -1.5f | — | — |

## DIAMOND

| Item ID | Class | Durability × | Mining speed + | Attack damage | Attack speed | SIZE | DEEP |
|---|---|---:|---:|---:|---:|---:|---:|
| `diamond_big_shovel` | `ModShovelItem` | 3.5f | 1.0f | 2.0F | -2.8F | 1 | 0 |
| `diamond_cleaver` | `ModCleaverItem` | 3.5f | 1.0f | 7.0F | -3.5F | 1 | 0 |
| `diamond_hammer` | `ModHammerItem` | 3.5f | 1.0f | 2.0F | -2.8F | 1 | 0 |
| `diamond_big_hoe` | `ModHoeItem` | 3.5f | 1.0f | -2.0F | 0.0F | 1 | 0 |
| `diamond_big_shovel_lvl_2` | `ModShovelItem` | 4.5f | 1.5f | 2.0F | -2.8F | 2 | 0 |
| `diamond_cleaver_lvl_2` | `ModCleaverItem` | 4.5f | 1.5f | 8.0F | -3.7F | 2 | 0 |
| `diamond_hammer_lvl_2` | `ModHammerItem` | 4.5f | 1.5f | 2.0F | -2.8F | 2 | 0 |
| `diamond_big_hoe_lvl_2` | `ModHoeItem` | 4.5f | 1.5f | -1.0F | 0.0F | 2 | 0 |
| `diamond_big_shovel_lvl_3` | `ModShovelItem` | 5.5f | 2.0f | 2.0F | -2.8F | 2 | 2 |
| `diamond_cleaver_lvl_3` | `ModCleaverItem` | 5.5f | 2.0f | 10.0F | -3.8F | 2 | 2 |
| `diamond_hammer_lvl_3` | `ModHammerItem` | 5.5f | 2.0f | 2.0F | -2.6F | 2 | 2 |
| `diamond_big_hoe_lvl_3` | `ModHoeItem` | 5.5f | 2.0f | -1.0F | 0.0F | 2 | 2 |
| `diamond_big_omni_tool` | `ModBigOmniToolItem` | 4.0f | 2.0f | 6.0F | -3.0F | — | — |
| `diamond_omni_tool` | `ModOmniToolItem` | 3.5f | 1.0f | 5.0F | -2.0F | — | — |
| `diamond_broadsword` | `ModSwordItem` | 2.0f | 0.0f | 8 | -3.5f | — | — |
| `diamond_dagger` | `ModSwordItem` | 0.5f | 0.0f | 0 | -1.5f | — | — |

## NETHERITE

| Item ID | Class | Durability × | Mining speed + | Attack damage | Attack speed | SIZE | DEEP |
|---|---|---:|---:|---:|---:|---:|---:|
| `netherite_big_shovel` | `ModShovelItem` | 3.5f | 1.0f | 2.0F | -2.8F | 1 | 0 |
| `netherite_cleaver` | `ModCleaverItem` | 3.5f | 1.0f | 8.0F | -3.5F | 1 | 0 |
| `netherite_hammer` | `ModHammerItem` | 3.5f | 1.0f | 2.0F | -2.8F | 1 | 0 |
| `netherite_big_hoe` | `ModHoeItem` | 3.5f | 1.0f | -3.0F | 0.0F | 1 | 0 |
| `netherite_big_shovel_lvl_2` | `ModShovelItem` | 4.5f | 1.5f | 2.0F | -2.8F | 2 | 2 |
| `netherite_cleaver_lvl_2` | `ModCleaverItem` | 4.5f | 1.5f | 9.0F | -3.7F | 2 | 2 |
| `netherite_hammer_lvl_2` | `ModHammerItem` | 4.5f | 1.5f | 2.0F | -2.8F | 2 | 2 |
| `netherite_big_hoe_lvl_2` | `ModHoeItem` | 4.5f | 1.5f | -2.0F | 0.0F | 2 | 2 |
| `netherite_big_shovel_lvl_3` | `ModShovelItem` | 5.5f | 2.0f | 2.0F | -2.8F | 3 | 2 |
| `netherite_cleaver_lvl_3` | `ModCleaverItem` | 5.5f | 2.0f | 10.0F | -3.8F | 3 | 2 |
| `netherite_hammer_lvl_3` | `ModHammerItem` | 5.5f | 2.0f | 2.0F | -2.6F | 3 | 2 |
| `netherite_big_hoe_lvl_3` | `ModHoeItem` | 5.5f | 2.0f | -1.0F | 0.0F | 3 | 2 |
| `netherite_big_omni_tool` | `ModBigOmniToolItem` | 4.0f | 2.0f | 6.0F | -3.0F | — | — |
| `netherite_omni_tool` | `ModOmniToolItem` | 3.5f | 1.0f | 5.0F | -2.0F | — | — |
| `netherite_broadsword` | `ModSwordItem` | 2.0f | 0.0f | 8 | -3.5f | — | — |
| `netherite_dagger` | `ModSwordItem` | 0.5f | 0.0f | 0 | -1.5f | — | — |

## Copper

В старом репозитории присутствуют текстуры меди (например,
`copper_hammer.png`, `copper_big_shovel.png`, `copper_cleaver.png` и другие),
но в проверенном `ModItems.java` ветки `master` медные предметы не
зарегистрированы. Поэтому их игровые характеристики в этот справочник не
добавлены: назначать им значения по аналогии с другими материалами означало бы
выдумывать параметры, а не переносить их из Fabric.

Медные текстуры, обнаруженные в старом репозитории:
- `copper_axe`, `copper_pickaxe`, `copper_shovel`, `copper_hoe`, `copper_sword`
- `copper_big_shovel`, `copper_big_hoe`, `copper_big_hoe_lvl_2`
- `copper_cleaver`, `copper_cleaver_lvl_2`
- `copper_hammer`, `copper_hammer_lvl_2`
- `copper_omni_tool`, `copper_big_omni_tool`
- `copper_broadsword`, `copper_dagger`

## Notes

- `SIZE` и `DEEP` не задавались для broadswords, daggers и omni tools в
  исходном файле.
- Для swords значения durability и mining speed также перенесены из
  `materialTool(...)`, как записано в старом исходнике.
- В таблицах сохранены исходные числовые значения, включая отрицательный
  attack damage у некоторых мотыг. Это параметры конструктора, не пересчёт
  итоговых атрибутов Minecraft.
