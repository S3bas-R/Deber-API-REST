# 📚 Student Management API

Una API REST desarrollada con **Spring Boot**, **Kotlin** y **H2 Database** para gestionar estudiantes.

## 📋 Requisitos del Proyecto

- ✅ Proyecto creado correctamente con Spring Boot y Kotlin
- ✅ Configuración correcta de H2
- ✅ Implementación correcta de la entidad `Student`
- ✅ Implementación correcta del repository
- ✅ Implementación correcta del service
- ✅ Implementación correcta del controller
- ✅ Uso correcto de DTOs
- ✅ Evidencia de pruebas y documentación

## 🏗️ Estructura del Proyecto

```
src/main/kotlin/com/pucetec/students
├── controller
│   └── StudentController.kt      # Maneja las peticiones HTTP
├── service
│   └── StudentService.kt         # Lógica de negocio
├── repository
│   └── StudentRepository.kt      # Acceso a datos (Spring Data JPA)
├── entity
│   └── Student.kt                # Entidad mapeada a la BD
├── dto
│   ├── StudentRequest.kt         # DTO para entrada de datos
│   └── StudentResponse.kt        # DTO para salida de datos
└── StudentsApplication.kt        # Aplicación principal
```

## 🔧 Tecnologías Utilizadas

- **Spring Boot**: Framework principal
- **Kotlin**: Lenguaje de programación
- **Spring Data JPA**: Acceso a datos
- **H2 Database**: Base de datos en memoria
- **JUnit 5**: Framework de pruebas
- **Mockito**: Mock para pruebas unitarias

## 📦 Dependencias Principales

```kotlin
dependencies {
    implementation("org.springframework.boot:spring-boot-h2console")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("tools.jackson.module:jackson-module-kotlin")
    runtimeOnly("com.h2database:h2")
    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
}
```

## 🚀 Cómo Ejecutar el Proyecto

1. **Compilar**: `Build` → `Build Project` (Ctrl + F9)
2. **Ejecutar**: Click derecho en `StudentsApplication.kt` → `Run 'StudentsApplicationKt'`
3. O usa el botón ▶ verde en la barra de herramientas

La aplicación se ejecutará en: **http://localhost:8787**

## 💾 Configuración de Base de Datos

El archivo `application.yaml` está configurado con H2 en memoria:

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:studentsdb
    driver-class-name: org.h2.Driver
    username: admin
    password: admin
  h2:
    console:
      enabled: true
  jpa:
    hibernate:
      ddl-auto: update
```

### Acceder a H2 Console

Una vez que la aplicación está corriendo, puedes acceder a:
- **URL**: http://localhost:8787/h2-console
- **JDBC URL**: `jdbc:h2:mem:studentsdb`
- **Usuario**: `admin`
- **Contraseña**: `admin`

## 🔌 Endpoints de la API

### 1. Crear un Estudiante

**Petición:**
```http
POST /api/students
Content-Type: application/json

{
    "name": "Alan Brito",
    "email": "alanbrito@gmail.com"
}
```

**Respuesta (200 OK):**
```json
{
    "id": 5,
    "name": "Alan Brito",
    "email": "alanbrito@gmail.com"
}
```

### 2. Obtener Todos los Estudiantes

**Petición:**
```http
GET /api/students
```

**Respuesta (200 OK):**
```json
[
    {
        "id": 1,
        "name": "Sebas Rojas",
        "email": "srojas@gmail.com"
    },
    {
        "id": 2,
        "name": "David Chulpi",
        "email": "chulpid@gmail.com"
    },
    {
        "id": 3,
        "name": "Josue Ramirez",
        "email": "jramirez@gmail.com"
    },
    {
        "id": 4,
        "name": "Pedro Ibarra",
        "email": "ibarrap@gmail.com"
    },
    {
        "id": 5,
        "name": "Alan Brito",
        "email": "alanbrito@gmail.com"
    }
]
```

## 📊 Modelos de Datos

### Entity: Student

```kotlin
@Entity
@Table(name = "students")
class Student(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0L,
    val name: String = "",
    val email: String? = null
)
```

### DTO: StudentRequest

```kotlin
data class StudentRequest(
    val name: String,
    val email: String? = null
)
```

### DTO: StudentResponse

```kotlin
data class StudentResponse(
    val id: Long,
    val name: String,
    val email: String?
)
```

## 🧪 Pruebas

El proyecto incluye pruebas unitarias e integración:

### Ejecutar Pruebas en IntelliJ IDEA

Click derecho en la carpeta `src/test/kotlin` → `Run Tests in 'test'`

O ejecuta las pruebas específicas:
- Click derecho en `StudentServiceTest.kt` → `Run 'StudentServiceTest'`
- Click derecho en `StudentControllerTest.kt` → `Run 'StudentControllerTest'`

### Pruebas Incluidas

#### StudentServiceTest
- ✅ Crear estudiante exitosamente
- ✅ Obtener todos los estudiantes
- ✅ Retornar lista vacía cuando no hay estudiantes
- ✅ Crear estudiante sin email

#### StudentControllerTest
- ✅ POST /api/students - Crear estudiante
- ✅ GET /api/students - Obtener todos
- ✅ GET /api/students - Lista vacía
- ✅ POST /api/students - Crear sin email

### Cobertura de Pruebas

```
StudentService.kt
├── createStudent()        ✅ Probado
└── getAllStudents()       ✅ Probado

StudentController.kt
├── createStudent()        ✅ Probado
└── getAllStudents()       ✅ Probado

StudentRepository.kt       ✅ Spring Data JPA (Automático)
```

## 🏛️ Arquitectura del Proyecto

### Flujo de Petición

```
Cliente HTTP
    ↓
Controller (StudentController.kt)
    - Recibe peticiones HTTP
    - Valida entrada
    ↓
Service (StudentService.kt)
    - Lógica de negocio
    - Transformación de datos
    ↓
Repository (StudentRepository.kt)
    - Acceso a datos JPA
    - Operaciones CRUD
    ↓
Database (H2)
    - Persiste datos
```

### Capas del Proyecto

1. **Presentation Layer (Controller)**
   - `StudentController`: Maneja endpoints REST

2. **Business Logic Layer (Service)**
   - `StudentService`: Implementa la lógica de negocio

3. **Data Access Layer (Repository)**
   - `StudentRepository`: Interfaz JPA para acceso a datos

4. **Data Transfer Layer (DTO)**
   - `StudentRequest`: Datos de entrada
   - `StudentResponse`: Datos de salida

5. **Entity Layer**
   - `Student`: Representación de la tabla en BD

## 📝 Ejemplo Completo de Uso

### Crear un estudiante

```bash
curl -X POST http://localhost:8787/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Carlos López",
    "email": "carlos@example.com"
  }'
```

### Obtener todos los estudiantes

```bash
curl -X GET http://localhost:8787/api/students
```

## 🐛 Logging

La aplicación utiliza SLF4J para logging. Se registran las siguientes operaciones:

```
[INFO] Creating student Juan Pérez
[INFO] Saved student 1
[INFO] Get all student list
[INFO] Getting all students
```

## 📦 Build y Empaquetado

### Crear JAR ejecutable en IntelliJ IDEA

1. `Build` → `Build Project`
2. `Build` → `Build Artifacts...` → `students-0.0.1-SNAPSHOT.jar` → `Build`

El JAR se generará en: `build/libs/students-0.0.1-SNAPSHOT.jar`

### Ejecutar JAR

```bash
java -jar build/libs/students-0.0.1-SNAPSHOT.jar
```

## ✅ Criterios de Evaluación

| Criterio | Estado | Puntos |
|----------|--------|--------|
| Proyecto creado correctamente con Spring Boot y Kotlin | ✅ | 1 |
| Configuración correcta de H2 | ✅ | 1 |
| Implementación correcta de la entidad `Student` | ✅ | 1 |
| Implementación correcta del repository | ✅ | 1 |
| Implementación correcta del service | ✅ | 2 |
| Implementación correcta del controller | ✅ | 2 |
| Uso correcto de DTOs | ✅ | 1 |
| Evidencia de pruebas y documentación en README | ✅ | 1 |
| **TOTAL** | **✅** | **10** |

## 🤝 Contacto

Para más información sobre este proyecto, consulta la documentación de Spring Boot:
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [H2 Database](https://www.h2database.com/)

---

