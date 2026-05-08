# RESUMEN DEL PROYECTO - Camino de Preguntas y Respuestas

## ¿QUÉ SE HIZO?

Se implementó un project de **Camino de Preguntas y Respuestas** (Quiz) usando **Servlets** en Java, tal como el profesor enseñó en la transcripción del video.

---

## ARCHIVOS CREADOS

### 1. **pom.xml** (Modificado)
- Añadido `<packaging>war</packaging>` para empaquetamiento web
- Cambiada la versión de Java a 8 (compatible con Tomcat 7)
- Añadida dependencia: `javax.servlet-api 3.1.0`
- Configurado el plugin `tomcat7-maven-plugin` con:
  - Ruta: `/test`
  - Puerto: `8080`

### 2. **Estructura de Directorios (Nuevo)**
```
src/main/
├── webapp/                    ← NUEVO
│   ├── WEB-INF/
│   │   └── web.xml           ← NUEVO
│   └── index.jsp             ← NUEVO
└── java/org/example/
    ├── objetos/
    │   └── Question.java      ← NUEVO
    ├── servlets/
    │   └── QuestionServlet.java  ← NUEVO
    └── storage/
        └── QuestionDatabase.java ← NUEVO
```

### 3. **web.xml** (WEB-INF/web.xml)
- Define el servlet "quiz"
- Mapea la URL `/quiz` al servlet
- Todo según el ejemplo del profesor

### 4. **Question.java** (objetos/)
- Clase que representa una pregunta
- Propiedades: id, texto, opciones, respuesta correcta
- Método `isCorrect()` para validar respuestas

### 5. **QuestionDatabase.java** (storage/)
- Almacena las 3 preguntas del quiz
- Método `getQuestion(index)` para obtener una pregunta
- Método `getTotalQuestions()` para saber cuántas preguntas hay

### 6. **QuestionServlet.java** (servlets/)
- **Hereda de HttpServlet** (como el profesor mostró)
- **doGet()**: Muestra la pregunta actual en HTML
- **doPost()**: Procesa la respuesta enviada
- Usa **sesiones HTTP** para rastrear:
  - La pregunta actual
  - La puntuación
- Genera HTML dinámicamente
- Incluye CSS para una interfaz amigable

### 7. **index.jsp**
- Página de inicio
- Botón para "Comenzar Quiz"
- Diseño limpio y atractivo

### 8. **README.md**
- Documentación completa del proyecto
- Instrucciones para ejecutar
- Explicación de la estructura

---

## ARCHIVOS ELIMINADOS (Del proyecto anterior de inventario)

Se eliminaron archivos que no pertenecen a este proyecto:
- ❌ `Main.java`
- ❌ `View.java`
- ❌ `Color.java`
- ❌ `DataBase.java` (anciano, de inventario)
- ❌ `Product.java`
- ❌ `Meat.java`
- ❌ `Potato.java`
- ❌ `Rice.java`

---

## CÓMO FUNCIONA EL FLUJO

### 1. El usuario accede a http://localhost:8080/test/
   ↓
### 2. index.jsp se carga y muestra el botón "Comenzar Quiz"
   ↓
### 3. Usuario hace click → va a http://localhost:8080/test/quiz (GET)
   ↓
### 4. QuestionServlet.doGet() se ejecuta:
   - Inicializa sesión (pregunta = 0, puntuación = 0)
   - Obtiene la primera pregunta de QuestionDatabase
   - Genera HTML con la pregunta y 4 opciones
   - **Responde HTTP 200 OK con HTML**
   ↓
### 5. Usuario selecciona una opción y envía (POST)
   ↓
### 6. QuestionServlet.doPost() se ejecuta:
   - Obtiene la respuesta del formulario
   - Valida si es correcta usando question.isCorrect()
   - Actualiza la puntuación en la sesión
   - Genera HTML con el resultado
   - Avanza a la siguiente pregunta en la sesión
   ↓
### 7. Usuario hace click "Siguiente" → vuelve a GET
   ↓
### 8. Repite hasta llegar a la pregunta 4
   ↓
### 9. Muestra la puntuación final y opción para reiniciar

---

## CUMPLIMIENTO CON LA TRANSCRIPCIÓN DEL PROFESOR

✅ Proyecto creado con **Maven**
✅ Configurado **plugin Tomcat 7**
✅ Creado un **Servlet** que hereda de **HttpServlet**
✅ Registrado en **web.xml** (nombre + clase + URL pattern)
✅ Usa **Java 8** (compatible con Tomcat 7)
✅ Implementó **doGet()** para responder solicitudes GET
✅ Implementó **doPost()** para procesar envíos de formularios
✅ Genera **respuestas HTML** usando `PrintWriter`
✅ Usa **sesiones HTTP** para mantener estado
✅ Estructura simple y sin complejidades innecesarias
✅ Listo para ser revisado por el profesor

---

## INSTRUCCIONES PARA EJECUTAR

```bash
# 1. Entra a la carpeta del proyecto
cd mod3_camino_respuestas

# 2. Compila
mvn clean compile

# 3. Empaqueta (opcional)
mvn package

# 4. Ejecuta con Tomcat
mvn tomcat7:run

# 5. Abre el navegador
http://localhost:8080/test/
```

---

## NOTAS FINALES

- El proyecto está **limpio** y **listo para presentar**
- Solo contiene lo que el profesor pidió
- No hay código extraño ni innecesario
- La lógica es **simple y clara**
- Sigue exactamente lo que se enseñó en el video

✨ **¡Proyecto completado exitosamente!** ✨

