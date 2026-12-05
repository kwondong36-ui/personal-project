package command.member;

import java.security.NoSuchAlgorithmException;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import common.CommonUtil;
import dao.MemberDao;
import dto.MemberDto;

public class MemberSave implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();

		String id = request.getParameter("t_id");
		String name = request.getParameter("t_name");

		if (id == null || id.trim().equals("")) {
			request.setAttribute("t_msg", "아이디를 입력하세요.");
			request.setAttribute("t_url", "member?t_gubun=join");
			return;
		}

		id = id.trim();

		if (dao.isDuplicateId(id)) {
			request.setAttribute("t_msg", "이미 존재하는 아이디입니다.");
			request.setAttribute("t_url", "member?t_gubun=join");
			return;
		}

		String password = request.getParameter("t_password");

		try {
			password = dao.encryptSHA256(password);

		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}


		String email = request.getParameter("t_email");
		String purpose = request.getParameter("t_purpose");

		String reg_date = CommonUtil.getTodayTime();


		MemberDto dto = new MemberDto(id, password,name,email,purpose,reg_date,"");


		int result = dao.memberSave(dto);


		String msg = result == 1 
				? name + "님 회원가입 되었습니다."
				: "회원가입 실패!";


		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", "member?t_gubun=login");

	}



	}
