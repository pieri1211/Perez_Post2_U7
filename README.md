# API de Productos - Arquitectura Hexagonal

## 📌 Descripción

Este proyecto implementa una API REST para la gestión de productos utilizando el patrón de **Arquitectura Hexagonal (Ports & Adapters)**, permitiendo una clara separación entre la lógica de negocio y las dependencias externas.

---

## 🧱 Arquitectura

El sistema está organizado en tres capas principales:

### 1. Dominio (Domain)
Contiene la lógica de negocio pura, sin dependencias de frameworks externos.

- Modelos: `Producto`
- Casos de uso (Ports In):
    - CrearProductoUseCase
    - ListarProductosUseCase
- Puertos de salida (Ports Out):
    - ProductoRepositoryPort
- Servicios de dominio:
    - ProductoDomainService

---

### 2. Adaptadores (Adapters)

#### 🔹 Entrada (In)
- `ProductoController`
- Expone endpoints REST

#### 🔹 Salida (Out)
- `ProductoRepositoryAdapter`
- `ProductoJpaRepository`
- `ProductoJpaEntity`
- Implementa persistencia con JPA

---

### 3. Configuración (Config)
- `BeanConfiguration`
- Conecta manualmente los servicios de dominio con los adapters

---

## ⚙️ Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database

---

## 🚀 Ejecución del proyecto

```bash
mvn spring-boot:run