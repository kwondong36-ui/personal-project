package command.notice;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.NoticeDao;
import dto.NoticeDto;

public class NoticeUpdate implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		NoticeDao dao = NoticeDao.getdao();

		String no = request.getParameter("t_no");
		String title = request.getParameter("t_title");
		String content = request.getParameter("t_content");

		NoticeDto dto = new NoticeDto(Integer.parseInt(no), 0, title, content, "", "");

		int result = dao.noticeUpdate(dto);

		String msg = result == 1 ? "공지사항 수정 성공" : "공지사항 수정 실패";

		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", "Notice");
		request.setAttribute("t_gubun", "view");
		request.setAttribute("t_no", no);
	}
}