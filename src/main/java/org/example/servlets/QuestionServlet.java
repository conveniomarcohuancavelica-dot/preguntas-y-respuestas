package org.example.servlets;

import org.example.objetos.Question;
import org.example.storage.QuestionDatabase;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.PrintWriter;

public class QuestionServlet extends HttpServlet {
    private static final int QUESTIONS_PER_PAGE = 10;
    private QuestionDatabase database;

    @Override
    public void init() {
        database = new QuestionDatabase();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(true);
        Integer currentQuestion = (Integer) session.getAttribute("currentQuestion");
        if (currentQuestion == null) {
            currentQuestion = 0;
            session.setAttribute("currentQuestion", currentQuestion);
            session.setAttribute("score", 0);
            session.setAttribute("answers", new int[database.getTotalQuestions()]);
        }

        try {
            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Cuestionario - Perú</title>");
            out.println("<style>");
            out.println("* { margin: 0; padding: 0; box-sizing: border-box; }");
            out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: #f5f5f5; padding: 20px; }");
            out.println(".container { max-width: 800px; margin: 0 auto; background: white; padding: 40px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");
            out.println("h1 { color: #333; margin-bottom: 10px; text-align: center; }");
            out.println(".progress { text-align: center; color: #666; margin-bottom: 30px; font-size: 14px; }");
            out.println(".question { margin-bottom: 30px; }");
            out.println(".question p { font-size: 18px; color: #333; margin-bottom: 20px; font-weight: 500; }");
            out.println(".options { margin-left: 10px; }");
            out.println(".option { margin: 12px 0; }");
            out.println(".option input[type='radio'] { margin-right: 10px; cursor: pointer; }");
            out.println(".option label { cursor: pointer; font-size: 16px; color: #555; }");
            out.println(".option label:hover { color: #333; }");
            out.println(".buttons { display: flex; gap: 15px; margin-top: 40px; justify-content: center; }");
            out.println("button, input[type='submit'] { padding: 12px 30px; font-size: 16px; border: none; border-radius: 4px; cursor: pointer; transition: background-color 0.3s; }");
            out.println(".btn-back { background-color: #6c757d; color: white; }");
            out.println(".btn-back:hover { background-color: #545b62; }");
            out.println(".btn-back:disabled { background-color: #ccc; cursor: not-allowed; }");
            out.println(".btn-next { background-color: #007bff; color: white; }");
            out.println(".btn-next:hover { background-color: #0056b3; }");
            out.println(".btn-submit { background-color: #28a745; color: white; }");
            out.println(".btn-submit:hover { background-color: #218838; }");
            out.println(".page-indicator { text-align: center; color: #999; font-size: 12px; margin-top: 20px; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container'>");
            out.println("<h1>Cuestionario</h1>");

            Question question = database.getQuestion(currentQuestion);
            if (question != null) {
                int totalQuestions = database.getTotalQuestions();
                int pageNumber = (currentQuestion / QUESTIONS_PER_PAGE) + 1;
                int totalPages = (totalQuestions + QUESTIONS_PER_PAGE - 1) / QUESTIONS_PER_PAGE;

                out.println("<div class='progress'>Pregunta " + (currentQuestion + 1) + " de " + totalQuestions + " (Página " + pageNumber + " de " + totalPages + ")</div>");

                out.println("<form method='POST'>");
                out.println("<div class='question'>");
                out.println("<p>" + question.getText() + "</p>");
                out.println("<div class='options'>");

                String[] options = question.getOptions();
                int[] answers = (int[]) session.getAttribute("answers");
                int savedAnswer = answers[currentQuestion];

                for (int i = 0; i < options.length; i++) {
                    String checked = (savedAnswer == (i + 1)) ? "checked" : "";
                    out.println("<div class='option'>");
                    out.println("<input type='radio' id='op" + i + "' name='answer' value='" + (i + 1) + "' " + checked + ">");
                    out.println("<label for='op" + i + "'>" + options[i] + "</label>");
                    out.println("</div>");
                }

                out.println("</div>");
                out.println("</div>");

                out.println("<input type='hidden' name='questionId' value='" + currentQuestion + "'>");

                out.println("<div class='buttons'>");

                if (currentQuestion > 0) {
                    out.println("<button type='submit' class='btn-back' name='action' value='Atrás'>← Atrás</button>");
                } else {
                    out.println("<button type='submit' class='btn-back' name='action' value='Atrás' disabled>← Atrás</button>");
                }

                if (currentQuestion < totalQuestions - 1) {
                    out.println("<input type='submit' class='btn-next' name='action' value='Siguiente' />");
                } else {
                    out.println("<input type='submit' class='btn-submit' name='action' value='Enviar' />");
                }

                out.println("</div>");

                out.println("</form>");
                out.println("<div class='page-indicator'>Página " + pageNumber + " de " + totalPages + "</div>");
            } else {
                out.println("<h2 style='text-align: center; color: #333;'>Cuestionario Completado</h2>");
                Integer score = (Integer) session.getAttribute("score");
                int totalQuestions = database.getTotalQuestions();
                double percentage = (score * 100.0) / totalQuestions;

                out.println("<div style='text-align: center; margin: 40px 0;'>");
                out.println("<p style='font-size: 24px; color: #28a745; margin-bottom: 20px;'><strong>Calificación Final</strong></p>");
                out.println("<p style='font-size: 48px; font-weight: bold; color: #007bff; margin-bottom: 20px;'>" + score + "/" + totalQuestions + "</p>");
                out.println("<p style='font-size: 20px; color: #333; margin-bottom: 30px;'>" + String.format("%.1f", percentage) + "%</p>");
                out.println("<a href='quiz' style='text-decoration: none;'><button class='btn-next'>Reintentar Cuestionario</button></a>");
                out.println("</div>");
            }

            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(true);
        int questionId = Integer.parseInt(request.getParameter("questionId"));
        String action = request.getParameter("action");
        String answerStr = request.getParameter("answer");

        int[] answers = (int[]) session.getAttribute("answers");
        Integer score = (Integer) session.getAttribute("score");

        response.setContentType("text/html;charset=UTF-8");

        try {
            if (action.equals("Atrás") && questionId > 0) {
                session.setAttribute("currentQuestion", questionId - 1);
            } else if (action.equals("Siguiente")) {
                if (answerStr != null && !answerStr.trim().isEmpty()) {
                    int answer = Integer.parseInt(answerStr);
                    answers[questionId] = answer;
                    Question question = database.getQuestion(questionId);
                    if (question.isCorrect(answer)) {
                        score++;
                    }
                }
                session.setAttribute("currentQuestion", questionId + 1);
            } else if (action.equals("Enviar")) {
                if (answerStr != null && !answerStr.trim().isEmpty()) {
                    int answer = Integer.parseInt(answerStr);
                    answers[questionId] = answer;
                    Question question = database.getQuestion(questionId);
                    if (question.isCorrect(answer)) {
                        score++;
                    }
                }
                session.setAttribute("currentQuestion", database.getTotalQuestions());
            }

            session.setAttribute("score", score);
            session.setAttribute("answers", answers);

            response.sendRedirect("quiz");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

