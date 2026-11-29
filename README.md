# bossmod (`com.example.bossmod`) — Fabric 1.21.4

Proyecto configurado para **Minecraft 1.21.4 con Fabric** (`fabric-loom`, Java 21, `ModInitializer` y `ClientModInitializer`).

## Estructura incluida
- `build.gradle`, `settings.gradle`, `gradle.properties`, `.gitignore`, `fabric.mod.json`
- `src/main/java/com/example/bossmod/...` (lógica y entidades del boss, esqueletos, zombis, araña, esquirla, mini-jefe, ítems, bloques, registros y pestaña creativa de Fabric)
- `src/client/java/com/example/bossmod/...` (`BossModClient` y registro de renderizadores cliente)
- `src/main/resources/assets/bossmod/...` (texturas, modelos, blockstates, traducciones `es_es.json` y `en_us.json`)
- `src/main/resources/data/bossmod/...` (receta de `espada_oscura` en formato 1.21.4 usando `fragmento_oscuro`, loot table de `mini_boss_oscuro` con 1 a 2 fragmentos y loot table de `mineral_oscuro`)
- `recursos_visuales/` (copia de respaldo de las imágenes y `esqueleto_fantasma.bbmodel`)
