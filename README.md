# ProyectoFinalPOO - Integración POO (Abstracción, Herencia, Polimorfismo, Encapsulación, Modularidad)

Este proyecto es la versión **integrada** que demuestra explícitamente los principios de POO aplicados al código real.

## ¿Qué se agregó y dónde se demuestra cada principio?

- **Abstracción**: las clases `modelo.Estudiante` y `modelo.Curso` representan entidades reales con atributos esenciales. (ver `src/main/java/modelo`)
- **Encapsulación**: atributos `private`/`protected` con getters y setters. (ver `Estudiante.java`, `Curso.java`)
- **Herencia**: `modelo.EntidadBase` es la clase padre; `Estudiante` y `Curso` extienden `EntidadBase`. (ver `EntidadBase.java`)
- **Polimorfismo**: el método abstracto `getTipo()` en `EntidadBase` es implementado por cada subclase; la utilidad `util.POOExplainer` muestra la resolución dinámica del método. (ver `util/POOExplainer.java`)
- **Modularidad**: estructura separada en paquetes: `modelo`, `persistencia`, `controlador`, `vista`, `util`.

## Archivos importantes
- `src/main/java/modelo/EntidadBase.java`
- `src/main/java/modelo/Estudiante.java`
- `src/main/java/modelo/Curso.java`
- `src/main/java/persistencia/*` (DAOs y Database)
- `src/main/java/vista/*` (Swing panels)
- `src/main/java/util/POOExplainer.java` (demostración de polimorfismo)

## Recursos / capturas (subidas junto al proyecto)
- Captura 1: /mnt/data/ProyectoFinalPOO_poo_integrated/resources/263f464c-3bbc-49bc-baa2-5e0d777c72b1.png
- Captura 2: /mnt/data/ProyectoFinalPOO_poo_integrated/resources/faf6307a-032c-42f0-aa8c-fee2e3248590.png

## Cómo importar en Eclipse
1. Descomprimir el ZIP.
2. `File > Import... > Maven > Existing Maven Projects` y seleccionar la carpeta del proyecto.
3. Ejecutar `app.Main` o `mvn clean package` y luego `java -jar target/ProyectoFinalPOO-1.0-SNAPSHOT.jar`.

## Notas
La base de datos `estudiantes.db` se crea automáticamente la primera vez que se ejecuta la aplicación.
