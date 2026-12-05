package command.word;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.WordDao;
import dto.WordDto;

public class wordView implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		WordDao dao = WordDao.getdao();


		int no = Integer.parseInt(request.getParameter("t_no"));


		WordDto dto = dao.wordView(no);


		request.setAttribute("t_dto", dto);



	}

}
