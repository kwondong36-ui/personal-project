package command.member;

import java.security.NoSuchAlgorithmException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.MemberDao;

public class MemberPasswordUpdate implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		MemberDao dao = MemberDao.getDao();

		HttpSession session = request.getSession();

		// 아이디는 폼이 아니라 비밀번호 찾기에서 저장한 세션 값을 사용
		String id = (String) session.getAttribute("find_id");
		String password = request.getParameter("t_password");

		// 잘못된 접근 (비밀번호 찾기를 거치지 않았거나 값이 비어 있음)
		if (id == null || password == null || password.trim().equals("")) {

			request.setAttribute("t_msg", "잘못된 접근입니다. 비밀번호 찾기부터 다시 진행해 주세요.");
			request.setAttribute("t_url", "member?t_gubun=findPassword");
			return;
		}

		// 회원가입 때 사용한 암호화와 동일하게 적용
		try {
			password = dao.encryptSHA256(password);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();

			request.setAttribute("t_msg", "비밀번호 처리 중 오류가 발생했습니다.");
			request.setAttribute("t_url", "member?t_gubun=changePassword");
			return;
		}

		int result = dao.passwordUpdate(id, password);

		if (result == 1) {

			// 사용이 끝난 세션 값 제거
			session.removeAttribute("find_id");

			request.setAttribute("t_msg", "비밀번호가 변경되었습니다.");
			request.setAttribute("t_url", "member?t_gubun=login");

		} else {

			request.setAttribute("t_msg", "비밀번호 변경에 실패했습니다.");
			request.setAttribute("t_url", "member?t_gubun=changePassword");

		}

	}

}


