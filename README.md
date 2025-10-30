# ExpenseTrackerMVC 💸

Aplicación Android nativa para registrar y controlar gastos personales.  
Desarrollada en Kotlin con arquitectura tipo MVC (Models / Views / Controllers) y almacenamiento local con SQLite.

Autor: **Jesús Orlando Delgado Azar**  
Materia / Práctica: _(agrega aquí el nombre de la materia / evidencia si aplica)_  
Fecha: _(agrega fecha de entrega)_


---

## 📸 Screenshots

> (Coloca aquí capturas reales de tu app corriendo en el emulador o en tu teléfono)

- Pantalla principal con la lista de gastos y total gastado  
  ![screenshot main](docs/screenshot_main.png)

- Formulario para agregar un gasto  
  ![screenshot create](docs/screenshot_create.png)

- Editar gasto existente  
  ![screenshot edit](docs/screenshot_edit.png)

- Eliminación por swipe y botón 🗑  
  ![screenshot delete](docs/screenshot_delete.png)

> Nota: Las imágenes anteriores son placeholders. Crea la carpeta `docs/` y guarda ahí tus screenshots con esos nombres para que se vean en GitHub.


---

## 🧠 ¿Qué hace esta app?

- Muestra una lista de gastos guardados en una base de datos local SQLite.
- Calcula y muestra el total gastado.
- Permite **agregar** un nuevo gasto con descripción, monto y fecha.
- Permite **editar** un gasto existente.
- Permite **eliminar** un gasto:
    - con un botón 🗑 dentro de la tarjeta,
    - o deslizando la tarjeta a la derecha (swipe to delete).
- Todo se guarda localmente en el dispositivo. No necesita internet.

Esta app está pensada como una práctica de CRUD básico en Android:
- **C**reate (crear gasto)
- **R**ead (listar gastos)
- **U**pdate (editar gasto)
- **D**elete (eliminar gasto)


---

## 🏗 Arquitectura (MVC)

El proyecto está organizado en 3 capas principales:

### `models/`
Aquí vive la lógica de datos.
- `Expense.kt`  
  Data class que representa un gasto: id, título, monto, fecha.

- `DatabaseHelper.kt`  
  Clase que crea y administra la base de datos SQLite (`expenses.db`) y define la tabla `expenses`.

  ```sql
  CREATE TABLE expenses(
      id INTEGER PRIMARY KEY AUTOINCREMENT,
      title TEXT NOT NULL,
      amount REAL NOT NULL,
      date TEXT
  );