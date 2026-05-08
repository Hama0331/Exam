package auth;

import java.util.List;

import bean.Subject;
import dao.SubjectDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class SubjectListAction extends Action {

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response
    ) throws Exception {

        SubjectDAO dao = new SubjectDAO();
        String mode = request.getParameter("mode");

        // 新規登録
        if ("insert".equals(mode)) {
        	dao.insert("tes", request.getParameter("cd"), request.getParameter("name"));
        }

        // 更新
        else if ("update".equals(mode)) {
        	dao.update(request.getParameter("cd"), request.getParameter("name"));
        }

        // 削除
        else if ("delete".equals(mode)) {
        	dao.delete(request.getParameter("cd"));
        }

        // 編集画面
        else if ("edit".equals(mode)) {
        	Subject subject = dao.findByCd(request.getParameter("cd"));

            request.setAttribute("subject", subject);
            request.getRequestDispatcher("/auth/subject_list.jsp").forward(request, response);

            return;
        }

        // 一覧取得
        List<Subject> subjectList = dao.findBySchoolCd("tes");

        request.setAttribute("subjectList", subjectList);
        request.getRequestDispatcher("subject_list.jsp").forward(request, response);
    }
}

