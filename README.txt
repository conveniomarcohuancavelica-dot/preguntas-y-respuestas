╔════════════════════════════════════════════════════════════════╗
║                                                                ║
║                    CUESTIONARIO PERÚ                           ║
║                                                                ║
║         Proyecto de Evaluación con Servlets Java               ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝

═══════════════════════════════════════════════════════════════════

DESCRIPCIÓN DEL PROYECTO

Este es un cuestionario interactivo sobre Perú desarrollado
en Java usando Servlets, JSP y Maven. El sistema permite a
los usuarios responder preguntas de opción múltiple y obtener
una calificación automática al finalizar.

═══════════════════════════════════════════════════════════════════

CARACTERÍSTICAS

  ✓ 20 preguntas sobre Perú
  ✓ Divididas en 2 páginas (10 preguntas cada una)
  ✓ Navegación simple: Atrás | Siguiente | Enviar
  ✓ Calificación automática
  ✓ Porcentaje de aprovechamiento
  ✓ Interfaz profesional y limpia
  ✓ Diseño responsivo
  ✓ Preguntas variadas sobre geografía, historia y cultura

═══════════════════════════════════════════════════════════════════

TECNOLOGÍAS UTILIZADAS

  • Java 8
  • Servlets
  • JSP
  • Maven
  • Tomcat 7
  • HTML5
  • CSS3

═══════════════════════════════════════════════════════════════════

ESTRUCTURA DE ARCHIVOS

src/main/java/org/example/
├── objetos/
│   └── Question.java              (Modelo de datos)
├── servlets/
│   └── QuestionServlet.java       (Lógica principal)
└── storage/
    └── QuestionDatabase.java      (Base de datos con preguntas)

src/main/webapp/
├── index.jsp                      (Página de inicio)
└── WEB-INF/
    └── web.xml                    (Configuración)

pom.xml                            (Configuración Maven)

═══════════════════════════════════════════════════════════════════

CÓMO EJECUTAR

1. Abre PowerShell o terminal
2. Navega a la carpeta del proyecto:

   cd "C:\Users\jaime24\Downloads\entrega_proyectos\project-frontend-main\mod3_camino_respuestas"

3. Ejecuta el servidor:

   mvn tomcat7:run

4. Abre tu navegador:

   http://localhost:8080/test/

5. Haz click en "Comenzar" para empezar el cuestionario

═══════════════════════════════════════════════════════════════════

CÓMO FUNCIONA

PÁGINA INICIAL:
  └─ Página de bienvenida con botón "Comenzar"

PREGUNTAS (Página 1 - 10 preguntas):
  ├─ Se muestra 1 pregunta a la vez
  ├─ 4 opciones de respuesta
  ├─ Botón "← Atrás" (desactivado en primera pregunta)
  └─ Botón "Siguiente"

PREGUNTAS (Página 2 - 10 preguntas):
  ├─ Se muestra 1 pregunta a la vez
  ├─ 4 opciones de respuesta
  ├─ Botón "← Atrás" (activo)
  └─ Botón "Enviar" (en última pregunta)

RESULTADO FINAL:
  ├─ Calificación: X/20
  ├─ Porcentaje: XX.X%
  └─ Botón "Reintentar Cuestionario"

═══════════════════════════════════════════════════════════════════

BOTONES Y FUNCIONALIDAD

← Atrás
  ├─ Retrocede a la pregunta anterior
  ├─ Mantiene tu respuesta seleccionada
  └─ No evalúa la respuesta actual

Siguiente
  ├─ Avanza a la siguiente pregunta
  ├─ Si hay respuesta: evalúa y suma si es correcta
  └─ Si no hay respuesta: omite la pregunta

Enviar (última pregunta)
  ├─ Finaliza el cuestionario
  ├─ Evalúa la respuesta
  └─ Muestra la calificación final

═══════════════════════════════════════════════════════════════════

TEMAS DE PREGUNTAS

Las 20 preguntas incluyen:

  • Capital de Perú
  • Año de fundación de Lima
  • Moneda oficial
  • Ríos y geografía
  • Machu Picchu
  • Población
  • Picos montañosos
  • Imperio Inca
  • Historia general
  • Ciudades principales
  • Departamentos
  • Lago Titicaca
  • Amazonía
  • Símbolos nacionales
  • Independencia
  • Idiomas
  • Líneas de Nazca
  • Patrimonio de la UNESCO
  • Gastronomía

═══════════════════════════════════════════════════════════════════

REQUISITOS

  ✓ Java JDK 8 o superior
  ✓ Maven 3.6 o superior
  ✓ Navegador web moderno
  ✓ Conexión a localhost

═══════════════════════════════════════════════════════════════════

INSTALACIÓN

1. Descarga el proyecto
2. Verifica que tengas Java configurado:
   java -version

3. Verifica que tengas Maven instalado:
   mvn -v

4. El proyecto tiene todas las dependencias necesarias en pom.xml

═══════════════════════════════════════════════════════════════════

COMPILACIÓN

Para compilar manualmente:
  mvn compile

Para empaquetar en WAR:
  mvn package

Para limpiar y compilar:
  mvn clean compile

═══════════════════════════════════════════════════════════════════

DESPLIEGUE

El proyecto se ejecuta en Tomcat 7 en el puerto 8080.

URL de acceso: http://localhost:8080/test/

═══════════════════════════════════════════════════════════════════

NOTAS TÉCNICAS

• Las preguntas se almacenan en QuestionDatabase.java
• Puedes agregar más preguntas editando esa clase
• El sistema usa sesiones HTTP para mantener el progreso
• Las respuestas se guardan en memoria durante la sesión
• La calificación se calcula automáticamente al final

═══════════════════════════════════════════════════════════════════

SOLUCIÓN DE PROBLEMAS

Problema: El servidor no inicia
Solución: Asegúrate que el puerto 8080 esté libre
          Cierra otras aplicaciones usando ese puerto

Problema: Error 404 al acceder
Solución: La URL correcta es http://localhost:8080/test/
          Nota el /test/ al final

Problema: Error de compilación
Solución: Ejecuta: mvn clean compile
          Asegúrate de tener Java y Maven instalados

═══════════════════════════════════════════════════════════════════

AUTOR

Proyecto desarrollado como ejercicio de Servlets en Java

═══════════════════════════════════════════════════════════════════

LICENCIA

Este proyecto es de uso educativo.

═══════════════════════════════════════════════════════════════════

Versión: 2.1
Última actualización: 8 Mayo 2026

═══════════════════════════════════════════════════════════════════

