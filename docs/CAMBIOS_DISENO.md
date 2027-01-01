# Registro de cambios respecto al diseño inicial

Recoge cada diferencia entre los documentos iniciales (especificación IEEE 830,
casos de uso, diagramas de secuencia y diagrama de clases) y la aplicación.

**Estado del código:** *Pendiente* (decidido, sin programar), *En la
base de datos* (hecho en las tablas, falta en Java), *En curso* o *Hecho*.
**Documento:** indica si el documento original ya se ha corregido.

## Cambios de diseño

| Nº | Fecha | Documento original | Qué decía | Qué se hace ahora | Motivo | Código | Documento |
|---|---|---|---|---|---|---|---|
| C01 | 27/12/2026 | IEEE 3.1.2 y 3.1.4 | La aplicación y la base de datos van en contenedores | Solo la base de datos va en Docker; la aplicación se ejecuta en el ordenador | Una interfaz de escritorio dentro de un contenedor necesita configuración gráfica adicional en cada equipo | Hecho | Sin corregir |
| C02 | 27/12/2026 | Diagrama de clases | `Evento` tiene `numero` e `informacion` | Se añaden `titulo`, `descripcion`, `fechaInicio` y `fechaFin`, en lugar de `informacion` | Una agenda necesita fechas para ordenar y mostrar los eventos | Hecho | Sin corregir |
| C03 | 27/12/2026 | Diagrama de clases | No aparecen vistas ni controladores | Se añaden los paquetes `vista` y `controlador` | El enunciado exige el patrón MVC | En curso | Sin corregir |
| C04 | 27/12/2026 | Diagrama de clases | `Usuario`, `Profesor` y `Administrador` dependen de los gestores | Son los controladores quienes llaman a los gestores | En MVC el modelo no debe conocer a las capas superiores | En curso | Sin corregir |
| C05 | 27/12/2026 | Diagrama de clases | Solo `Profesor` crea eventos académicos y califica | También puede hacerlo `Administrador` | Lo exige REQ05 | Pendiente | Sin corregir |
| C06 | 27/12/2026 | Diagrama de clases | No existe `Asignatura` | Se añade `Asignatura`, asociada a los eventos académicos | Organiza los eventos y asegura el mínimo de tres tablas relacionadas | Hecho | Sin corregir |
| C07 | 27/12/2026 | Diagrama de clases | `Calificacion.valor` es `String` | Pasa a ser numérico, de 0 a 10 | Permite validar la nota y calcular medias | Hecho | Sin corregir |
| C08 | 27/12/2026 | Diagrama de clases | Atributos `publico` y `privado` | Se eliminan | La subclase del evento ya indica si es público o privado | Hecho | Sin corregir |
| C09 | 27/12/2026 | Diagrama de clases | `Agenda` y `Evento` tienen relación 1 a 0..* | Pasa a ser de muchos a muchos | Un evento público aparece en la agenda de todos los usuarios | Pendiente | Sin corregir |
| C10 | 27/12/2026 | Casos de uso y diagrama de clases | No se contempla modificar ni eliminar eventos | Se añaden UC7 (modificar) y UC8 (eliminar) | El enunciado exige modificación y baja | Pendiente | Sin corregir |
| C11 | 27/12/2026 | Diagrama de clases | `eliminarUsuario()` sin detallar el tipo de borrado | Usuarios y eventos se desactivan, no se borran | El enunciado valora el borrado lógico y así no se pierden las notas | En la base de datos | Sin corregir |
| C12 | 27/12/2026 | Diagrama de clases | `contraseña: String` | Se guarda solo el resumen BCrypt, como `contrasenaHash` | Seguridad: la contraseña nunca queda legible en la base de datos | Hecho | Sin corregir |
| C13 | 27/12/2026 | Diagrama de secuencia UC5 | El usuario solo selecciona el evento | Elige evento y alumno, e introduce la nota | La nota es distinta para cada alumno | Pendiente | Sin corregir |
| C14 | 28/12/2026 | Diagrama de clases | `Agenda` es una clase relacionada con `Evento` | `Agenda` no tiene tabla ni aparece en el modelo de dominio | No guarda datos propios: se calcula consultando los eventos visibles para cada usuario | En la base de datos | Sin corregir |
| C15 | 28/12/2026 | Diagrama de clases | `EventoAcadémico` y `EventoExtracurricular` heredan de `Evento`, sin indicar cómo se guardan | Una sola tabla `evento` con una columna `tipo` | Comparten casi todos los atributos y la agenda los lee juntos con una única consulta | En la base de datos | No necesita corrección |
| C16 | 28/12/2026 | Diagrama de clases | `rol` es un atributo de `Usuario` | Los roles están en una tabla `rol` relacionada con `usuario` | Evita repetir texto y errores al escribir el rol | Hecho | Sin corregir |
| C17 | 29/12/2026 | Diagrama de clases | `Evento` tiene `obtenerInformacion()` y `consultar()`, y `EventoExtracurricular`, `comprobarPropietario()` | Se sustituyen por métodos `get` y por `esVisiblePara(usuario)`, que cada subclase resuelve a su manera | La agenda trata igual todos los eventos, sin preguntar de qué tipo son (polimorfismo) | Hecho | Sin corregir |
| C18 | 29/12/2026 | Diagrama de clases | `Usuario` y sus subclases tienen las acciones (`iniciarSesion()`, `crearEventoAcadémico()`...) | Solo indican sus permisos: `puedeGestionarEventosAcademicos()` y `puedeGestionarUsuarios()` | Las acciones corresponden a los gestores; es consecuencia de C04 | Hecho | Sin corregir |
| C19 | 29/12/2026 | Diagrama de clases | `EventoAcadémico`, `Calificación`, `contraseña` | En el código, `EventoAcademico`, `Calificacion`, `contrasenaHash` | Las tildes y la ñ en nombres de ficheros y clases dan problemas entre sistemas | Hecho | No necesita corrección |
| C20 | 30/12/2026 | Diagrama de clases | Una sola clase `RepositorioSQL` para usuarios y eventos | Un repositorio por tema, empezando por `RepositorioUsuarios`; `eliminarUsuario()` pasa a llamarse `darDeBaja()` | Una única clase con todo el SQL sería muy larga; así cada una tiene una sola responsabilidad | En curso | Sin corregir |
| C21 | 01/01/2027 | Caso de uso UC1 | No especifica el texto del aviso cuando falla el acceso | Siempre "Usuario o contraseña incorrectos.", sin decir cuál de los dos falla; el motivo exacto solo va al fichero de fallos (RNF01) | Decir que el usuario no existe ayudaría a averiguar qué cuentas hay | Hecho | Sin corregir |
| C22 | 01/01/2027 | Casos de uso | No se contempla cerrar sesión | La ventana principal tiene un botón "Cerrar sesión" | Permite cambiar de usuario sin cerrar la aplicación | Hecho | Sin corregir |

## Erratas de los documentos

No afectan al código.

| Documento | Errata | Corrección |
|---|---|---|
| Casos de uso | Se cita RF05 al hablar de permisos | Los permisos están en REQ05; RF05 es el formato `nombre_rol` |
| Casos de uso | Los pasos de UC3 a UC6 se numeran del 5 al 23 | Cada caso de uso empieza en 1 |
| IEEE, introducción | Se cita el estándar "380 1998" | Es el IEEE 830-1998 |
| Diagrama de clases | `obtenerEventosVisbles` | `obtenerEventosVisibles` |
| Diagrama de clases | `actualizarEvento()` sin visibilidad | `+actualizarEvento()` |
| Diagrama de clases | "solicita eventos" en la flecha a `GestorAutenticacion` | Corresponde a la flecha de `Agenda` a `GestorEventos` |
| Diagrama de secuencia UC3 | "Confirma creación de elemento público" | "Confirma creación de evento público" |
| Diagrama de secuencia UC4 | No se introducen los datos del evento | Añadir "e introduce datos" |
| Diagrama de secuencia UC6 | "Confirma asignación de administración" | "Confirma operación" |
