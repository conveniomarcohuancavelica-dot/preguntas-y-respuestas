package org.example.storage;

import org.example.objetos.Question;

public class QuestionDatabase {
    private Question[] questions;

    public QuestionDatabase() {
        questions = new Question[20];

        // Hoja 1 - Preguntas 1-10
        questions[0] = new Question(1, "¿Cuál es la capital de Perú?",
            new String[]{"Arequipa", "Lima", "Cusco", "Trujillo"}, 2);
        questions[1] = new Question(2, "¿En qué año se fundó la ciudad de Lima?",
            new String[]{"1532", "1535", "1538", "1541"}, 2);
        questions[2] = new Question(3, "¿Cuál es la moneda oficial de Perú?",
            new String[]{"Peso", "Sol", "Bolívar", "Quetzal"}, 2);
        questions[3] = new Question(4, "¿Cuál es el río más largo de Perú?",
            new String[]{"Ucayali", "Marañón", "Amazonas", "Purús"}, 3);
        questions[4] = new Question(5, "¿En qué región de Perú se encuentra Machu Picchu?",
            new String[]{"Arequipa", "Lima", "Cusco", "Junín"}, 3);
        questions[5] = new Question(6, "¿Cuántos habitantes aproximadamente tiene Perú?",
            new String[]{"15 millones", "20 millones", "33 millones", "40 millones"}, 3);
        questions[6] = new Question(7, "¿Cuál es el pico más alto de Perú?",
            new String[]{"Chimborazo", "Huascarán", "Colima", "Sajama"}, 2);
        questions[7] = new Question(8, "¿Cuál fue el imperio precolombino más grande en Perú?",
            new String[]{"Chimú", "Inca", "Mochica", "Nazca"}, 2);
        questions[8] = new Question(9, "¿En qué año llegó Cristóbal Colón a América?",
            new String[]{"1490", "1491", "1492", "1493"}, 3);
        questions[9] = new Question(10, "¿Cuál es la ciudad más alta del mundo?",
            new String[]{"Cusco", "Sucre", "La Paz", "Potosí"}, 4);

        // Hoja 2 - Preguntas 11-20
        questions[10] = new Question(11, "¿Cuántos departamentos tiene Perú?",
            new String[]{"20", "22", "24", "26"}, 3);
        questions[11] = new Question(12, "¿Cuál es el lago navegable más alto del mundo?",
            new String[]{"Titicaca", "Junín", "Poopó", "Atitlán"}, 1);
        questions[12] = new Question(13, "¿Qué porcentaje de la Amazonía está en Perú?",
            new String[]{"10%", "25%", "40%", "50%"}, 3);
        questions[13] = new Question(14, "¿Cuál es la canción nacional de Perú?",
            new String[]{"La Marcha de Zela", "Himno Nacional", "Canción Patriótica", "Marcha de Zela"}, 2);
        questions[14] = new Question(15, "¿En qué año se proclamó la independencia de Perú?",
            new String[]{"1820", "1821", "1822", "1823"}, 2);
        questions[15] = new Question(16, "¿Cuál es el idioma oficial de Perú además del español?",
            new String[]{"Aymara", "Quechua", "Guaraní", "Náhuatl"}, 2);
        questions[16] = new Question(17, "¿Cuántas líneas de Nazca hay aproximadamente?",
            new String[]{"700", "800", "900", "1000"}, 3);
        questions[17] = new Question(18, "¿Cuál es la región con mayor población de Perú?",
            new String[]{"Lima", "La Libertad", "Arequipa", "Cusco"}, 1);
        questions[18] = new Question(19, "¿En qué año fue declarado Patrimonio de la Humanidad Machu Picchu?",
            new String[]{"1983", "1985", "1987", "1989"}, 1);
        questions[19] = new Question(20, "¿Cuál es el plato típico más famoso de Perú?",
            new String[]{"Mofongo", "Ceviche", "Empanadas", "Tacos"}, 2);
    }

    public Question getQuestion(int index) {
        if (index >= 0 && index < questions.length) {
            return questions[index];
        }
        return null;
    }

    public int getTotalQuestions() {
        return questions.length;
    }
}

