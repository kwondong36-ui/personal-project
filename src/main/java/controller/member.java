package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.member.MemberExit;
import command.member.MemberFindPassword;
import command.member.MemberLogin;
import command.member.MemberLogout;
import command.member.MemberMyPage;
import command.member.MemberMyPageUpdate;
import command.member.MemberPasswordUpdate;
import command.member.MemberSave;
import command.member.MemberUpdate;
import common.CommonExecute;
import dao.MemberDao;

/**
 * Servlet implementation class member
 */
@WebServlet("/member")
public class member extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public member() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String gubun = request.getParameter("t_gubun");

		if (gubun == null || gubun.equals("")) {
			gubun = "login";
		}

		String viewPage = "";

		// 로그인 화면
		if (gubun.equals("login")) {

			viewPage = "member/login.jsp";

		// 회원가입 화면
		} else if (gubun.equals("join")) {

			viewPage = "member/join.jsp";

		} else if (gubun.equals("idCheck")) {
			String id = request.getParameter("t_id");
			boolean duplicate = false;

			if (id != null && !id.trim().equals("")) {
				duplicate = MemberDao.getDao().isDuplicateId(id.trim());
			}

			response.setContentType("text/plain; charset=UTF-8");
			response.setCharacterEncoding("UTF-8");
			response.getWriter().print(duplicate ? "사용불가" : "사용가능");
			return;

		} else if (gubun.equals("memberSave")) {

			CommonExecute mem = new MemberSave();
			mem.execute(request);
			viewPage = "common_alert.jsp";

		} else if (gubun.equals("memberLogin")) {

			CommonExecute mem = new MemberLogin();
			mem.execute(request);
			viewPage = "common_alert.jsp";

		} else if (gubun.equals("logout")) {

			CommonExecute mem = new MemberLogout();
			mem.execute(request);
			viewPage = "common_alert.jsp";

		} else if (gubun.equals("myPage")) {

			CommonExecute mem = new MemberMyPage();
			mem.execute(request);
			viewPage = "member/mypage.jsp";

		} else if (gubun.equals("myPageUpdate")) {

			CommonExecute mem = new MemberMyPageUpdate();
			mem.execute(request);
			viewPage = "member/member_update.jsp";

		} else if (gubun.equals("memberUpdate")) {

			CommonExecute mem = new MemberUpdate();
			mem.execute(request);
			viewPage = "common_alert.jsp";

		} else if (gubun.equals("memberExit")) {

			CommonExecute mem = new MemberExit();
			mem.execute(request);
			viewPage = "common_alert.jsp";

		} else if (gubun.equals("findPassword")) {

			if (request.getParameter("t_id") == null) {
				// 링크로 들어온 경우: 입력 화면만 보여줌
				viewPage = "member/password_find.jsp";
			} else {
				// 폼 제출: 회원 확인 후 알림 화면에서 변경 화면으로 이동
				CommonExecute command = new MemberFindPassword();
				command.execute(request);
				viewPage = "common_alert.jsp";
			}

		} else if (gubun.equals("changePassword")) {

			// 비밀번호 찾기를 거치지 않고 직접 접근하는 것을 막음
			if (request.getSession().getAttribute("find_id") == null) {
				viewPage = "member/password_find.jsp";
			} else {
				viewPage = "member/password_change.jsp";
			}

		} else if (gubun.equals("passwordUpdate")) {

			CommonExecute command = new MemberPasswordUpdate();
			command.execute(request);
			viewPage = "common_alert.jsp";

		}

		RequestDispatcher rd = request.getRequestDispatcher(viewPage);
		rd.forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
