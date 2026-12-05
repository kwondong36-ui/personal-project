package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.admin.AdminKanjiSave;
import command.admin.AdminMemberList;
import command.admin.AdminWordSave;
import common.CommonExecute;

/**
 * 관리자 컨트롤러
 * 접속: /admin?t_gubun=memberList      회원 관리
 *       /admin?t_gubun=contentWrite    단어/한자 등록 화면 (&t_type=word | kanji)
 *       /admin?t_gubun=wordSave        단어 등록 처리 (POST)
 *       /admin?t_gubun=kanjiSave       한자 등록 처리 (POST)
 *
 * t_gubun 값은 대소문자를 구분하지 않습니다.
 */
@WebServlet("/admin")
public class Admin extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");

		String gubun = request.getParameter("t_gubun");
		if (gubun == null || gubun.equals("")) {
			gubun = "memberList";
		}

		// 관리자 권한 확인 (로그인 시 세션에 저장한 키 이름에 맞게 수정하세요)
		Object loginId = request.getSession().getAttribute("sessionId");
		if (loginId == null || !"manager".equals(loginId.toString())) {
			request.setAttribute("t_msg", "관리자만 접근할 수 있습니다.");
			request.setAttribute("t_url", request.getContextPath() + "/index");
			request.getRequestDispatcher("common_alert.jsp").forward(request, response);
			return;
		}

		String viewPage = "";

		if (gubun.equalsIgnoreCase("memberList")) {

			CommonExecute cmd = new AdminMemberList();
			cmd.execute(request);
			viewPage = "admin/member_list.jsp";

		} else if (gubun.equalsIgnoreCase("contentWrite")) {

			// 단어/한자 등록 화면
			viewPage = "admin/Content_write.jsp";

		} else if (gubun.equalsIgnoreCase("wordSave")) {

			// 등록 처리는 POST 로만 허용
			if (!"POST".equalsIgnoreCase(request.getMethod())) {
				response.sendRedirect(request.getContextPath() + "/admin?t_gubun=contentWrite&t_type=word");
				return;
			}
			CommonExecute cmd = new AdminWordSave();
			cmd.execute(request);
			viewPage = "common_alert.jsp";

		} else if (gubun.equalsIgnoreCase("kanjiSave")) {

			if (!"POST".equalsIgnoreCase(request.getMethod())) {
				response.sendRedirect(request.getContextPath() + "/admin?t_gubun=contentWrite&t_type=kanji");
				return;
			}
			CommonExecute cmd = new AdminKanjiSave();
			cmd.execute(request);
			viewPage = "common_alert.jsp";

		} else {

			// 정의되지 않은 t_gubun 값이면 회원 목록으로
			CommonExecute cmd = new AdminMemberList();
			cmd.execute(request);
			viewPage = "admin/member_list.jsp";

		}

		RequestDispatcher rd = request.getRequestDispatcher(viewPage);
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}