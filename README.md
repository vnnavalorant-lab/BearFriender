# BearFriender (Minecraft 1.20.1 / Forge 47.3.0 / GeckoLib 4.4.9)

## Compilar
    ./gradlew build          (Windows: gradlew.bat build)
O .jar sai em `build/libs/bearfriender-1.0.0.jar`.
Requer JDK 17. Para testar no ambiente de dev: `./gradlew runClient`.

## Build automático (GitHub Actions)
Suba o projeto para o GitHub: o workflow `.github/workflows/build.yml` compila a cada push e salva o .jar em Actions > build > Artifacts (`BearFriender-jar`).

## Instalar no jogo
Coloque o .jar e o **GeckoLib 4.4.9+ (Forge 1.20.1)** na pasta `mods/`.

## Uso
- Spawn egg: aba "Spawn Eggs" do criativo, ou `/summon bearfriender:bearfriender`.
- Spawn natural: Overworld, peso 4 (edite `data/bearfriender/forge/biome_modifier/spawn_bearfriender.json`).

## Animações (do .bbmodel original)
idle (parado) · walk (andando) · running (perseguindo, `isAggressive`) · attack (ao acertar o alvo)

## Ajustes rápidos
- Vida/dano/velocidade: `BearFrienderEntity.createAttributes()`
- Tamanho da hitbox: `ModEntities` (`.sized(1.6F, 4.6F)`)
- Modelo/animações: `src/main/resources/assets/bearfriender/{geo,animations}/entity/`
