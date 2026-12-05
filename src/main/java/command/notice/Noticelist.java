package command.notice;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.NoticeDao;
import dto.NoticeDto;

public class Noticelist implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		NoticeDao dao = NoticeDao.getdao();

		// 검색어 받기 (없으면 빈 문자열 = 전체 조회)
		String searchText = request.getParameter("t_searchText");
		if (searchText == null) searchText = "";
		searchText = searchText.trim();

		List<NoticeDto> arr = dao.noticelist(searchText);

		int pageSize = 10;   // 한 페이지에 보여줄 글 수
		int pageCount = 5;   // 하단에 보여줄 페이지 번호 수
		int currentPage = 1;

		try {
			String clickPage = request.getParameter("t_clickPage");
			if (clickPage != null && !clickPage.equals("")) {
				currentPage = Integer.parseInt(clickPage);
			}
		} catch (Exception e) {
			currentPage = 1;
		}

		int totalCount = arr.size();
		int totalPage = (totalCount + pageSize - 1) / pageSize;   // 올림 계산
		if (totalPage == 0) totalPage = 1;

		if (currentPage < 1) currentPage = 1;
		if (currentPage > totalPage) currentPage = totalPage;

		int startPage = ((currentPage - 1) / pageCount) * pageCount + 1;
		int endPage = Math.min(startPage + pageCount - 1, totalPage);

		int start = (currentPage - 1) * pageSize;
		int end = Math.min(start + pageSize, totalCount);

		List<NoticeDto> pageArr = new ArrayList<>();
		if (totalCount > 0) {
			pageArr = arr.subList(start, end);
		}

		request.setAttribute("t_arr", pageArr);
		request.setAttribute("t_clickPage", currentPage);
		request.setAttribute("t_totalPage", totalPage);
		request.setAttribute("t_totalCount", totalCount);
		request.setAttribute("t_startPage", startPage);
		request.setAttribute("t_endPage", endPage);
		request.setAttribute("t_searchText", searchText);   // JSP 검색창/페이징 링크용
	}
}