package command.notice;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.NoticeDao;

public class NoticeDelete implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		NoticeDao dao = NoticeDao.getdao();

		String no = request.getParameter("t_no");

		int result = dao.noticeDelete(Integer.parseInt(no));

		String msg = result == 1 ? "공지사항 삭제 성공" : "공지사항 삭제 실패";

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", "Notice");
	}
}