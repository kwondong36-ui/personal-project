package command.admin;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.MemberDao;
import dto.MemberDto;

public class AdminMemberList implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {

		String keyword = request.getParameter("t_keyword");
		if (keyword == null) {
			keyword = "";
		}

		// all(전체) / active(정상) / exit(탈퇴)
		String status = request.getParameter("t_status");
		if (status == null || status.equals("")) {
			status = "active";
		}

		ArrayList<MemberDto> memberList = MemberDao.getDao().memberList(keyword.trim());

		int totalCount = memberList.size();
		int exitCount = 0;
		for (MemberDto m : memberList) {
			if (m.getExit_date() != null) {
				exitCount++;
			}
		}

		request.setAttribute("memberList", memberList);
		request.setAttribute("totalCount", totalCount);
		request.setAttribute("exitCount", exitCount);
		request.setAttribute("activeCount", totalCount - exitCount);
		request.setAttribute("t_keyword", keyword);
		request.setAttribute("t_status", status);
	}
}