# UniGraoVerso

## Realizado

- configurar todo para que empiece a funcionar
- tiempo considerable dedicado a ver dónde poner cada cosa
- código auxiliar para rellenar las tablas de la base de datos con datos iniciales
- realizadas todas las clases de la carpeta dao/
- modificados los métodos con TODO, la mayoría en UniGraoVerseController y alguno en PlayViewController
- método stop() en UniGraoVerse para llamar al cierre del EMF al cerrar la aplicación
- algún otro cambio en otras clases o métodos
- he quitado solarSystems de UniGraoVerseController, para evitar su mantenimiento en paralelo al de la base de datos

## Dificultades

- configurar todo para que empiece a funcionar
- entender el código inicial
- saber qué es responsabilidad de quién
- lo que tiene que ir en el controlador, lo que tiene que ir en el modelo, lo que tiene que ir en el DAO
- cuántas clases DAO tiene que haber
- quién llama a quién
- sincronizar el mundo de los objetos y el mundo de los registros en la base de datos
- sincronizar los cambios en la clase padre y los cambios en la clase hija
- entender la relación entre la clase padre y la clase hija, y las referencias mutuas
- el lazy loading da muchos problemas: que cuando se carga el solarSystem, no se cargan en el momento los planet, y no se pueden cargar después de cerrar el EM