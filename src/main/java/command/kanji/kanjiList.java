package command.kanji;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.KanjiDao;
import dto.KanjiDto;

public class kanjiList implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		KanjiDao dao = KanjiDao.getdao();

		String search = request.getParameter("t_search");

		List<KanjiDto> arr = dao.KanjiList(search);


		// 레벨 받기
		String level = request.getParameter("t_level");
		

		// 레벨 필터s
		if(level != null && !level.equals("")) {

			List<KanjiDto> levelArr = new ArrayList<KanjiDto>();

			for(KanjiDto dto : arr) {

				if(dto.getJlpt_level().equals(level)) {

					levelArr.add(dto);

				}

			}

			arr = levelArr;

		}


		// 검색 필터
		if(search != null && !search.trim().equals("")) {

			search = search.trim();

			List<KanjiDto> searchArr = new ArrayList<KanjiDto>();

			for(KanjiDto dto : arr) {


				if(dto.getKanji().contains(search)
						|| dto.getMeaning().contains(search)
						|| dto.getOnyomi().contains(search)
						|| dto.getKunyomi().contains(search)) {


					searchArr.add(dto);

				}

			}

			arr = searchArr;

		}



		int pageSize = 5;

		int currentPage = 1;


		String clickPage = request.getParameter("t_clickPage");


		try {

			if(clickPage != null && !clickPage.equals("")) {

				currentPage = Integer.parseInt(clickPage);

			}

		} catch(Exception e) {

			currentPage = 1;

		}



		int totalCount = arr.size();



		int totalPage = totalCount / pageSize;


		if(totalCount % pageSize != 0) {

			totalPage++;

		}


		if(totalPage == 0) {

			totalPage = 1;

		}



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





		// 데이터 위치
		int start = (currentPage - 1) * pageSize;


		int end = Math.min(start + pageSize, totalCount);



		List<KanjiDto> pageArr = new ArrayList<KanjiDto>();


		if(totalCount > 0) {

			pageArr = arr.subList(start, end);

		}





		request.setAttribute("t_arr", pageArr);

		request.setAttribute("t_clickPage", currentPage);

		request.setAttribute("t_totalPage", totalPage);

		request.setAttribute("t_totalCount", totalCount);

		request.setAttribute("t_startPage", startPage);

		request.setAttribute("t_endPage", endPage);

		request.setAttribute("t_level", level);

		request.setAttribute("t_search", search);

	}

}