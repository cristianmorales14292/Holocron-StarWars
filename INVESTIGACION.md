# Investigación — Holocrón Galáctico

> Documento de apoyo inicial. Antes de entregar, revisa las fuentes oficiales y redacta las respuestas con tus propias palabras, conectándolas con las clases de este proyecto. El taller exige responder todas las preguntas de los seis temas (máximo 250 palabras por tema).

## Tema 1 — Arquitectura recomendada por Google
La aplicación separa la interfaz de la obtención de datos. La capa UI contiene pantallas Compose y ViewModels; la capa de datos contiene Repository, Retrofit, DTOs, mappers y modelos. El Repository centraliza el acceso a SWAPI y entrega modelos ya transformados. En esta implementación no se agregó una capa de dominio independiente porque el alcance puede resolverse con UI y datos.

**Fuentes:** https://developer.android.com/topic/architecture

## Tema 2 — MVVM y flujo de datos unidireccional
Los Composables representan la View: observan un estado y reportan eventos. El ViewModel conserva el estado en `MutableStateFlow` privado y expone `StateFlow` de solo lectura. El Model está representado por los modelos y el Repository que obtiene la información. El estado no se modifica directamente desde la pantalla.

**Fuentes:** https://developer.android.com/topic/architecture/ui-layer

## Tema 3 — Repository, DTO y Mapper
Los DTO reflejan el JSON recibido; los modelos representan datos limpios para la aplicación. El Mapper convierte tipos y extrae identificadores. Por ejemplo, `mass` llega como texto y puede contener `unknown` o separadores de miles; el mapper lo convierte a `Double?`. El Repository oculta los detalles de Retrofit a los ViewModels.

**Fuentes:** https://developer.android.com/topic/architecture/data-layer

## Tema 4 — Modelado de estados de UI
Los estados se representan mediante tipos sellados para evitar combinaciones incoherentes. Personajes contempla carga, éxito (incluyendo paginación), vacío y error. La UI usa `when` para representar cada posibilidad.

**Fuentes:** https://developer.android.com/topic/architecture/ui-layer

## Tema 5 — Coroutines y concurrencia
Las funciones de red son `suspend`. El ViewModel inicia tareas en `viewModelScope`; el Repository usa `coroutineScope`, `async` y `awaitAll` para consultar planeta y películas concurrentemente una vez recibido el personaje. `CancellationException` se relanza para respetar la cancelación estructurada.

**Fuentes:** https://developer.android.com/kotlin/coroutines ; https://kotlinlang.org/docs/composing-suspending-functions.html

## Tema 6 — Manejo de errores en red
El Repository captura errores y devuelve `Result<T>`, pero relanza `CancellationException`. La UI transforma los errores en mensajes sencillos. Un fallo de conexión se representa como problema de conectividad; una respuesta HTTP 404 indica que el recurso no se encontró; los errores 5xx se comunican como un problema del servidor.

**Fuentes:** https://square.github.io/retrofit/ ; https://developer.android.com/kotlin/coroutines/coroutines-best-practices

---

## Para completar
Responde explícitamente cada una de las preguntas numeradas de la Parte 1 del taller. Este archivo es una base organizativa, no sustituye la investigación ni la sustentación personal.

