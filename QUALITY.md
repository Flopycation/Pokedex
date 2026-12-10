# Estándar de calidad y mantenimiento

**Repositorio:** Pokedex · **Ámbito:** Aplicación Android importada · **Fecha:** 2026-12-10.

Este documento complementa el README y, si existe, la guía original de contribución. No sustituye licencias, autoría, instrucciones docentes ni versiones ya fijadas. Los cambios funcionales se revisan de forma independiente.

## Código limpio

- Nombres descriptivos y coherentes con el lenguaje y el código existente; evitar abreviaturas oscuras y variables sin significado. Funciones pequeñas y con una responsabilidad clara.
- Comentarios que expliquen el motivo de una decisión, restricciones o casos no evidentes. Documentar interfaces públicas, entradas, salidas, errores y efectos secundarios. No repetir literalmente el código ni comentar cada línea.
- Eliminar duplicación únicamente cuando preserve el comportamiento; evitar complejidad prematura. Validar entradas en sus fronteras y tratar errores explícitamente.
- Mantener formato consistente, dependencias justificadas y configuración separada. No registrar ni versionar secretos, datos personales ni archivos generados innecesarios.

## Criterios específicos

Conservar licencia Apache 2.0, avisos de autoría y guía CONTRIBUTING.md original. Respetar .editorconfig, arquitectura y convenciones del upstream; distinguir cambios propios de código original.

## Verificación antes de integrar

Comprobar las versiones del wrapper y SDK antes de ejecutar pruebas unitarias, compilación y pruebas de dispositivo. Los badges del upstream no acreditan el estado de este repositorio.

Cada cambio debe incluir una descripción del problema, una prueba reproducible (normal, frontera y error cuando aplique), resultado observado y limitaciones. Revisar diff y autoría; evitar cambios masivos sin pruebas. Mantener cambios de comportamiento separados de formato/documentación. No activar facturación, publicar información ni modificar visibilidad por esta guía.

## Estado de esta revisión

Se ha comprobado el árbol y la presencia del README de la rama principal. Este documento fija criterios para futuros cambios; no certifica que todos los archivos los cumplan ni que hayan compilado o superado pruebas. La revisión línea por línea, las pruebas funcionales y las correcciones de cada programa deben acreditarse en sus propios cambios.

## Ingeniería avanzada y criterios de aceptación — 2026-12-10

- Diseñar con separación de responsabilidades, contratos explícitos, composición y funciones comprobables. Introducir abstracciones solo ante necesidades reales. Usar recursión cuando modele naturalmente árboles o estructuras anidadas; caso base, progreso, profundidad acotada, pruebas de ciclos y alternativa iterativa cuando proceda.
- Medir complejidad, latencia, memoria y límites antes de optimizar. Acotar colas, tareas concurrentes, tiempo de ejecución y reintentos; evitar trabajo y dependencias innecesarios. No prometer escalabilidad sin mediciones.
- Documentar API, supuestos, errores, invariantes, ejemplos de uso y decisiones de arquitectura; nombres descriptivos según el lenguaje; comentarios útiles, no redundantes. No cambiar interfaces públicas sin pruebas de regresión.
- Seguridad por diseño: mínimo privilegio, configuración segura, validación de entradas, codificación contextual de salida, gestión de errores, datos mínimos, secretos fuera de Git y revisión de dependencias. No ejecutar código de vigilancia o extracción de datos personales; revisar defensivamente su alcance. Conservar licencias y autoría.
- UX/UI cuando aplique: navegación clara, etiquetas de formularios, teclado y foco visible, contraste, estados de carga/vacío/error, diseño adaptable y pruebas con usuarios o dispositivos. Objetivo WCAG 2.2 AA, no certificación automática.
- Puerta de integración: revisar cambios, pruebas unitarias/de integración/regresión, análisis estático, compilación y prueba de uso según el proyecto. No ejecutar código histórico, instalar dependencias, activar servicios facturables o CI sin verificar previamente su necesidad y coste. Mantener ramas principales intactas hasta superar los controles.

### Fuentes oficiales consultadas

- OWASP ASVS 5.0.0: https://asvs.owasp.org/downloads/; Top 10:2025: https://top10.owasp.org/2025/.
- NIST SSDF 1.1 final: https://csrc.nist.gov/pubs/sp/800/218/final; 1.2 consultada como borrador: https://csrc.nist.gov/pubs/sp/800/218/r1/ipd.
- WCAG 2.2: https://www.w3.org/TR/WCAG22/.
- Python PEP 8/257: https://peps.python.org/pep-0008/ y https://peps.python.org/pep-0257/; Kotlin: https://kotlinlang.org/docs/coding-conventions.html.

### Inventario de revisión por archivo

Instantánea del árbol de la rama de revisión antes de esta actualización: `a7a83bc18833cb488699bf9af6735b642629d263`. 140 entradas versionadas (OTRO: 11; TEXTO_TECNICO: 100; DOCUMENTO: 10; RECURSO_O_GENERADO: 19). Inventario completo de rutas, no auditoría de contenido. Las categorías son heurísticas por ruta/extensión; no acreditan el tipo real. Todo archivo queda **pendiente de comprobación individual** salvo evidencia específica documentada en otro cambio. Los recursos binarios, generados y de terceros se revisan por procedencia, integridad, licencia y necesidad, no se reescriben para añadir comentarios. El fichero QUALITY.md se modifica después de esta instantánea.

<details><summary>Inventario completo de rutas</summary>

```text
OTRO	376f7bb0bc52ac35c6eb4032bd99792dc290913d	".editorconfig"
OTRO	1f757e6725e23cb95f6e90d22114588bfab5537e	".github/CODEOWNERS"
TEXTO_TECNICO	6c2489772f9c4ce2aeb533221f9a1a0551caf6c5	".github/FUNDING.yml"
DOCUMENTO	f568420e9597591aa4c1adda3ca47e3c28cd81ee	".github/ISSUE_TEMPLATE/Bug_report.md"
DOCUMENTO	1e008d6a2ee1ff34f1fc52d0512b8980ba1aeb5a	".github/ISSUE_TEMPLATE/Feature_request.md"
DOCUMENTO	1ec8706d4b9073e5305c68cf2b025e6b69f89bd1	".github/pull_request_template.md"
TEXTO_TECNICO	697aed5c0165adcbbb8c5a6298270d930286807d	".github/workflows/android.yml"
OTRO	885180f036aa94523028ce75cfd3afc02ecc5980	".gitignore"
DOCUMENTO	1c1cab178ac2e28b3f2a5a52a9ba4725903295ab	"CODE_OF_CONDUCT.md"
DOCUMENTO	8dfd4642414cf7d906782dc62d211bf570318c37	"CONTRIBUTING.md"
DOCUMENTO	261eeb9e9f8b2b4b0d119366dda99c6fd7d35c64	"LICENSE"
DOCUMENTO	97a0f81bb4087ba627de463d7e62467346b5a73b	"QUALITY.md"
DOCUMENTO	9f995b5e7af68deca16b934bf370f8353ace74b4	"README.es.md"
DOCUMENTO	69337ead49be3c2e72bfc3fb6a0d9c56695aa0ad	"README.md"
OTRO	42afabfd2abebf31384ca7797186a27a4b7dbee8	"app/.gitignore"
TEXTO_TECNICO	2ed710337a061c62b520d73b2ed0b0c73dde3ae9	"app/build.gradle.kts"
TEXTO_TECNICO	38bc19d0338de209de1f1f7bcf2d97364c864aee	"app/src/androidTest/kotlin/com/skydoves/pokedex/AppTestRunner.kt"
TEXTO_TECNICO	b99f8ced56247043ac93e5d99d18cd0bcebe8067	"app/src/androidTest/kotlin/com/skydoves/pokedex/DetailActivityInjectionTest.kt"
TEXTO_TECNICO	1affe2d31f92f516d338bc751a7303be58b005ef	"app/src/androidTest/kotlin/com/skydoves/pokedex/MainActivityInjectionTest.kt"
TEXTO_TECNICO	8d0e97b11e78bde8d515bcf23821c3403e6dce07	"app/src/main/AndroidManifest.xml"
DOCUMENTO	5247a8a290a706a1e404902987232fabb313d081	"app/src/main/baseline-prof.txt"
RECURSO_O_GENERADO	d4b29f6c31dd570bf845d32766484004f82d1515	"app/src/main/ic_launcher-playstore.png"
TEXTO_TECNICO	6ef89b63909038fd5c4845983606860ed3815007	"app/src/main/kotlin/com/skydoves/pokedex/PokedexApp.kt"
TEXTO_TECNICO	b64e8bbf384d273190fbe237febd0b3f8b76a166	"app/src/main/kotlin/com/skydoves/pokedex/binding/RecyclerViewBinding.kt"
TEXTO_TECNICO	2cfed8433f16184b01fae9e397791c654afe2674	"app/src/main/kotlin/com/skydoves/pokedex/binding/ViewBinding.kt"
TEXTO_TECNICO	487af907d0d968bf055ed8a08a0df0bd1a07bcc1	"app/src/main/kotlin/com/skydoves/pokedex/initializer/TimberInitializer.kt"
TEXTO_TECNICO	8e95df645e5aac18d2b623cb4d00b2b1853b3961	"app/src/main/kotlin/com/skydoves/pokedex/ui/details/DetailActivity.kt"
TEXTO_TECNICO	2045c02f0381589bd7e6822ae057da8218e2b1eb	"app/src/main/kotlin/com/skydoves/pokedex/ui/details/DetailViewModel.kt"
TEXTO_TECNICO	f24c471c92c93a6219ac9945c4d7908e790a5242	"app/src/main/kotlin/com/skydoves/pokedex/ui/main/MainActivity.kt"
TEXTO_TECNICO	027c6dd2a14a9b28f1f36ca04943a761dba268fb	"app/src/main/kotlin/com/skydoves/pokedex/ui/main/MainViewModel.kt"
TEXTO_TECNICO	67c9607c3c8b029b9578897d3af39a079b57acf3	"app/src/main/kotlin/com/skydoves/pokedex/ui/main/PokemonAdapter.kt"
TEXTO_TECNICO	62fad505516f92dcfdce507ae1fc9cca2e0ef5eb	"app/src/main/kotlin/com/skydoves/pokedex/utils/PokemonTypeUtils.kt"
TEXTO_TECNICO	2e256aab38e235aba9755acabae27ba12635217e	"app/src/main/kotlin/com/skydoves/pokedex/utils/SpacesItemDecoration.kt"
TEXTO_TECNICO	36e9539c722a62cdc10d6cea4009abb5af022d82	"app/src/main/res/drawable-v24/ic_launcher_foreground.xml"
TEXTO_TECNICO	c50259de9ed88775ed4e552a3fcacbdb89b91736	"app/src/main/res/drawable/ic_arrow.xml"
TEXTO_TECNICO	6c3fee24c97796490bd62bed4f54cd9cb030363b	"app/src/main/res/drawable/ic_launcher_background.xml"
TEXTO_TECNICO	6ec0013e4be1ba0cbf9d3663845a26ebaf7a638f	"app/src/main/res/drawable/scrollbar.xml"
TEXTO_TECNICO	0134eda98aa8d59e3bdca4fa928b7776dd8259df	"app/src/main/res/layout/activity_detail.xml"
TEXTO_TECNICO	d668f508b876f2809db845de7eb18b781ef10e5e	"app/src/main/res/layout/activity_main.xml"
TEXTO_TECNICO	1ff189d712a4c1c4aeb6f394e6491872b82451c5	"app/src/main/res/layout/item_pokemon.xml"
TEXTO_TECNICO	1a253d9642caa9742c59d3912023083ae0aa38a1	"app/src/main/res/layout/toolbar_home.xml"
TEXTO_TECNICO	03da7bb7cc7026baa14156a380f837102eb7dcd1	"app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml"
RECURSO_O_GENERADO	2871e56f4c4017472bf9c410b2b2a23c048de685	"app/src/main/res/mipmap-hdpi/ic_launcher.png"
RECURSO_O_GENERADO	7ad749ed680511e16bc1c45d705ae25e30e35bcd	"app/src/main/res/mipmap-hdpi/ic_launcher_foreground.png"
RECURSO_O_GENERADO	8c60a9d8037f6c514bb741b25c7be40200f50fbf	"app/src/main/res/mipmap-mdpi/ic_launcher.png"
RECURSO_O_GENERADO	26bc64bd1296165ac06a1a0bfebabab79c21e7bd	"app/src/main/res/mipmap-mdpi/ic_launcher_foreground.png"
RECURSO_O_GENERADO	806811a0afb32a105b00aaa9d6b9e34ecbe496d9	"app/src/main/res/mipmap-xhdpi/ic_launcher.png"
RECURSO_O_GENERADO	2fcdf13063fbe5f2b72f96c203ab71d1ee4a4de0	"app/src/main/res/mipmap-xhdpi/ic_launcher_foreground.png"
RECURSO_O_GENERADO	de71876c9d5191cdcb675f10569ae91c5cec3e4f	"app/src/main/res/mipmap-xxhdpi/ic_launcher.png"
RECURSO_O_GENERADO	cc46508dcaaca29a3fcd9e9632b935952bbd9c8a	"app/src/main/res/mipmap-xxhdpi/ic_launcher_foreground.png"
RECURSO_O_GENERADO	f98138ad072d09b8f7ab52b38f0c419999094f02	"app/src/main/res/mipmap-xxxhdpi/ic_launcher.png"
RECURSO_O_GENERADO	11fc123612d518a2e363eabf1f08862c280f069b	"app/src/main/res/mipmap-xxxhdpi/ic_launcher_foreground.png"
TEXTO_TECNICO	b4d90e24196f2ab01937872672fbfa1c952fe4d2	"app/src/main/res/values-es/strings.xml"
TEXTO_TECNICO	7f80055c919871d18da2329908080c43677fe53a	"app/src/main/res/values-it/strings.xml"
TEXTO_TECNICO	615bdf6b4b61945caf17d5ec08765d3708788005	"app/src/main/res/values-pt-rBR/strings.xml"
TEXTO_TECNICO	6c4ab7fe35c8bff8b1b0f92f1ef48233023c50b4	"app/src/main/res/values-v31/styles.xml"
TEXTO_TECNICO	63a7b849e3e6738ffb1dc24ad1cc7fe6bc2d7aba	"app/src/main/res/values/colors.xml"
TEXTO_TECNICO	83e8f97aba5d5e6b88c04ed6d55e53b26a4c9026	"app/src/main/res/values/ic_launcher_background.xml"
TEXTO_TECNICO	6b7517409976e2dc9d51b092dc53df8e034e901f	"app/src/main/res/values/strings.xml"
TEXTO_TECNICO	9436111418b5f5af2154bd3f3936b347f076df7a	"app/src/main/res/values/styles.xml"
TEXTO_TECNICO	2e49a51b24ee603d13deffb50da657d986e239d7	"app/src/test/kotlin/com/skydoves/pokedex/DetailViewModelTest.kt"
TEXTO_TECNICO	f630448632d677eb6393478c06d4b8899d6fa73d	"app/src/test/kotlin/com/skydoves/pokedex/MainViewModelTest.kt"
OTRO	42afabfd2abebf31384ca7797186a27a4b7dbee8	"benchmark/.gitignore"
TEXTO_TECNICO	56e6b5c2431b51ed6b0d683b092503c400098192	"benchmark/build.gradle.kts"
TEXTO_TECNICO	222a2370b7edd466936045a30cbdc47072b81ce1	"benchmark/src/main/AndroidManifest.xml"
TEXTO_TECNICO	6791aebd1da919971e1aa4440014f0f0ed6df6c0	"benchmark/src/main/kotlin/com/github/skydoves/benchmark/BaselineProfileGenerator.kt"
TEXTO_TECNICO	a708320c4c94b23c2b2ca60c1aa10adbf4fd26b6	"benchmark/src/main/kotlin/com/github/skydoves/benchmark/StartupBenchmark.kt"
TEXTO_TECNICO	c6f3aaa942714df841dde3423fb2aff01988512e	"build.gradle.kts"
TEXTO_TECNICO	b22ed732fde2c58435af164a217e9754d961fc6b	"buildSrc/build.gradle.kts"
TEXTO_TECNICO	29727ac69e4af1aa0655df51539be96f01440d7f	"buildSrc/src/main/kotlin/com/skydoves/pokedex/Configuration.kt"
OTRO	42afabfd2abebf31384ca7797186a27a4b7dbee8	"core-data/.gitignore"
TEXTO_TECNICO	07195b34e7a0bd48d7b7e9c71b6d086ecf7cd7c7	"core-data/build.gradle.kts"
TEXTO_TECNICO	7cfd5ad0b060beadb691b4348033839ff6f12ab2	"core-data/src/main/AndroidManifest.xml"
TEXTO_TECNICO	eab23ae21acbf7edaf4581c38d0d0a3cd72c8163	"core-data/src/main/kotlin/com/skydoves/core/data/di/DataModule.kt"
TEXTO_TECNICO	434551aa0cbe665f7b1c3be749122e543d5b1e31	"core-data/src/main/kotlin/com/skydoves/core/data/repository/DetailRepository.kt"
TEXTO_TECNICO	227f7029d3f306d2b68b607b2cd97d14ba1c9364	"core-data/src/main/kotlin/com/skydoves/core/data/repository/DetailRepositoryImpl.kt"
TEXTO_TECNICO	f3dbbdd766e5b57a9c4076d96a814b23bba4ad21	"core-data/src/main/kotlin/com/skydoves/core/data/repository/MainRepository.kt"
TEXTO_TECNICO	838b23d8f1543c78e838291de9aec63e4ae5e2d8	"core-data/src/main/kotlin/com/skydoves/core/data/repository/MainRepositoryImpl.kt"
TEXTO_TECNICO	fed9b5175d9a636ba97f08e4f8d2f12503a10ae2	"core-data/src/test/kotlin/com/skydoves/core/data/DetailRepositoryTest.kt"
TEXTO_TECNICO	ca0e46634f4d48595551379648c0d8039b38d7ed	"core-data/src/test/kotlin/com/skydoves/core/data/MainRepositoryImplTest.kt"
OTRO	42afabfd2abebf31384ca7797186a27a4b7dbee8	"core-database/.gitignore"
TEXTO_TECNICO	8b5a80e102677ae918ef2597fa4f121ebe89252f	"core-database/build.gradle.kts"
TEXTO_TECNICO	1068702802bf71bfc3baf7e7527882d815ded325	"core-database/schemas/com.skydoves.pokedex.core.database.PokedexDatabase/1.json"
TEXTO_TECNICO	f42f9e6a862d0f6c4ce337506d833c9b14de634b	"core-database/schemas/com.skydoves.pokedex.core.database.PokedexDatabase/2.json"
TEXTO_TECNICO	7cfd5ad0b060beadb691b4348033839ff6f12ab2	"core-database/src/main/AndroidManifest.xml"
TEXTO_TECNICO	6921fb5b73258bb7b309f9b319d38d37408d8ee2	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/PokedexDatabase.kt"
TEXTO_TECNICO	d4f63bf796ceb420d5add0b04f160a9659a39a0e	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/PokemonDao.kt"
TEXTO_TECNICO	869a28bd06e0f4c87d2bc95b255d09d70bbced4d	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/PokemonInfoDao.kt"
TEXTO_TECNICO	5ae89c41f0a9f1db7a6b4243afc7c513342080ed	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/TypeResponseConverter.kt"
TEXTO_TECNICO	68ff9df27d094180571739a0599401515e9feaaa	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/di/DatabaseModule.kt"
TEXTO_TECNICO	e1675031309696bdfe62d2a2acd36f648122afef	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/entitiy/PokemonEntity.kt"
TEXTO_TECNICO	cb031f377a29ed09be3497bf5ea343318aff8a4a	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/entitiy/PokemonInfoEntity.kt"
TEXTO_TECNICO	5d5568333f0af3d25dec7d86d8562200fcfa95c9	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/entitiy/mapper/EntityMapper.kt"
TEXTO_TECNICO	76760a3c48b2e903f7204487beb1e1894cef57c9	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/entitiy/mapper/PokemonEntityMapper.kt"
TEXTO_TECNICO	e3e99216e83c56819ab6fb5a0a281ee06a11a5f5	"core-database/src/main/kotlin/com/skydoves/pokedex/core/database/entitiy/mapper/PokemonInfoEntityMapper.kt"
TEXTO_TECNICO	eed8a5377ef2e1bc3ffa5002099847aaf1876b38	"core-database/src/test/kotlin/com/skydoves/pokedex/core/database/LocalDatabase.kt"
TEXTO_TECNICO	8e46e67fab8de0261e8d422fc3e3eaead304cdb6	"core-database/src/test/kotlin/com/skydoves/pokedex/core/database/PokemonDaoTest.kt"
OTRO	42afabfd2abebf31384ca7797186a27a4b7dbee8	"core-model/.gitignore"
TEXTO_TECNICO	b9a448ec44a40cc74ea2b9d357ba48e1144740ab	"core-model/build.gradle.kts"
TEXTO_TECNICO	7cfd5ad0b060beadb691b4348033839ff6f12ab2	"core-model/src/main/AndroidManifest.xml"
TEXTO_TECNICO	03d4dd616901a5440cae93f235642a801dfcdc7d	"core-model/src/main/kotlin/com/skydoves/pokedex/core/model/Pokemon.kt"
TEXTO_TECNICO	fdef86e65647ccb52d5a6369f712615840729ef2	"core-model/src/main/kotlin/com/skydoves/pokedex/core/model/PokemonInfo.kt"
OTRO	42afabfd2abebf31384ca7797186a27a4b7dbee8	"core-network/.gitignore"
TEXTO_TECNICO	f7463aea3416d5e4695469edec031448144a8a17	"core-network/build.gradle.kts"
TEXTO_TECNICO	7cfd5ad0b060beadb691b4348033839ff6f12ab2	"core-network/src/main/AndroidManifest.xml"
TEXTO_TECNICO	922ec9f020ae210be8b70896d513e19472d66bd6	"core-network/src/main/kotlin/com/skydoves/pokedex/core/network/PokedexAppDispatchers.kt"
TEXTO_TECNICO	570278389d19e4cc9fde1b96e16796c25b4a31d7	"core-network/src/main/kotlin/com/skydoves/pokedex/core/network/di/DispatchersModule.kt"
TEXTO_TECNICO	e9ef6a5341a4347b942f1709049a746b1b2bac92	"core-network/src/main/kotlin/com/skydoves/pokedex/core/network/di/NetworkModule.kt"
TEXTO_TECNICO	1c50a0c3cac7f4207624aa14ea427aa803e89b8d	"core-network/src/main/kotlin/com/skydoves/pokedex/core/network/interceptor/HttpRequestInterceptor.kt"
TEXTO_TECNICO	872da40b64d5aac7dc20302267f9b31d6d0554e2	"core-network/src/main/kotlin/com/skydoves/pokedex/core/network/model/PokemonErrorResponse.kt"
TEXTO_TECNICO	6760a948b7883dc5efef616b78f272a4805af7a0	"core-network/src/main/kotlin/com/skydoves/pokedex/core/network/model/PokemonResponse.kt"
TEXTO_TECNICO	fca6a8b3755cd8842df3d43e68ff1e9a3d376105	"core-network/src/main/kotlin/com/skydoves/pokedex/core/network/model/mapper/ErrorResponseMapper.kt"
TEXTO_TECNICO	6eb349a1f8ab7b51def4ed9dc3f2606a6cf8b0e2	"core-network/src/main/kotlin/com/skydoves/pokedex/core/network/service/PokedexClient.kt"
TEXTO_TECNICO	2e59f4d049f620708a3056c328cad73a5fc0464a	"core-network/src/main/kotlin/com/skydoves/pokedex/core/network/service/PokedexService.kt"
TEXTO_TECNICO	b2d916eaa3ab66fe67f5d1c8f40169570a0e79cc	"core-network/src/test/kotlin/com/skydoves/pokedex/core/network/ApiAbstract.kt"
TEXTO_TECNICO	49e568978cb55653236b3ff22ff4e382de0e0a61	"core-network/src/test/kotlin/com/skydoves/pokedex/core/network/ApiResponseTest.kt"
TEXTO_TECNICO	36e5b1e57f9712cf63817410f94f34aa45c702f7	"core-network/src/test/kotlin/com/skydoves/pokedex/core/network/PokedexServiceTest.kt"
TEXTO_TECNICO	d13abd38a01ca98cbf798dbbcf85c5f1fe77ca7f	"core-network/src/test/resources/api-response/Bulbasaur.json"
TEXTO_TECNICO	8693ab6efa66d46c4c3bf2230915826e7ec7daae	"core-network/src/test/resources/api-response/PokemonResponse.json"
OTRO	42afabfd2abebf31384ca7797186a27a4b7dbee8	"core-test/.gitignore"
TEXTO_TECNICO	eafa9aa11002065279b8a3e957db66491298cfe4	"core-test/build.gradle.kts"
TEXTO_TECNICO	7cfd5ad0b060beadb691b4348033839ff6f12ab2	"core-test/src/main/AndroidManifest.xml"
TEXTO_TECNICO	fbe3742d2a44c6b896345b15048776598a0ed8b9	"core-test/src/main/kotlin/com/skydoves/pokedex/core/test/MainCoroutinesRule.kt"
TEXTO_TECNICO	de5bd5184719415265f0f83bdcbf2d0ebe668480	"core-test/src/main/kotlin/com/skydoves/pokedex/core/test/MockUtil.kt"
RECURSO_O_GENERADO	f8f3cc789dfa164ca7bc3135ad48de19f181d2dd	"figure/figure0.png"
RECURSO_O_GENERADO	ac0c28fdff3682af76d62093c25b99f302b4312b	"figure/figure1.png"
RECURSO_O_GENERADO	7ff8993234f898eda19f4915831371ea8b9b5916	"figure/figure2.png"
RECURSO_O_GENERADO	bbb557fa6f194826d648cf15d4377b626264e07e	"figure/figure3.png"
RECURSO_O_GENERADO	76f363300a8ab373c67e6d71cf6a87d06fd30370	"figure/figure4.png"
TEXTO_TECNICO	3434f35b8061d215f9557ebd3f810d06568db5fb	"gradle.properties"
TEXTO_TECNICO	fc48767e4a78c98e8e51d2f6b3f54fadc00b7a5e	"gradle/libs.versions.toml"
RECURSO_O_GENERADO	249e5832f090a2944b7473328c07c9755baa3196	"gradle/wrapper/gradle-wrapper.jar"
TEXTO_TECNICO	f42e62f3724e4dbff8e66f6f2d488aeaa02ded84	"gradle/wrapper/gradle-wrapper.properties"
OTRO	a69d9cb6c20655813e44515156e7253a2a239138	"gradlew"
TEXTO_TECNICO	53a6b238d414d91c30c5644c82393d27416fbbe6	"gradlew.bat"
RECURSO_O_GENERADO	f07da1b0813c46f3fb87b9bf00f6e1977a6a272f	"previews/preview.gif"
RECURSO_O_GENERADO	243e3be2e5ed21ee910f551d953322bdc0f4fd4e	"previews/screenshot.png"
TEXTO_TECNICO	ab3d583c55146683683e0a19dbd4a5aeee896a6d	"settings.gradle.kts"
TEXTO_TECNICO	0956621878bce32296e897182a6abffaa3878c36	"spotless/spotless.license.kt"
TEXTO_TECNICO	21dd81bdd383cf42e498f126d69105eebfb4c2d9	"spotless/spotless.license.xml"
```
</details>
