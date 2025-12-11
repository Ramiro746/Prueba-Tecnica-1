# 🚗 Sistema de Gestión de Inventario de Coches

Sistema web completo para la gestión de inventario de vehículos, desarrollado con Spring Boot, Vue.js y PostgreSQL.

## 📋 Tabla de Contenidos

- [Características](#características)
- [Tecnologías Utilizadas](#tecnologías-utilizadas)
- [Requisitos Previos](#requisitos-previos)
- [Instalación y Configuración](#instalación-y-configuración)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [API Endpoints](#api-endpoints)
- [Funcionalidades Implementadas](#funcionalidades-implementadas)
- [Próximas Mejoras](#próximas-mejoras)

## ✨ Características

- ✅ CRUD completo de coches y marcas
- ✅ Interfaz de usuario intuitiva y responsive
- ✅ API REST con arquitectura por capas
- ✅ Base de datos relacional normalizada
- ✅ Validaciones en backend y frontend
- ✅ Manejo de errores robusto
- 🔄 Paginación (en desarrollo)
- 🔄 Filtros avanzados (en desarrollo)

## 🛠️ Tecnologías Utilizadas

### Backend
- **Java 17+**
- **Spring Boot 3.x**
  - Spring Data JPA
  - Spring Web
  - Spring Validation
- **PostgreSQL** - Base de datos relacional
- **Maven** - Gestión de dependencias

### Frontend
- **Vue.js 3** (Composition API)
- **JavaScript ES6+**
- **CSS3**

## 📦 Requisitos Previos

Asegúrate de tener instalado:

- Java JDK 17 o superior
- Node.js 16+ y npm
- PostgreSQL 12+
- Maven 3.6+
- Git

## 🚀 Instalación y Configuración

### 1. Clonar el Repositorio

```bash
git clone https://github.com/Ramiro746/Prueba-Tecnica-1.git
cd Prueba-Tecnica-1
```

### 2. Configurar la Base de Datos

#### Crear la base de datos en PostgreSQL:

```sql
CREATE DATABASE coches_db;
```

#### Configurar las credenciales en `application.properties`:

```properties
# src/main/resources/application.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/coches_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

### 3. Ejecutar el Backend

```bash
# Desde la raíz del proyecto backend
mvn clean install
mvn spring-boot:run
```

El servidor estará disponible en: `http://localhost:8080`

### 4. Ejecutar el Frontend

```bash
# Navegar a la carpeta del frontend
cd frontend

# Instalar dependencias
npm install

# Ejecutar en modo desarrollo
npm run dev
```

La aplicación estará disponible en: `http://localhost:5173` (o el puerto que indique Vite)

## 📁 Estructura del Proyecto

```
gestion-coches/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/tuempresa/coches/
│   │   │   │   ├── controller/     # Controladores REST
│   │   │   │   ├── model/          # Entidades JPA
│   │   │   │   ├── repository/     # Repositorios Spring Data
│   │   │   │   ├── service/        # Lógica de negocio
│   │   │   │   └── Application.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   └── pom.xml
│
└── frontend/
    ├── src/
    │   ├── components/
    │   │   └── CochesList.vue      # Componente principal
    │   ├── App.vue
    │   └── main.js
    ├── package.json
    └── vite.config.js
```

## 🔌 API Endpoints

### Coches

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/coches` | Obtener todos los coches |
| GET | `/coches/{id}` | Obtener un coche por ID |
| POST | `/coches` | Crear un nuevo coche |
| PUT | `/coches/{id}` | Actualizar un coche existente |
| DELETE | `/coches/{id}` | Eliminar un coche |

### Marcas

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/marcas` | Obtener todas las marcas |
| GET | `/marcas/{id}` | Obtener una marca por ID |
| POST | `/marcas` | Crear una nueva marca |
| PUT | `/marcas/{id}` | Actualizar una marca |
| DELETE | `/marcas/{id}` | Eliminar una marca |

### Ejemplos de Uso

#### Crear un Coche

```bash
POST http://localhost:8080/coches
Content-Type: application/json

{
  "modelo": "Corolla",
  "año": 2024,
  "precio": 25000.00,
  "color": "Blanco",
  "numPuertas": 4,
  "combustible": "Hibrido",
  "marcaId": 1
}
```

#### Crear una Marca

```bash
POST http://localhost:8080/marcas
Content-Type: application/json

{
  "nombre": "Toyota"
}
```

## 🎯 Funcionalidades Implementadas

### ✅ Completadas (Prioridad 1)

- [x] Base de datos relacional normalizada (PostgreSQL)
- [x] Entidades: Coche y Marca con relación correcta
- [x] API REST completa con CRUD
- [x] ORM con Spring Data JPA
- [x] Frontend con Vue.js 3
- [x] Interfaz para listar, agregar, editar y eliminar coches
- [x] Interfaz para agregar marcas
- [x] Sistema de modales para formularios
- [x] Validaciones en formularios
- [x] Manejo de errores con try-catch
- [x] Arquitectura por capas (Controller, Service, Repository)
- [x] Selección de marca mediante dropdown
- [x] Visualización del nombre de marca (en lugar del ID)

### 🔄 En Desarrollo

- [ ] Paginación de resultados
- [ ] Filtros por marca, precio, año
- [ ] Documentación de API (Swagger)
- [ ] Autenticación y autorización (JWT)

## 🎨 Capturas de Pantalla

*(Aquí puedes agregar capturas de pantalla de tu aplicación)*

## 🧪 Modelo de Datos

### Entidad Coche

```java
@Entity
public class Coche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String modelo;
    private Integer año;
    private Double precio;
    private String color;
    private Integer numPuertas;
    private String combustible;
    
    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;
}
```

### Entidad Marca

```java
@Entity
public class Marca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    
    @OneToMany(mappedBy = "marca")
    private List<Coche> coches;
}
```

## 🐛 Solución de Problemas

### Error de conexión a la base de datos

Verifica que:
- PostgreSQL esté ejecutándose
- Las credenciales en `application.properties` sean correctas
- La base de datos `coches_db` exista

### CORS en desarrollo

El backend está configurado para permitir peticiones desde `http://localhost:5173`. Si usas otro puerto, actualiza la configuración de CORS en el controlador.

### Puerto 8080 ya en uso

Cambia el puerto en `application.properties`:
```properties
server.port=8081
```



---

⭐️ Si este proyecto te fue útil, considera darle una estrella en GitHub
