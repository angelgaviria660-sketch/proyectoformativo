# Comidas Rápidas La 37 — Sistema de Gestión de Pedidos e Inventario

Sistema web desarrollado como proyecto formativo (ADSO - SENA) para digitalizar y optimizar la toma y gestión de pedidos, el seguimiento de estados en cocina, el control automático de inventario y la generación de reportes diarios de ventas para **Comidas Rápidas La 37**.

---

## Contexto y Objetivos del Proyecto
* **Problema:** Gestión manual de pedidos y control de insumos propenso a demoras, errores de comunicación entre caja/cocina y desabastecimiento imprevisto.
* **Solución:** Plataforma web centralizada con roles diferenciados (`cliente` y `administrador`), trazabilidad de estados de pedido, alertas de stock mínimo y reportes consolidados por fecha.

---

## Arquitectura y Tecnologías
* **Lenguaje:** Java 21
* **Framework Backend:** Spring Boot (Spring Web, Spring Data JPA, Validation)
* **Motor de Plantillas / Frontend:** Thymeleaf, HTML5, CSS3
* **Base de Datos:** PostgreSQL
* **Control de Versiones de BD:** Flyway Migration (`db/migration`)
* **Gestión de Proyecto:** Git & GitHub (Issues, Milestones `E4a`/`E4b`, Projects Board y Branch Rulesets)

---

## Reparto de Módulos (Equipo de 4 Integrantes)

| Módulo | Responsable | Requisitos (RF) | Tablas / Entidades | Vistas / Rutas principales |
| :--- | :--- | :--- | :--- | :--- |
| **Común y Usuarios / Acceso** | Daniel Gaviria *(Líder Técnico)* | `RF001`, `RF002`, `RF003` | `usuarios` | `/`, `/usuarios/registro`, `/usuarios/login`, `/usuarios/recuperar` |
| **Pedidos y Estado** | Integrante 2 *(Reemplazar nombre)* | `RF004`, `RF005` | `pedidos`, `detalle_pedido` | `/pedidos`, `/pedidos/nuevo`, `/pedidos/{id}/estado` |
| **Inventario y Stock** | Integrante 3 *(Reemplazar nombre)* | `RF007`, `RF008` | `ingredientes` | `/inventario`, `/inventario/nuevo` |
| **Reportes de Ventas** | Integrante 4 *(Reemplazar nombre)* | `RF006` | `reporte_venta` | `/reportes`, `/reportes/generar` |

---

## Estructura del Proyecto

```text
comidas-rapidas-la-37/
├── src/
│   ├── main/
│   │   ├── java/co/edu/sena/adso/la37/
│   │   │   ├── config/          # Configuraciones generales
│   │   │   ├── controlador/     # Controladores MVC (Web)
│   │   │   ├── dto/             # Objetos de transferencia de datos
│   │   │   ├── modelo/          # Entidades JPA
│   │   │   ├── repositorio/     # Interfaces Spring Data JPA
│   │   │   └── servicio/        # Lógica de negocio
│   │   └── resources/
│   │       ├── db/migration/    # Scripts SQL versionados (Flyway)
│   │       ├── static/css/      # Hojas de estilo globales
│   │       ├── templates/       # Vistas Thymeleaf por módulo
│   │       └── application.properties
├── .env.example                 # Plantilla de variables de entorno
├── .gitignore                   # Archivos ignorados por Git
├── pom.xml                      # Dependencias Maven
└── README.md                    # Documentación principal del repositorio
