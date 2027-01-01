# AEAL: Agenda de Eventos Académicos Leonesa

Aplicación de escritorio para que profesores y alumnos organicen exámenes,
trabajos, prácticas y eventos personales. Práctica final de Ingeniería del
Software I, curso 2026/2027.

**Autor:** Ignacio Alonso Perteguer

## Tecnologías

- Java 17 y Swing para la interfaz
- MySQL 8.4 en Docker para la base de datos
- Maven para compilar

## Puesta en marcha

Hace falta tener instalados un JDK 17 o superior, Maven y Docker Desktop.

1. Copia `.env.example` como `.env` y cambia las contraseñas.
2. Arranca la base de datos: `docker compose up -d`
3. Arranca la aplicación: `mvn compile exec:java`

Para parar la base de datos sin perder los datos: `docker compose down`

Para ejecutar las pruebas: `mvn test`. Las que usan la base de datos se omiten si
Docker no está en marcha.

### Datos de ejemplo

La primera vez que se crea la base de datos se cargan los scripts de `sql/`.
Para volver a los datos de ejemplo, **borrando todo lo demás**:
`docker compose down -v` y después `docker compose up -d`.

| Usuario | Rol |
|---|---|
| `admin` | Administrador |
| `marta`, `javier` | Profesor |
| `lucia`, `carlos`, `elena` | Alumno |

Todos usan la contraseña `leon2026`. Son cuentas ficticias, solo para pruebas.


## Arquitectura

La aplicación sigue el patrón Modelo-Vista-Controlador. Paquetes previstos
dentro de `es.unileon.aeal`:

| Paquete | Responsabilidad |
|---|---|
| `modelo` | Usuarios, eventos, asignaturas y calificaciones |
| `vista` | Ventanas y formularios |
| `controlador` | Recibe las acciones de las vistas y llama a los servicios |
| `servicio` | Reglas de la aplicación y permisos por rol |
| `persistencia` | Acceso a la base de datos |

## Estado

- [x] Estructura del proyecto
- [x] Base de datos
- [x] UC1. Iniciar sesión
- [ ] UC2. Consultar agenda
- [ ] UC3. Crear evento académico
- [ ] UC4. Crear evento personal extracurricular
- [ ] UC5. Asignar calificación a evento académico
- [ ] UC6. Gestionar usuarios
- [ ] UC7. Modificar evento
- [ ] UC8. Eliminar evento

## Documentación

Las diferencias entre los documentos iniciales y lo implementado se recogen en
[docs/CAMBIOS_DISENO.md](docs/CAMBIOS_DISENO.md).
- [Modelo de dominio](docs/Diagramas/modelo_dominio.pdf)
- [Secuencia de diseño de UC1](docs/Diagramas/diseño_uc1_iniciar_sesion.pdf)
