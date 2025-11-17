package servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.FraudEngine;
import model.Transaction;

import java.io.IOException;

import dao.FraudLogDAO;
import dao.TransactionDAO;

/**
 * Servlet implementation class TransactionServlet
 */
@WebServlet("/process")
public class TransactionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TransactionServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		int txId=Integer.parseInt(request.getParameter("txId"));
		double amount = Double.parseDouble(request.getParameter("amount"));
	    String location = request.getParameter("location");
	    String merchant = request.getParameter("merchant");
	    String time = request.getParameter("time");
	        
	  Transaction t=new Transaction(txId, amount, location, merchant, time);
	  TransactionDAO.save(t);
	  
	  FraudEngine engine =new FraudEngine();
	  String result=engine.evaluate(t);
	  
	  if(!result.equals("SAFE")) {
		  FraudLogDAO.save(txId, result);
	  }
	  
	  request.setAttribute("fraudType",result);
	  RequestDispatcher rd=request.getRequestDispatcher("result.jsp");
	  rd.forward(request, response);
	        
	}

}
