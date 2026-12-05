package command.member;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import common.CommonUtil;
import dao.MemberDao;

public class MemberExit implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		
		MemberDao dao = MemberDao.getDao();

		HttpSession session = request.getSession();

		String id = (String)session.getAttribute("sessionId");


		int result = dao.memberExit(id, CommonUtil.getTodayTime());


		String msg = "";
		String url = "";


		if(result == 1){

			session.invalidate();

			msg = "탈퇴되었습니다.";
			url = "index.jsp";

		}else{

			msg = "탈퇴 실패";
			url = "member?t_gubun=myPage";

		}


		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", url);

	}
}
