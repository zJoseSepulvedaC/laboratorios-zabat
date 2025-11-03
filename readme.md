#  Microservicio: Laboratorios Zabat

## 📋 Descripción general
Segundo microservicio del proyecto **Gestión de Laboratorios y Resultados de Análisis**.  
Desarrollado con **Spring Boot 3.5.7** y **Oracle Database (Autonomous DB con Wallet)**.  

Su función es administrar **laboratorios clínicos** y las **órdenes de análisis** asociadas a usuarios del sistema.

---

## ⚙️ Tecnologías utilizadas
- **Java 17**
- **Spring Boot 3.5.7**
  - Spring Web  
  - Spring Data JPA  
  - Spring Validation  
- **Oracle Database (Autonomous DB con Wallet)**
- **Maven 3.9+**
- **Postman** (para pruebas REST)
- **Lombok** (reducción de código boilerplate)
- **HikariCP** (pool de conexiones)

---

##  Estructura del proyecto

src/main/java/com/zabat/laboratorios_zabat
├── controller/ # Controladores REST (LabsController)
├── entity/ # Entidades JPA (Laboratorio, OrdenAnalisis)
├── repository/ # Repositorios JPA
├── service/ # Lógica de negocio (LabsService)
└── LaboratoriosZabatApplication.java

Modelo relacional

Laboratorio (1) ────< OrdenAnalisis (N)

Tabla	Descripción	Campos principales
LABORATORIO	Datos de laboratorios clínicos	ID, NOMBRE, DIRECCION, TELEFONO, ESPECIALIDADES
ORDEN_ANALISIS	Órdenes creadas por usuarios	ID, LABORATORIO_ID, USUARIO_ID, TIPO_ANALISIS, ESTADO

Laboratorios
Método	Endpoint	Descripción
GET	/api/laboratorios	Lista todos los laboratorios
GET	/api/laboratorios/{id}	Obtiene un laboratorio por ID
POST	/api/laboratorios	Crea un nuevo laboratorio
PUT	/api/laboratorios/{id}	Actualiza un laboratorio existente
DELETE	/api/laboratorios/{id}	Elimina un laboratorio

Órdenes de Análisis
Método	Endpoint	Descripción
GET	/api/ordenes	Lista todas las órdenes
GET	/api/ordenes/{id}	Obtiene una orden por ID
POST	/api/ordenes	Crea una nueva orden
PUT	/api/ordenes/{id}	Actualiza una orden existente
DELETE	/api/ordenes/{id}	Elimina una orden
GET	/api/usuarios/{usuarioId}/ordenes	Lista órdenes por usuario
GET	/api/laboratorios/{labId}/ordenes	Lista órdenes por laboratorio



!! EJECUTAR EL PROYECTO!!

mvn clean spring-boot:run

mvn clean package
java -jar target/laboratorios-zabat-0.0.1-SNAPSHOT.jar


Autor

Zabat — Desarrollo Full Stack 3 (Bimestre 4)
Universidad | Microservicio Laboratorios Zabat 2025