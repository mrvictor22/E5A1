# Mini-App Final — Técnicas de Producción Industrial de Software I

**Profesor:** Juan José Santos
**Estudiante:** Victor Alfonso Cañas Ventura
**Carnet:** 29-3248-2019
**Fecha:** 09/12/2025
**Reto elegido:** #3 - Registro de gastos simples con historial (Room)

---

## Descripción del proyecto

Aplicación Android para el registro y seguimiento de gastos personales. Permite a los usuarios llevar un control de sus gastos diarios organizados por categorías (Comida, Transporte, Entretenimiento, Servicios y Otros), visualizar el total acumulado y gestionar su historial de gastos con operaciones CRUD completas.

**Características principales:**
- Registro de gastos con descripción, monto y categoría
- Visualización del total de gastos acumulado
- Historial de gastos ordenado por fecha
- Edición y eliminación de gastos existentes
- Interfaz moderna con Material Design 3

---

## Tecnologías utilizadas

- **Kotlin** - Lenguaje de programación
- **Android Studio** Ladybug (2024.2.1)
- **Jetpack Compose** - UI declarativa con Material3
- **Navigation Compose** - Navegación entre pantallas
- **Room Database** - Persistencia local SQLite
- **ViewModel + StateFlow** - Gestión de estado reactivo
- **Coroutines + Flow** - Programación asíncrona

---

## Estructura del proyecto

El proyecto sigue la arquitectura **MVVM (Model-View-ViewModel)**:

```
com.example.e5a1/
├── MainActivity.kt              # Entry point de la aplicación
├── data/
│   ├── model/
│   │   ├── Expense.kt           # Entidad Room para gastos
│   │   └── ExpenseCategory.kt   # Enum de categorías
│   ├── local/
│   │   ├── ExpenseDao.kt        # Data Access Object
│   │   ├── ExpenseDatabase.kt   # Base de datos Room
│   │   └── Converters.kt        # Type converters
│   └── repository/
│       └── ExpenseRepository.kt # Repositorio de datos
├── viewmodel/
│   └── ExpenseViewModel.kt      # ViewModel con StateFlow
├── ui/
│   ├── screens/
│   │   ├── expense_list/
│   │   │   └── ExpenseListScreen.kt
│   │   └── expense_form/
│   │       └── ExpenseFormScreen.kt
│   ├── components/
│   │   ├── ExpenseItem.kt
│   │   └── CategoryChip.kt
│   └── theme/                   # Tema Material3
└── navigation/
    └── NavGraph.kt              # Configuración de navegación
```

**Flujo de datos:**
```
UI (Compose) → ViewModel (StateFlow) → Repository → DAO → Room Database
```

---

## Cómo ejecutar el proyecto

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/mrvictor22/E5A1.git
   ```

2. Abrir el proyecto con Android Studio (Ladybug 2024.2.1 o superior)

3. Sincronizar Gradle (File → Sync Project with Gradle Files)

4. Ejecutar en emulador o dispositivo físico:
   - Mínimo SDK: 24 (Android 7.0)
   - Target SDK: 36

5. La base de datos Room se genera automáticamente al iniciar la app

**Comandos de compilación:**
```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Ejecutar tests
./gradlew test
```

---

## Capturas de pantalla

| Lista de Gastos | Agregar Gasto | Editar Gasto |
|-----------------|---------------|--------------|
| Pantalla principal con total y lista | Formulario para nuevo gasto | Edición de gasto existente |

---

## Checklist de entrega

- [x] App compila correctamente
- [x] Persistencia implementada (Room)
- [x] Navegación funcional (2 pantallas)
- [x] Arquitectura MVVM aplicada
- [x] ViewModel + StateFlow
- [ ] Video grabado con rostro visible
- [x] README completo
- [ ] Repositorio con al menos 5 commits
- [ ] Carpeta OneDrive creada y compartida

---

## Mejoras futuras

- Filtrado de gastos por categoría
- Gráficos de distribución de gastos
- Exportación de datos a CSV/PDF
- Sincronización con la nube
- Notificaciones de presupuesto
- Soporte para múltiples monedas
- Modo oscuro personalizado
