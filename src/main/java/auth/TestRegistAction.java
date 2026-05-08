package auth;

import java.util.List;

import bean.Teacher;
import dao.ClassNumDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class TestRegistAction extends Action {
	public void execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {
		
		HttpSession session=request.getSession();
		Teacher teacher = (Teacher)session.getAttribute("teacher");
		ClassNumDAO classnumDAO = new ClassNumDAO();

		//dao実行の結果、↑クラス番号取得
		List<String> classnum = classnumDAO.filter(teacher.getSchool_cd());
		
		request.setAttribute("classnum", classnum);
		
	}
}