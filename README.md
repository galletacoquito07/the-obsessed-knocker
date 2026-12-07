# The Obsessed Knocker — prototipo 1.0.0

Mod para **Minecraft Java 1.20.1 + Forge 47.2.0**. Está pensado para instalarse en una instancia Forge de TLauncher.

## Qué incluye esta primera versión

- Knocker es una criatura acompañante con modelo propio, orejas puntiagudas y cola.
- `The Whisper` es una varita que aparece en la pestaña **Herramientas y utilidades** del inventario creativo.
- Usa The Whisper con clic derecho en el aire para invocar a Knocker delante de ti.
- Usa The Whisper sobre Knocker para hablar con él y aumentar su afecto.
- El afecto se guarda en el mundo y llega hasta 100.
- Knocker sigue al jugador que lo invocó.
- Knocker puede atacar monstruos cercanos a su compañero.
- A partir de cierto afecto puede dejar regalos (fragmentos de amatista o amapolas).

## Requisitos

- Minecraft Java 1.20.1.
- Minecraft Forge 47.2.x.
- Java 17 para ejecutar Minecraft y compilar el mod.
- Gradle 8.1.1 o una IDE que importe proyectos Gradle.

## Compilar el archivo JAR

1. Abre esta carpeta como proyecto Gradle en IntelliJ IDEA o Eclipse, o instala Gradle 8.1.1.
2. Ejecuta `gradle build` desde esta carpeta.
3. El archivo compilado aparecerá en `build/libs/knocker-1.0.0.jar`.
4. Copia ese `.jar` a la carpeta `mods` de tu instancia **Forge 1.20.1** de TLauncher.
5. Inicia el perfil Forge, no el perfil Vanilla.

ForgeGradle descargará las dependencias necesarias la primera vez, así que se necesita conexión a Internet durante la compilación.

## Cómo probarlo

1. Entra a un mundo en creativo.
2. Abre **Herramientas y utilidades** y busca `The Whisper`.
3. Sostén la varita y haz clic derecho para invocar a Knocker.
4. Con la varita en la mano, haz clic derecho sobre Knocker para hablar y aumentar el afecto.

También puedes obtener la varita con `/give @p knocker:the_whisper`.

## Alcance del prototipo

Esta es una primera base jugable, no una reproducción exacta del mod de Bedrock. Todavía faltan animaciones y expresiones avanzadas, diálogos ramificados, celos, interfaz de afecto, sistema de regalos más amplio, sonidos propios y una IA social más profunda. El modelo y la textura son una primera aproximación al diseño aprobado; se pueden retocar en siguientes versiones.
