package command.notice;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.NoticeDao;
import dto.NoticeDto;

public class NoticeView implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		NoticeDao dao = NoticeDao.getdao();

		int no = 0;

		try {
			no = Integer.parseInt(request.getParameter("t_no"));
		} catch (Exception e) {
			no = 0;
		}

		String gubun = request.getParameter("t_gubun");

		NoticeDto dto = null;

		if (no > 0) {
			dto = dao.getNoticeView(no);
		}

		// 글이 없거나 번호가 잘못된 경우
		if (dto == null) {
			request.setAttribute("t_msg", "존재하지 않는 글입니다.");
			request.setAttribute("t_url", "Notice");
			return;
		}

		// 상세보기일 때만 조회수 증가
		if ("view".equals(gubun)) {

			int result = dao.setHitcount(no);
			if (result != 1) System.out.println("공지사항 조회수 증가 오류!");

			dto.setHit(dto.getHit() + 1);  // 화면에 보여줄 조회수도 1 증가
		}

		request.setAttribute("dto", dto);
	}

}