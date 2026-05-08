# Camino de Preguntas y Respuestas - Quiz Servlet

Este es un proyecto Java Maven que implementa un "Camino de preguntas y respuestas" usando **Servlets** y **Tomcat 7**, siguiendo la metodología enseñada por el profesor en la transcripción del video.

## Estructura del Proyecto

```
src/main/
├── java/org/example/
│   ├── objetos/
│   │   └── Question.java          # Clase que representa una pregunta
│   ├── storage/
│   │   └── QuestionDatabase.java   # Base de datos con las preguntas
│   └── servlets/
│       └── QuestionServlet.java    # Servlet que maneja el quiz
└── webapp/
    ├── WEB-INF/
    │   └── web.xml                 # Configuración del servidor web
    └── index.jsp                   # Página de inicio
```

## Características

- ✅ **3 preguntas** de múltiple opción
- ✅ **Servlet** que procesa GET y POST
- ✅ **Sesiones** HTTP para rastrear la pregunta actual y la puntuación
- ✅ **Interfaz amigable** en HTML/CSS
- ✅ **Validación** de respuestas correctas e incorrectas

## Cómo Ejecutar

### Requisitos
- Java 8 o superior
- Maven instalado

### Pasos

1. Navegua a la carpeta del proyecto:
```bash
cd mod3_camino_respuestas
```

2. Limpia y compila el proyecto:
```bash
mvn clean compile
```

3. Inicia el servidor Tomcat:
```bash
mvn tomcat7:run
```

4. Abre tu navegador y accede a:
```
http://localhost:8080/test/
```

## Cómo Funciona

1. **Página de Inicio**: El usuario ve `index.jsp` con un botón "Comenzar Quiz"
2. **QuestionServlet (GET)**: Muestra una pregunta con 4 opciones de respuesta
3. **QuestionServlet (POST)**: Procesa la respuesta y muestra si es correcta o incorrecta
4. **Sesiones**: La aplicación rastrea qué pregunta es la actual y la puntuación acumulada
5. **Fin del Quiz**: Después de 3 preguntas, muestra la puntuación final

## Preguntas Incluidas

1. ¿Cuál es la capital de Colombia?
2. ¿Cuál es el planeta más grande del sistema solar?
3. ¿En qué año terminó la Segunda Guerra Mundial?

## Configuración en web.xml

El servlet está registrado en `WEB-INF/web.xml`:
- **Nombre**: quiz
- **Clase**: org.example.servlets.QuestionServlet
- **URL Pattern**: /quiz

Esto significa que las solicitudes a `/test/quiz` serán manejadas por el servlet.

## Dependencias

El proyecto utiliza:
- **javax.servlet-api 3.1.0**: API de Servlets para Java EE 7
- **Maven Tomcat 7 Plugin 2.2**: Para ejecutar localmente el servidor

## Notas Importantes

- El proyecto usa **Java 8** (como recomendó el profesor)
- El servidor corre en **puerto 8080**
- La ruta base es **/test** (configurable en pom.xml)
- Las sesiones se almacenan en memoria durante la ejecución

## Problema Resuelto

Basado en la transcripción del profesor, este proyecto demuestra:
1. Cómo crear un Servlet que hereda de `HttpServlet`
2. Cómo registrarlo en `web.xml`
3. Cómo manejar solicitudes GET y POST
4. Cómo usar sesiones para mantener estado
5. Cómo generar respuestas HTML desde el servlet

¡Listo para entregar al profesor!

