package command.member;

import javax.servlet.http.HttpServletRequest;


import common.CommonExecute;
import dao.MemberDao;
import dto.MemberDto;

public class MemberMyPageUpdate implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		MemberDao dao = MemberDao.getDao();

		String id = request.getParameter("t_id");

		MemberDto dto = dao.memberView(id);

		request.setAttribute("dto", dto);

	}

}
