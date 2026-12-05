package command.notice;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import common.CommonUtil;
import dao.NoticeDao;
import dto.NoticeDto;

public class NoticeSave implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		HttpSession session = request.getSession();


		String sessionId = 
				(String)session.getAttribute("sessionId");
		System.out.println("sessionId = " + sessionId);

		String title = request.getParameter("t_title");

		String content = request.getParameter("t_content");


		String today = CommonUtil.getTodayTime();



		NoticeDao dao = NoticeDao.getdao();


		int no = dao.getNoticeNo();


		NoticeDto dto = new NoticeDto(no, title, content, sessionId, today);





		int result = dao.noticeSave(dto);



		if(result == 1) {

			request.setAttribute("t_msg", "등록되었습니다.");

			request.setAttribute("t_url", "Notice?t_gubun=list");


		}else {

			request.setAttribute("t_msg", "등록 실패했습니다.");

			request.setAttribute("t_url", "Notice?t_gubun=writeForm");

		}


	}

	

}
