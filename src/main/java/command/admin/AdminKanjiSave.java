package command.admin;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.KanjiDao;
import dto.KanjiDto;

/**
 * 관리자: 한자 등록
 * 접수: /admin?t_gubun=kanjiSave (POST)
 */
public class AdminKanjiSave implements CommonExecute {

	public void execute(HttpServletRequest request) {

		String ctx = request.getContextPath();
		String backUrl = ctx + "/admin?t_gubun=contentwrite&t_type=kanji";

		String kanji   = trim(request.getParameter("t_kanji"));
		String onyomi  = trim(request.getParameter("t_onyomi"));
		String kunyomi = trim(request.getParameter("t_kunyomi"));
		String meaning = trim(request.getParameter("t_meaning"));
		String example = trim(request.getParameter("t_example"));
		String level   = trim(request.getParameter("t_jlpt_level"));

		// 서버 쪽 필수값 / 등급 검사 (JS 검사를 우회하는 경우 대비)
		if (kanji.equals("") || onyomi.equals("") || kunyomi.equals("") || meaning.equals("") || !isLevel(level)) {
			request.setAttribute("t_msg", "필수 항목을 모두 올바르게 입력하세요.");
			request.setAttribute("t_url", backUrl);
			return;
		}

		// 한자 1글자만 허용
		if (!kanji.matches("[\\p{IsHan}々]")) {
			request.setAttribute("t_msg", "한자 칸에는 한자 1글자만 입력할 수 있습니다.");
			request.setAttribute("t_url", backUrl);
			return;
		}

		// 음독: 가타카나만
		if (!onyomi.matches("[\\p{IsKatakana}ー]+")) {
			request.setAttribute("t_msg", "음독에는 가타카나만 입력할 수 있습니다.");
			request.setAttribute("t_url", backUrl);
			return;
		}

		// 훈독: 히라가나 + . - 、
		if (!kunyomi.matches("[\\p{IsHiragana}.\\-、]+")) {
			request.setAttribute("t_msg", "훈독에는 히라가나만 입력할 수 있습니다.");
			request.setAttribute("t_url", backUrl);
			return;
		}

		KanjiDao dao = KanjiDao.getdao();

		// 중복 확인
		if (dao.existsKanji(kanji)) {
			request.setAttribute("t_msg", "이미 등록된 한자입니다.");
			request.setAttribute("t_url", backUrl);
			return;
		}

		int no = dao.getKanjiNo();
		KanjiDto dto = new KanjiDto(no, kanji, meaning, onyomi, kunyomi, example, level);

		int result = dao.kanjiSave(dto);

		if (result > 0) {
			request.setAttribute("t_msg", "한자가 등록되었습니다.");
			request.setAttribute("t_url", ctx + "/kanji?t_gubun=list");
		} else {
			request.setAttribute("t_msg", "한자 등록에 실패했습니다.");
			request.setAttribute("t_url", backUrl);
		}
	}

	private String trim(String s) {
		return s == null ? "" : s.trim();
	}

	private boolean isLevel(String s) {
		return s.equals("N1") || s.equals("N2") || s.equals("N3");
	}
}