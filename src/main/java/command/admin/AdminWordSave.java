package command.admin;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import dao.WordDao;
import dto.WordDto;

/**
 * 관리자: 단어 등록
 * 접수: /admin?t_gubun=wordSave (POST)
 */
public class AdminWordSave implements CommonExecute {

	public void execute(HttpServletRequest request) {

		String ctx = request.getContextPath();
		String backUrl = ctx + "/admin?t_gubun=contentwrite&t_type=word";

		String word    = trim(request.getParameter("t_word"));
		String reading = trim(request.getParameter("t_reading"));
		String meaning = trim(request.getParameter("t_meaning"));
		String example = trim(request.getParameter("t_example"));
		String level   = trim(request.getParameter("t_jlpt_level"));

		// 서버 쪽 필수값 / 등급 검사 (JS 검사를 우회하는 경우 대비)
		if (word.equals("") || reading.equals("") || meaning.equals("") || !isLevel(level)) {
			request.setAttribute("t_msg", "필수 항목을 모두 올바르게 입력하세요.");
			request.setAttribute("t_url", backUrl);
			return;
		}

		// 단어: 한자/히라가나/가타카나만 허용
		if (!word.matches("[\\p{IsHan}々\\p{IsHiragana}\\p{IsKatakana}ー]+")) {
			request.setAttribute("t_msg", "단어 칸에는 일본어 단어(한자·히라가나·가타카나)만 입력할 수 있습니다.");
			request.setAttribute("t_url", backUrl);
			return;
		}

		// 한자 1글자는 한자 등록 메뉴로 안내
		if (word.matches("[\\p{IsHan}々]")) {
			request.setAttribute("t_msg", "한자 1글자는 한자 등록 메뉴에서 등록하세요.");
			request.setAttribute("t_url", ctx + "/admin?t_gubun=contentwrite&t_type=kanji");
			return;
		}

		// 읽기: 히라가나/가타카나만 허용
		if (!reading.matches("[\\p{IsHiragana}\\p{IsKatakana}ー]+")) {
			request.setAttribute("t_msg", "읽기에는 히라가나 또는 가타카나만 입력할 수 있습니다.");
			request.setAttribute("t_url", backUrl);
			return;
		}

		WordDao dao = WordDao.getdao();

		// 중복 확인 (같은 단어 + 같은 읽기)
		if (dao.existsWord(word, reading)) {
			request.setAttribute("t_msg", "이미 등록된 단어입니다.");
			request.setAttribute("t_url", backUrl);
			return;
		}

		int no = dao.getWordNo();
		WordDto dto = new WordDto(no, word, meaning, reading, example, level);

		int result = dao.wordSave(dto);

		if (result > 0) {
			request.setAttribute("t_msg", "단어가 등록되었습니다.");
			request.setAttribute("t_url", ctx + "/word?t_gubun=list");
		} else {
			request.setAttribute("t_msg", "단어 등록에 실패했습니다.");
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