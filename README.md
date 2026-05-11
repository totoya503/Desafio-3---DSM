# Recruitment App - Sistema de Gestión de Reclutamiento

Esta es una aplicación móvil desarrollada en Kotlin siguiendo las mejores prácticas de desarrollo en Android. Permite la gestión del proceso de selección de personal, diferenciando entre Candidatos y Entrevistadores.

## 🚀 Tecnologías Utilizadas

- **Lenguaje:** [Kotlin](https://kotlinlang.org/)
- **Arquitectura:** MVVM (Model-View-ViewModel) + Clean Architecture (Data/UI separation)
- **Autenticación y Base de Datos en la nube:** [Firebase](https://firebase.google.com/) (Authentication & Firestore)
- **Base de Datos Local:** [Room (SQLite)](https://developer.android.com/training/data-storage/room)
- **Consumo de API:** [Retrofit](https://square.github.io/retrofit/) + [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- **Navegación:** [Jetpack Navigation Component](https://developer.android.com/guide/navigation)
- **Inyección de Dependencias:** Manual (vía Repositorios y ViewModels)
- **UI:** Material Design 3, ViewBinding

## 🏗️ Arquitectura del Proyecto

El proyecto está organizado siguiendo una estructura modular por capas:

- **data:**
    - `local`: Configuración de Room, DAOs y entidades para persistencia local de solicitudes.
    - `remote`: Configuración de Retrofit y definición de servicios para consumir la API de ofertas laborales.
    - `model`: Clases de datos (POJOs) utilizadas en toda la app.
    - `repository`: Capa intermedia que gestiona la lógica de obtención de datos (Local vs Remote).
- **ui:**
    - `viewmodel`: Lógica de negocio y manejo de estado de la UI.
    - `fragments`: Pantallas de la aplicación.
    - `adapters`: Adaptadores para RecyclerView (Listado de ofertas y solicitudes).

## 🔑 Funcionalidades

### Roles de Usuario
1. **Candidato:**
    - Registro e Inicio de sesión.
    - Visualización de ofertas laborales desde una API externa.
    - Aplicación a ofertas de empleo.
    - Consulta del estado de sus aplicaciones (Pendiente, Aprobado, Rechazado).
2. **Entrevistador:**
    - Inicio de sesión.
    - Visualización de todas las solicitudes recibidas.
    - Gestión de solicitudes (Aprobar o Rechazar).

### Persistencia y Sesión
- Sesión persistente gestionada por Firebase Auth.
- Almacenamiento local de solicitudes mediante Room para acceso offline.
- Perfiles de usuario almacenados en Cloud Firestore.

## 🛠️ Configuración e Instalación

### Requisitos Previos
- Android Studio Iguana (o superior).
- JDK 11 o superior.
- Una cuenta en Firebase.

### Paso a Paso

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/tu-usuario/desafio-3-reclutamiento.git
   ```

2. **Configuración de Firebase:**
   - Ve a [Firebase Console](https://console.firebase.google.com/).
   - Crea un nuevo proyecto llamado "Recruitment App".
   - Añade una aplicación Android con el package name `com.example.desafio3`.
   - Descarga el archivo `google-services.json` y colócalo en la carpeta `app/`.
   - Habilita **Email/Password Authentication**.
   - Crea una base de datos **Cloud Firestore** en modo de prueba.

3. **Sincronizar Gradle:**
   - Abre el proyecto en Android Studio.
   - Haz clic en "Sync Project with Gradle Files".

4. **Ejecutar:**
   - Selecciona un emulador o dispositivo físico y presiona "Run".

## 📝 Decisiones Técnicas

- **MVVM:** Se eligió para separar la lógica de negocio de la interfaz de usuario, facilitando el mantenimiento y las pruebas.
- **Room:** Se utiliza para cumplir con el requisito de SQLite, permitiendo que el candidato vea sus aplicaciones incluso sin conexión a la API en ese momento.
- **Coroutines + Flow:** Utilizados para el manejo asíncrono de datos, garantizando que la UI no se bloquee durante las llamadas a la red o base de datos.
- **ViewBinding:** Implementado para evitar el uso de `findViewById` y mejorar la seguridad de tipos en las vistas.

## 📈 Mejoras Futuras
- Implementar Inyección de Dependencias con Hilt.
- Añadir notificaciones push cuando una solicitud cambie de estado.
- Implementar subida de CV en formato PDF a Firebase Storage.
- Añadir búsqueda y filtros en la lista de ofertas laborales.
