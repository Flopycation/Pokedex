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
