package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.word.wordList;
import command.word.wordView;
import common.CommonExecute;

/**
 * Servlet implementation class word
 */
@WebServlet("/word")
public class word extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public word() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        String gubun = request.getParameter("t_gubun");
        
        if(gubun == null || gubun.equals("")) {

            gubun = "list";

        }

        String viewPage = "";
        
        
        if(gubun.equals("list")) {
        	CommonExecute command = new wordList();
        	command.execute(request);
        	
        	
        	viewPage="/word/word_list.jsp";
        	
        } else if(gubun.equals("view")) {


			CommonExecute command = new wordView();

			command.execute(request);


			viewPage="/word/word_view.jsp";


		}

        

		
		
		
		RequestDispatcher rd = request.getRequestDispatcher(viewPage);
		rd.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
