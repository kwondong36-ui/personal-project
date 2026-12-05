package command.main;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.KanjiDao;
import dao.NoticeDao;
import dao.WordDao;
import dto.KanjiDto;
import dto.NoticeDto;
import dto.WordDto;

public class MainExcute implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		// 오늘의 한자
		KanjiDao kanjiDao = KanjiDao.getdao();
		KanjiDto kanjiDto = kanjiDao.todayKanji();
		request.setAttribute("todayKanji", kanjiDto);

		// 오늘의 단어
		WordDao wordDao = WordDao.getdao();
		WordDto wordDto = wordDao.todayWord();
		request.setAttribute("todayWord", wordDto);

		// 공지사항 최근 3건
		List<NoticeDto> all = NoticeDao.getdao().noticelist();
		List<NoticeDto> recent = all.size() > 3 ? all.subList(0, 3) : all;
		request.setAttribute("noticeList", recent);

	}

}