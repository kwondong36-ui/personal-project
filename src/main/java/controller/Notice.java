package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import command.notice.NoticeDelete;
import command.notice.NoticeSave;
import command.notice.NoticeUpdate;
import command.notice.NoticeView;
import command.notice.Noticelist;
import common.CommonExecute;
import common.CommonUtil;

/**
 * Servlet implementation class Notice
 */
@WebServlet("/Notice")
public class Notice extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public Notice() {
		super();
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

		if (gubun.equals("list")) {

			CommonExecute noti = new Noticelist();
			noti.execute(request);

			viewPage = "/notice/notice_list.jsp";

		} else if (gubun.equals("view")) {

			CommonExecute noti = new NoticeView();
			noti.execute(request);

			// 글이 없거나 번호가 잘못된 경우 NoticeView가 t_msg, t_url을 담아둠
			if (request.getAttribute("dto") == null) {

				viewPage = "common_alert.jsp";

			} else {

				viewPage = "/notice/notice_view.jsp";

			}

		} else if (gubun.equals("writeForm")) {

			HttpSession session = request.getSession();

			String sessionLevel = (String) session.getAttribute("sessionLevel");

			if (sessionLevel == null)
				sessionLevel = "";

			if (sessionLevel.equals("top")) {

				request.setAttribute("today", CommonUtil.getToday());

				viewPage = "/notice/notice_write.jsp";

			} else {

				request.setAttribute("t_msg", "관리자 메뉴 입니다.");

				request.setAttribute("t_url", "Notice");

				viewPage = "common_alert.jsp";

			}

		} else if (gubun.equals("save")) {

			CommonExecute noti = new NoticeSave();

			noti.execute(request);

			viewPage = "common_alert.jsp";

		} else if (gubun.equals("updateForm")) {

			HttpSession session = request.getSession();

			String sessionLevel = (String) session.getAttribute("sessionLevel");

			if (sessionLevel == null)
				sessionLevel = "";

			if (sessionLevel.equals("top")) {

				// t_gubun이 view가 아니므로 조회수는 오르지 않고 글 내용만 조회
				CommonExecute noti = new NoticeView();
				noti.execute(request);

				if (request.getAttribute("dto") == null) {

					viewPage = "common_alert.jsp";

				} else {

					viewPage = "/notice/notice_update.jsp";

				}

			} else {

				request.setAttribute("t_msg", "관리자 메뉴 입니다.");

				request.setAttribute("t_url", "Notice");

				viewPage = "common_alert.jsp";

			}

		} else if (gubun.equals("update")) {

			HttpSession session = request.getSession();

			String sessionLevel = (String) session.getAttribute("sessionLevel");

			if (sessionLevel == null)
				sessionLevel = "";

			if (sessionLevel.equals("top")) {

				CommonExecute noti = new NoticeUpdate();

				noti.execute(request);

			} else {

				request.setAttribute("t_msg", "관리자 메뉴 입니다.");

				request.setAttribute("t_url", "Notice");

			}

			viewPage = "common_alert.jsp";

		} else if (gubun.equals("delete")) {

			HttpSession session = request.getSession();

			String sessionLevel = (String) session.getAttribute("sessionLevel");

			if (sessionLevel == null)
				sessionLevel = "";

			if (sessionLevel.equals("top")) {

				CommonExecute noti = new NoticeDelete();

				noti.execute(request);

			} else {

				request.setAttribute("t_msg", "관리자 메뉴 입니다.");

				request.setAttribute("t_url", "Notice");

			}

			viewPage = "common_alert.jsp";

		} else {

			// 알 수 없는 t_gubun 값이면 목록으로 (viewPage가 비어 forward 오류가 나는 것을 방지)
			CommonExecute noti = new Noticelist();
			noti.execute(request);

			viewPage = "/notice/notice_list.jsp";

		}

		RequestDispatcher rd = request.getRequestDispatcher(viewPage);
		rd.forward(request, response);

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}