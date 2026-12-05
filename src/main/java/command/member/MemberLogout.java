package command.member;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;

public class MemberLogout implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();

		session.invalidate();

		request.setAttribute("t_msg", "로그아웃되었습니다.");
		request.setAttribute("t_url", "index");

	}
}
