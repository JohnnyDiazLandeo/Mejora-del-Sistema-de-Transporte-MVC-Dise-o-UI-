# 🚌 Sistema de Transporte — MVC + Java Swing

Proyecto final de POO aplicando el patrón **MVC** con interfaz gráfica mejorada en Java Swing.

## 📁 Estructura del proyecto

```
SistemaTransporte/
└── src/main/java/vallegrande/edu/pe/sistematransporte/
    ├── Main.java                          ← Punto de entrada
    ├── controller/
    │   └── VehiculoController.java        ← Lógica de negocio
    ├── model/
    │   └── Vehiculo.java                  ← Entidad / Modelo
    └── view/
        └── Vista.java                     ← Interfaz gráfica Swing
```

## ✅ Mejoras implementadas

### Parte 1 — Funcionales
| Mejora | Estado |
|---|---|
| Nuevo tipo de vehículo: **Motocicleta** | ✅ |
| Limpiar campos automáticamente al registrar | ✅ |
| Confirmación antes de eliminar un registro | ✅ |

### Parte 2 — Diseño UI
| Mejora | Estado |
|---|---|
| Fondo oscuro moderno (azul noche) | ✅ |
| Tipografía Segoe UI mejorada | ✅ |
| Botones con colores: verde ➕ / azul ✏️ / rojo 🗑️ | ✅ |
| Emojis en botones | ✅ |
| Encabezado de tabla en azul cielo | ✅ |
| Filas de tabla alternadas (zebra) | ✅ |
| Celdas centradas con alto de 36 px | ✅ |
| Campos con borde luminoso y placeholder | ✅ |

### Parte 3 — Opcionales
| Mejora | Estado |
|---|---|
| 🔍 Buscador por marca (en tiempo real) | ✅ |
| 🔢 Contador total de vehículos | ✅ |

## 🚀 Cómo ejecutar

### Con Maven (recomendado)
```bash
mvn compile
mvn exec:java -Dexec.mainClass="vallegrande.edu.pe.sistematransporte.Main"
```

### Generar JAR
```bash
mvn package
java -jar target/SistemaTransporte.jar
```

### Desde IntelliJ IDEA
1. Abrir la carpeta `SistemaTransporte` como proyecto Maven
2. Ejecutar `Main.java`

## 🛠 Requisitos
- Java 17+
- Maven 3.8+
