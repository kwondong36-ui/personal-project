package command.member;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.MemberDao;
import dto.MemberDto;

public class MemberUpdate implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();

		String id = request.getParameter("t_id");
		String password = request.getParameter("t_password");
		String name = request.getParameter("t_name");
		String email = request.getParameter("t_email");
		String purpose = request.getParameter("t_purpose");


		MemberDto dto = new MemberDto(
				id,
				password,
				name,
				email,
				purpose,
				"",
				""
		);


		int result = dao.memberUpdate(dto);


		String msg = "";
		String url = "";


		if(result == 1) {

			msg = "회원정보가 수정되었습니다.";
			url = "member?t_gubun=myPage";

		}else {

			msg = "회원정보 수정 실패";
			url = "member?t_gubun=myPage";

		}


		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", url);

	}


	

}
