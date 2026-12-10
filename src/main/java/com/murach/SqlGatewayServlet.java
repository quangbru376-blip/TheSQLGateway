package com.murach;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;

@WebServlet("/sqlGateway")
public class SqlGatewayServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        String sqlStatement = request.getParameter("sqlStatement");
        String sqlResult = "";

        try {
            Class.forName("org.postgresql.Driver");

            String dbUrl = "jdbc:postgresql://ep-nameless-sound-bim6n2g3-pooler.c-5.ap-southeast-1.aws.neon.tech/neondb?user=neondb_owner&password=npg_8bMRahIY7vmr&sslmode=require&channelBinding=require";
            String user = "neondb_owner";
            String password = "npg_8bMRahIY7vmr";

            Connection connection = DriverManager.getConnection(dbUrl, user, password);
            Statement statement = connection.createStatement();

            sqlStatement = sqlStatement.trim();

            if (sqlStatement.length() >= 6) {
                String sqlType = sqlStatement.substring(0, 6);

                if (sqlType.equalsIgnoreCase("select")) {
                    ResultSet resultSet = statement.executeQuery(sqlStatement);
                    sqlResult = SqlUtils.getHtmlTable(resultSet);
                    resultSet.close();
                } else {
                    int i = statement.executeUpdate(sqlStatement);
                    sqlResult = "The statement executed successfully!"
                            + i + " rows affected!";
                }
            } else if (sqlStatement == null || (sqlStatement.length() == 0 && sqlResult.isEmpty())) {
                sqlResult = "The sql statement is empty!";
            }
            statement.close();
            connection.close();

            session.setAttribute("sqlStatement", sqlStatement);
            session.setAttribute("sqlResult", sqlResult);

            getServletContext().getRequestDispatcher("/index.jsp").forward(request, response);
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found");
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }

    }
}
