package command.member;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.MemberDao;
import dto.MemberDto;

public class MemberMyPage implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		

		HttpSession session = request.getSession();
		

		String id = (String)session.getAttribute("sessionId");

		MemberDao dao = MemberDao.getDao();

		MemberDto dto = dao.memberView(id);

		request.setAttribute("dto", dto);

	}

		

	}


