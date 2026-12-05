package command.member;

import java.security.NoSuchAlgorithmException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.MemberDao;
import dto.MemberDto;

public class MemberLogin implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();
		
		String id = request.getParameter("t_id");
		String password = request.getParameter("t_password");
		
		try {
			password = dao.encryptSHA256(password);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}
		
		
		MemberDto dto = dao.memberLogin(id,password);
		
		String msg = "";
		String url = "";

		if(dto == null) {

			msg = "아이디 또는 비밀번호가 일치하지 않습니다.";
			url = "member?t_gubun=login";

		} else {

			HttpSession session = request.getSession();

			session.setAttribute("sessionId", dto.getId());
			session.setAttribute("sessionName", dto.getName());
			
			if(dto.getId().equals("manager")) {
			    session.setAttribute("sessionLevel", "top");
			}


			msg = dto.getName() + "님 환영합니다.";
			url = "index";
		}

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", url);

	}


}
