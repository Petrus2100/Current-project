package controller;

import java.io.IOException;

import config.currentConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/converter")
public class ConvertServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        currentConfig config = new currentConfig();
        
        String amountStr = request.getParameter("amount");
        String from = request.getParameter("from");
        String to = request.getParameter("to");
        
        double resultado = 0.0;
        
        if (amountStr != null && !amountStr.isEmpty()) {
            double valor = Double.parseDouble(amountStr);
            
            double valorEmReais = 0.0;
            
            if (from.equals("BRL")) {
                valorEmReais = valor;
            } else if (from.equals("USD")) {
                valorEmReais = valor * config.getUsDollar();
            } else if (from.equals("EUR")) {
                valorEmReais = valor * config.getEuro();
            } else if (from.equals("AUD")) { // Dólar Australiano
                valorEmReais = valor * config.getAusDollar();
            } else if (from.equals("CAD")) { // Dólar Canadense
                valorEmReais = valor * config.getCanDollar();
            } else if (from.equals("CNY")) { // Yuan Chinês
                valorEmReais = valor * config.getYuan();
            } else if (from.equals("JPY")) { // Iene Japonês
                valorEmReais = valor * config.getIene();
            } else if (from.equals("CHF")) { // Franco Suíço
                valorEmReais = valor * config.getFranco();
            } else if (from.equals("GBP")) { // Libra Esterlina
                valorEmReais = valor * config.getUkLibras();
            }

            // 2. PASSO: Agora pegamos o valor em Reais e convertemos para a moeda de destino
            if (to.equals("BRL")) {
                resultado = valorEmReais;
            } else if (to.equals("USD")) {
                resultado = valorEmReais / config.getUsDollar();
            } else if (to.equals("EUR")) {
                resultado = valorEmReais / config.getEuro();
            } else if (to.equals("AUD")) {
                resultado = resultado = valorEmReais / config.getAusDollar();
            } else if (to.equals("CAD")) {
                resultado = valorEmReais / config.getCanDollar();
            } else if (to.equals("CNY")) {
                resultado = valorEmReais / config.getYuan();
            } else if (to.equals("JPY")) {
                resultado = valorEmReais / config.getIene();
            } else if (to.equals("CHF")) {
                resultado = valorEmReais / config.getFranco();
            } else if (to.equals("GBP")) {
                resultado = valorEmReais / config.getUkLibras();
            }
        }
        
        request.setAttribute("resultado", resultado);
        request.setAttribute("valorDigitado", amountStr);
        
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}

