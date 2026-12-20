# Happy Speed

Mod **Fabric** para **Minecraft 26.3** que adiciona o encantamento **Happy Speed** (níveis I a III).
Ele aumenta a velocidade de voo do **Happy Ghast** quando o livro é aplicado na **sela (harness)**.

## Velocidade

| Nível | Velocidade de voo |
|-------|-------------------|
| I     | +20%              |
| II    | +60%              |
| III   | +100% (dobro)     |

Para ajustar, edite `base` e `per_level_above_first` em
`src/main/resources/data/happyspeed/enchantment/happy_speed.json`.

## Como usar

1. Obtenha um livro Happy Speed (veja abaixo).
2. Na bigorna, combine o livro com a sela (harness) do Happy Ghast.
3. Equipe a sela no Happy Ghast e voe.

## Onde encontrar

- **Troca com piglin:** 5% de chance de vir um livro, além do item normal da troca (níveis I/II/III = 60%/30%/10%).
- **Baús de bastião:** 45% no baú de tesouro e 15% nos demais (mesmos pesos de nível do escambo).
- **Aldeão bibliotecário:** nível 3 de profissão vende o livro I (20 esmeraldas + livro), nível 4 o livro II (35 esmeraldas + livro) e nível 5 o livro III (50 esmeraldas + livro).

## Compilar

Requer **Java 25**.

```bash
gradle build        # ou ./gradlew build se você adicionar o wrapper
```

O `.jar` sai em `build/libs/`. Ajuste as versões em `gradle.properties` se necessário.
O GitHub Actions (`.github/workflows/build.yml`) compila a cada push e salva o jar como artefato.

## Estrutura

- `src/main/java/dev/happyspeed/HappySpeedMod.java`: liga as tabelas de loot do mod ao escambo do piglin e aos baús do bastião.
- `src/main/resources/data/happyspeed/`: encantamento, tabelas de loot e trocas de aldeão (tudo em JSON).
