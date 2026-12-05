package command.community;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.CommunityDao;
import dto.CommunityDto;

public class CommunityList implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		CommunityDao dao = CommunityDao.getdao();

		// 카테고리, 제목 검색어
		String category = request.getParameter("t_category");
		String word = request.getParameter("t_word");

		List<CommunityDto> arr = dao.communityList(category, word);


		// 한 페이지에 보여줄 개수
		int pageSize = 5;

		// 현재 페이지
		int currentPage = 1;

		String clickPage = request.getParameter("t_clickPage");

		try {

			if(clickPage != null && !clickPage.equals("")) {
				currentPage = Integer.parseInt(clickPage);
			}

		} catch(Exception e) {

			currentPage = 1;

		}


		// 전체 데이터 개수
		int totalCount = arr.size();

		// 전체 페이지 수
		int totalPage = totalCount / pageSize;

		if(totalCount % pageSize != 0) {
			totalPage++;
		}

		if(totalPage == 0) {
			totalPage = 1;
		}


		// 현재 페이지 보정
		if(currentPage < 1) {
			currentPage = 1;
		}

		if(currentPage > totalPage) {
			currentPage = totalPage;
		}


		// 페이지 번호 5개씩
		int pageCount = 5;

		int startPage = ((currentPage - 1) / pageCount) * pageCount + 1;

		int endPage = startPage + pageCount - 1;

		if(endPage > totalPage) {
			endPage = totalPage;
		}


		// 데이터 시작/끝 위치
		int start = (currentPage - 1) * pageSize;

		int end = Math.min(start + pageSize, totalCount);


		List<CommunityDto> pageArr = new ArrayList<CommunityDto>();

		if(totalCount > 0) {
			pageArr = arr.subList(start, end);
		}


		request.setAttribute("t_arr", pageArr);

		request.setAttribute("t_clickPage", currentPage);

		request.setAttribute("t_totalPage", totalPage);

		request.setAttribute("t_totalCount", totalCount);

		request.setAttribute("t_startPage", startPage);

		request.setAttribute("t_endPage", endPage);

	}

}