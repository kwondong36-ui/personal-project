package command.community;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.CommunityDao;

public class CommunitySave implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		// 작성자 id는 화면에서 받지 않고 로그인 세션에서 가져옴
		HttpSession session = request.getSession();
		String reg_id = (String) session.getAttribute("sessionId");

		String category = request.getParameter("t_category");
		String title = request.getParameter("t_title");
		String content = request.getParameter("t_content");


		// 로그인 안 했거나 빈 값이면 저장하지 않음
		if(reg_id == null || title == null || title.trim().equals("")
				|| content == null || content.trim().equals("")) {
			return;
		}


		// 정해진 분류만 허용
		if(category == null
				|| !(category.equals("질문") || category.equals("공부후기") || category.equals("자유"))) {
			category = "자유";
		}


		CommunityDao dao = CommunityDao.getdao();

		int no = dao.getCommunityNo();

		dao.communitySave(no, category, title.trim(), content.trim(), reg_id);

	}

}