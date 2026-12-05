package command.kanji;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.KanjiDao;
import dto.KanjiDto;

public class KanjiView implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
        int no = Integer.parseInt(request.getParameter("t_no"));

        KanjiDao dao = KanjiDao.getdao();

        KanjiDto dto = dao.kanjiView(no);

        request.setAttribute("t_dto", dto);

	}

}
