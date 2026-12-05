package command.member;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.MemberDao;
import dto.MemberDto;

public class MemberFindPassword implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		MemberDao dao = MemberDao.getDao();

		String id = request.getParameter("t_id");
		String name = request.getParameter("t_name");
		String email = request.getParameter("t_email");


		MemberDto dto = dao.memberCheck(id, name, email);


		if(dto != null) {

			HttpSession session = request.getSession();

			session.setAttribute("find_id", id);


			request.setAttribute("t_msg",
					"회원 확인이 완료되었습니다.");

			request.setAttribute("t_url",
					"member?t_gubun=changePassword");


		} else {


			request.setAttribute("t_msg",
					"회원정보를 확인해주세요.");

			request.setAttribute("t_url",
					"member?t_gubun=findPassword");

		}

	}


	}


