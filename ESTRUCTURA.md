# 📊 ESTRUCTURA FINAL DEL PROYECTO

```
mod3_camino_respuestas/
│
├── 📄 pom.xml                          ← MODIFICADO: Configuración Maven
│                                         - Adicionadas dependencias Servlet
│                                         - Plugin Tomcat 7 configurado
│                                         - Java 8 para compatibilidad
│
├── 📄 README.md                        ← NUEVO: Instrucciones de uso
├── 📄 RESUMEN.md                       ← NUEVO: Resumen del trabajo realizado
│
├── 📁 src/main/
│   │
│   ├── 📁 java/org/example/
│   │   │
│   │   ├── 📁 objetos/
│   │   │   └── 📄 Question.java         ← NUEVO: Clase para preguntas
│   │   │       - id: int
│   │   │       - text: String
│   │   │       - options: String[]
│   │   │       - correctAnswer: int
│   │   │       - isCorrect(answer): boolean
│   │   │
│   │   ├── 📁 storage/
│   │   │   └── 📄 QuestionDatabase.java ← NUEVO: Base de datos de preguntas
│   │   │       - questions: Question[]
│   │   │       - getQuestion(index): Question
│   │   │       - getTotalQuestions(): int
│   │   │
│   │   └── 📁 servlets/
│   │       └── 📄 QuestionServlet.java  ← NUEVO: Servlet principal
│   │           extends HttpServlet
│   │           - init(): Inicializa DB
│   │           - doGet(): Muestra pregunta
│   │           - doPost(): Procesa respuesta
│   │
│   └── 📁 webapp/
│       │
│       ├── 📁 WEB-INF/
│       │   └── 📄 web.xml              ← NUEVO: Configuración web
│       │       - Servlet: quiz
│       │       - URL: /quiz
│       │       - Clase: org.example.servlets.QuestionServlet
│       │
│       └── 📄 index.jsp                ← NUEVO: Página inicial
│           - Título: Camino de Preguntas y Respuestas
│           - Botón: Comenzar Quiz
│           - Estilo: CSS atractivo
│
├── 📁 target/                          ← Generado por Maven
│   ├── 📄 mod3_camino_respuestas-1.0-SNAPSHOT.war
│   └── 📁 classes/
│       └── Archivos compilados
│
├── 📁 .idea/                           ← Configuración IntelliJ IDEA
├── 📁 .mvn/                            ← Maven Wrapper
└── 📄 .gitignore                       ← Git ignorar archivo

═══════════════════════════════════════════════════════════════════

ARCHIVOS CLAVE POR FUNCIONALIDAD:

1️⃣  CAPA DE DATOS (Data Layer)
   └── QuestionDatabase.java
       - Almacena 3 preguntas
       - Proporciona acceso a preguntas por índice

2️⃣  CAPA DE MODELOS (Model Layer)
   └── Question.java
       - Representa una pregunta individual
       - Contiene lógica para validar respuestas correctas

3️⃣  CAPA WEB (Web Layer)
   ├── QuestionServlet.java
   │   - Procesa solicitudes GET (mostrar preguntas)
   │   - Procesa solicitudes POST (enviar respuestas)
   │   - Maneja sesiones HTTP
   │   - Genera HTML dinámicamente
   │
   ├── web.xml
   │   - Define rutas HTTP
   │   - Asocia URLs a servlets
   │
   └── index.jsp
       - Punto de entrada de la aplicación

═══════════════════════════════════════════════════════════════════

FLUJO DE DATOS:

  Usuario en navegador (http://localhost:8080/test/)
        ↓
  index.jsp (Página de inicio)
        ↓ [Usuario hace click: Comenzar Quiz]
  GET /quiz → QuestionServlet.doGet()
        ↓
  Obtiene pregunta de QuestionDatabase
        ↓
  Genera HTML con pregunta + opciones
        ↓
  Muestra en navegador (HTTP 200)
        ↓ [Usuario selecciona opción]
  POST /quiz → QuestionServlet.doPost()
        ↓
  Valida respuesta con Question.isCorrect()
        ↓
  Actualiza sesión (siguiente pregunta, puntuación)
        ↓
  Muestra resultado (Correcto/Incorrecto)
        ↓ [Usuario hace click: Siguiente]
  GET /quiz → Vuelve a doGet() con nueva pregunta
        ↓
  ... Repite hasta pregunta 4 ...
        ↓
  Muestra puntuación final

═══════════════════════════════════════════════════════════════════

CARACTERÍSTICAS IMPLEMENTADAS:

✅ 3 preguntas con 4 opciones cada una
✅ Sistema de puntuación que rastrea respuestas correctas
✅ Sesiones HTTP para mantener estado entre solicitudes
✅ Interfaz HTML amigable con CSS
✅ Método GET para mostrar preguntas
✅ Método POST para procesar respuestas
✅ Validación de respuestas correctas
✅ Navegación entre preguntas
✅ Página de resultados finales
✅ Opción para reiniciar el quiz

═══════════════════════════════════════════════════════════════════

COMPILACIÓN Y EJECUCIÓN:

Compilación:
$ mvn clean compile
✓ 3 archivos compilados
✓ Cero errores
✓ BUILD SUCCESS

Empaquetamiento:
$ mvn package
✓ Crea archivo: mod3_camino_respuestas-1.0-SNAPSHOT.war
✓ Ubicación: target/

Ejecución:
$ mvn tomcat7:run
✓ Inicia servidor en puerto 8080
✓ Aplicación disponible en: http://localhost:8080/test/

═══════════════════════════════════════════════════════════════════

CONFIGURACIÓN TOMCAT:

Servidor: Tomcat 7 (Plugin Maven)
Puerto: 8080
Ruta base: /test
Servlet mapping: /quiz

URL completa: http://localhost:8080/test/quiz

═══════════════════════════════════════════════════════════════════

CUMPLIMIENTO CON TRANSCRIPCIÓN DEL PROFESOR:

[✓] Crear proyecto con Maven
[✓] Usar arquetipo webapp
[✓] Añadir plugin Tomcat 7
[✓] Crear clase que hereda de HttpServlet
[✓] Registrar en web.xml (servlet + mapping)
[✓] Implementar doGet()
[✓] Implementar doPost()
[✓] Generar respuesta HTML con PrintWriter
[✓] Usar Java 8 (compatible con Tomcat 7)
[✓] Estructura simple sin complejidad innecesaria
[✓] Listo para revisión del profesor

═══════════════════════════════════════════════════════════════════

¡ PROYECTO COMPLETADO Y LISTO PARA ENTREGAR ! ✨

