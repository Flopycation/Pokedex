# Pokedex: guía de esta copia

Esta es una copia de [skydoves/Pokedex](https://github.com/skydoves/Pokedex), proyecto Android diseñado y desarrollado originalmente por Jaewoong Eum (skydoves). Se conservan el [README original](README.md), sus créditos y la [licencia Apache-2.0](LICENSE). El [cambio propio de esta copia](https://github.com/Flopycation/Pokedex/commit/1af647dd71cae5574a7079febd58f83c15bfb9d6) ajusta el namespace de módulos Android y AGP a 7.4.1; no añade funcionalidades de la aplicación.

## Qué hace

Muestra un listado paginado y fichas de Pokémon. `app/` contiene interfaz XML, Data Binding y ViewModels. `core-model/` define modelos, `core-data/` contiene repositorios con Flow, `core-network/` accede a PokéAPI con Retrofit, OkHttp y Moshi, y `core-database/` guarda datos mediante Room. `core-test/` y `benchmark/` contienen utilidades de pruebas y rendimiento. Sin conexión, no se debe contar con un catálogo completo: los datos que aún no estén almacenados necesitan red. Esta rama de revisión incluye estado de error y botón de reintento de la página fallida; su prueba de ViewModel está escrita, pero no se ha ejecutado con Gradle en esta auditoría.

## Cómo usarlo

- Abrir la raíz en un Android Studio compatible con AGP 7.4.1, seleccionar JDK 11 para Gradle e instalar la plataforma Android SDK 33. El wrapper fija Gradle 7.6; el proyecto usa Kotlin 1.8.0. Los archivos de compilación fijan Android 6.0 (API 23) como mínimo, aunque el README heredado mencione API 21.
- Sincronizar Gradle y ejecutar el módulo `app` en un emulador o dispositivo. Desde la raíz: `./gradlew :app:assembleDebug` y, con el dispositivo disponible, `./gradlew :app:installDebug`. En Windows usar `gradlew.bat` con las mismas tareas. La ruta habitual del APK de depuración es `app/build/outputs/apk/debug/app-debug.apk`.
- El SDK se configura desde Android Studio o mediante `sdk.dir` en la configuración local. No se validó la compilación ni la ejecución en un emulador para esta guía.

## Qué mejorar

1. Ejecutar el workflow Android de esta rama (JDK 11, SDK 33, acciones fijadas por SHA) y comprobar el resultado del commit que se vaya a integrar. El 15/12/2026 se contrastó el wrapper de Gradle 7.6 y su huella de distribución con los originales oficiales; no equivale a una compilación validada.
2. Probar primera carga, pérdida de red, reintento, final de paginación y caché en un emulador; comprobar que el orden del catálogo se conserva. Las consultas DAO actuales no declaran un ORDER BY.
3. Comparar cambios con el repositorio original antes de sincronizar. Mantener la licencia y distinguir los materiales de Pokémon del código.

**Lenguaje:** Kotlin es adecuado para esta referencia modular Android porque ya se apoya en coroutines, Flow, ViewModels y Room. No conviene reescribir en Java para preservar el funcionamiento existente. Antes de migrar la interfaz a Compose, conviene disponer de una compilación y pruebas reproducibles.
