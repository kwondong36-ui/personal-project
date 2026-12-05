package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import command.community.CommunityList;
import command.community.CommunitySave;
import common.CommonExecute;

/**
 * Servlet implementation class community
 */
@WebServlet("/community")
public class community extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public community() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
        String gubun = request.getParameter("t_gubun");

        if (gubun == null || gubun.equals("")) {

			gubun = "list";
        }

        String viewPage = "";


        if(gubun.equals("write") || gubun.equals("save")) {

        	// 글쓰기 / 저장은 로그인한 사람만
        	HttpSession session = request.getSession();

        	if(session.getAttribute("sessionId") == null) {

        		response.sendRedirect(request.getContextPath() + "/member?t_gubun=login");
        		return;

        	}

        }


        if(gubun.equals("list")) {

        	CommonExecute com = new CommunityList();
        	com.execute(request);

        	viewPage = "/community/community_list.jsp";


        } else if(gubun.equals("write")) {

        	viewPage = "/community/community_write.jsp";


        } else if(gubun.equals("save")) {

        	CommonExecute com = new CommunitySave();
        	com.execute(request);

        	// 저장 후 목록으로 이동 (새로고침해도 중복 등록되지 않도록 redirect)
        	response.sendRedirect(request.getContextPath() + "/community?t_gubun=list");
        	return;


        } else {

        	// 아직 없는 t_gubun이면 목록으로
        	CommonExecute com = new CommunityList();
        	com.execute(request);

        	viewPage = "/community/community_list.jsp";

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