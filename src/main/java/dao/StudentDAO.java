package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Student;

/*public class StudentDAO extends DAO{
	public Student get(String no) 
		throws Exception {

	    Student student = null;

	    Connection con = getConnection();

	    PreparedStatement st = con.prepareStatement(
	    		"SELECT * FROM student WHERE no=?");

	    st.setString(1, no);

	    ResultSet rs = st.executeQuery();

	    if (rs.next()) {
	        student = new Student();
	        student.setNo(rs.getString("no"));
	        student.setName(rs.getString("name"));
	        student.setEnt_year(rs.getInt("ent_year"));
	        student.setClass_num(rs.getString("class_num"));
	        student.setIs_attend(rs.getBoolean("is_attend"));
	        student.setSchool_cd(rs.getString("school_cd"));
	    }

	    st.close();
	    con.close();

	    return student;
	}

	//public List<Student> findAll() {
		// TODO 自動生成されたメソッド・スタブ
		//return null;
	//}
	public List<Student> findAll() throws Exception {

	    List<Student> list = new java.util.ArrayList<>();

	    Connection con = getConnection();

	    PreparedStatement st = con.prepareStatement(
	        "SELECT * FROM student");

	    ResultSet rs = st.executeQuery();

	    while (rs.next()) {
	        Student s = new Student();

	        s.setNo(rs.getString("no"));
	        s.setName(rs.getString("name"));
	        s.setEnt_year(rs.getInt("ent_year"));
	        s.setClass_num(rs.getString("class_num"));
	        s.setIs_attend(rs.getBoolean("is_attend"));
	        s.setSchool_cd(rs.getString("school_cd"));

	        list.add(s);
	    }

	    rs.close();  
	    st.close();
	    con.close();

	    return list;
	}
	
	
	public List<Student> filter(String f1, String f2, String f3) throws Exception {

	    List<Student> list = new java.util.ArrayList<>();

	    Connection con = getConnection();

	    String sql = "SELECT * FROM student WHERE 1=1";

	    if (f1 != null && !f1.equals("0")) {
	        sql += " AND ent_year = ?";
	    }

	    if (f2 != null && !f2.equals("0")) {
	        sql += " AND class_num = ?";
	    }

	    if (f3 != null) {
	        sql += " AND is_attend = true";
	    }

	    PreparedStatement st = con.prepareStatement(sql);

	    int i = 1;

	    if (f1 != null && !f1.equals("0")) {
	        st.setInt(i++, Integer.parseInt(f1));
	    }

	    if (f2 != null && !f2.equals("0")) {
	        st.setString(i++, f2);
	    }

	    ResultSet rs = st.executeQuery();

	    while (rs.next()) {
	        Student s = new Student();

	        s.setNo(rs.getString("no"));
	        s.setName(rs.getString("name"));
	        s.setEnt_year(rs.getInt("ent_year"));
	        s.setClass_num(rs.getString("class_num"));
	        s.setIs_attend(rs.getBoolean("is_attend"));
	        s.setSchool_cd(rs.getString("school_cd"));

	        list.add(s);
	    }

	    rs.close();
	    st.close();
	    con.close();

	    return list;
	}
}*/

	
public class StudentDAO extends DAO {
	
	String baseSql= "select * from student where school_cd = ?";

	public Student get(String no) throws Exception {
		Student student = new Student();
		Connection con=getConnection();
		PreparedStatement st = con.prepareStatement("select * from student where no=?");
		// プリペアードステートメントに学生番号をバインド
		st.setString(1, no);
		ResultSet resultSet=st.executeQuery();
		// リストへの格納処理を実行
		if (resultSet.next()) {
			// 学生インスタンスに検索結果をセット
			student.setNo(resultSet.getString("no"));
			student.setName(resultSet.getString("name"));
			student.setEnt_year(resultSet.getInt("ent_year"));
			student.setClass_num(resultSet.getString("class_num"));
			student.setIs_attend(resultSet.getBoolean("is_attend"));
			student.setSchool_cd(resultSet.getString("school_cd"));
		} else {
			student = null;//学生情報が存在しない場合はnullとする（新規登録）
		}
		st.close();
		con.close();
		return student;
	}
	
	public List<Student> postFilter(ResultSet ResultSet,School school) throws Exception{
		return null;
	}
	public List<Student> filter(String school_cd, int ent_year, String class_num, boolean is_attend) throws Exception{
		// リストを初期化
		List<Student> list = new ArrayList<>();
		// SQL文の条件
		String conditions = " and ent_year = ? and class_num = ?";
		String order = " order by no asc";
		// SQL文を在学フラグ
		String conditionIsAttend = "";
		// 在学フラグがtrueの場合
		if (is_attend) {
			conditionIsAttend = " and is_attend = true";
		}
		Connection con=getConnection();
		// プリペアードステートメントにSQL文をセット
		PreparedStatement st = con.prepareStatement(baseSql + conditions + conditionIsAttend + order);
		// プリペアードステートメントにバインド
		st.setString(1, school_cd);
		st.setInt(2, ent_year);
		st.setString(3, class_num);

		// プリペアードステートメントを実行
		ResultSet resultSet=st.executeQuery();
		// リストへの格納処理を実行
		while (resultSet.next()) {
			// 学生インスタンスを初期化
			Student student = new Student();
			// 学生インスタンスに検索結果をセット
			student.setNo(resultSet.getString("no"));
			student.setName(resultSet.getString("name"));
			student.setEnt_year(resultSet.getInt("ent_year"));
			student.setClass_num(resultSet.getString("class_num"));
			student.setIs_attend(resultSet.getBoolean("is_attend"));
			student.setSchool_cd(resultSet.getString("school_cd"));
			// リストに追加
			list.add(student);
		}
		st.close();
		con.close();
		System.out.println(list);
		return list;
		
	}
	public List<Student> filter(String school_cd, int entYear, boolean isAttend) throws Exception{
		// リストを初期化
		List<Student> list = new ArrayList<>();
		// SQL文の条件
		String conditions = " and ent_year = ?";
		String order = " order by no asc";
		// SQL文を在学フラグ
		String conditionIsAttend = "";
		// 在学フラグがtrueの場合
		if (isAttend) {
			conditionIsAttend = " and is_attend = true";
		}
		Connection con=getConnection();
		// プリペアードステートメントにSQL文をセット
		PreparedStatement st = con.prepareStatement(baseSql + conditions + conditionIsAttend + order);
		// プリペアードステートメントにバインド
		st.setString(1, school_cd);
		st.setInt(2, entYear);
		// プリペアードステートメントを実行
		ResultSet resultSet=st.executeQuery();
		// リストへの格納処理を実行
		while (resultSet.next()) {
			// 学生インスタンスを初期化
			Student student = new Student();
			// 学生インスタンスに検索結果をセット
			student.setNo(resultSet.getString("no"));
			student.setName(resultSet.getString("name"));
			student.setEnt_year(resultSet.getInt("ent_year"));
			student.setClass_num(resultSet.getString("class_num"));
			student.setIs_attend(resultSet.getBoolean("is_attend"));
			student.setSchool_cd(resultSet.getString("school_cd"));
			// リストに追加
			list.add(student);
		}
		st.close();
		con.close();
		return list;
	}
	public List<Student> filter(String school_cd,boolean isAttend) throws Exception{
		
		// リストを初期化
		List<Student> list = new ArrayList<>();
		// SQL文の条件
		String order = "order by no asc";
		// SQL文を在学フラグ
		String conditionIsAttend = "";
		// 在学フラグがtrueの場合
		if (isAttend) {
			conditionIsAttend = "and is_attend = true";
		}
		Connection con=getConnection();
		// プリペアードステートメントにSQL文をセット
		PreparedStatement st = con.prepareStatement(baseSql + conditionIsAttend + order);
		// プリペアードステートメントに学校コードをバインド
		st.setString(1, school_cd);
		// プリペアードステートメントを実行
		ResultSet resultSet=st.executeQuery();
		// リストへの格納処理を実行
		while (resultSet.next()) {
			// 学生インスタンスを初期化
			Student student = new Student();
			// 学生インスタンスに検索結果をセット
			student.setNo(resultSet.getString("no"));
			student.setName(resultSet.getString("name"));
			student.setEnt_year(resultSet.getInt("ent_year"));
			student.setClass_num(resultSet.getString("class_num"));
			student.setIs_attend(resultSet.getBoolean("is_attend"));
			student.setSchool_cd(resultSet.getString("school_cd"));
			// リストに追加
			list.add(student);
		}
		st.close();
		con.close();
		return list;	
	}	
	public boolean save(Student student) throws Exception {
		Connection con = getConnection();
		PreparedStatement st = null;
		// リザルトセット（不要）
		//ResultSet resultSet = null;
		
		//studentから取り出した学生番号でgetメソッドを実行
		//getメソッドは学生番号でstudentテーブルを検索するメソッド
		//studentテーブルに存在する→既にテーブルに存在する情報（変更）
		//studentテーブルに存在しない→新規登録
		Student old = get(student.getNo());
		if(old==null) {
			//oldがnullなので新規登録処理を実行
			st = con.prepareStatement("insert into student(no, name, ent_year, class_num, is_attend, school_cd) values(?, ?, ?, ?, ?, ?)");
			// プリペアードステートメントに値をバインド
			st.setString(1, student.getNo()); //q
			st.setString(2, student.getName());
			st.setInt(3, student.getEnt_year());
			st.setString(4, student.getClass_num());
			st.setBoolean(5, student.isIs_attend());
			st.setString(6, student.getSchool_cd());
		} else {
			// oldがnullじゃないので変更処理を実行
			st = con.prepareStatement("update student set name = ?, ent_year = ?, class_num = ?, is_attend = ? where no = ?");
			// プリペアードステートメントに値をバインド
			st.setString(1, student.getName());
			st.setInt(2, student.getEnt_year());
			st.setString(3, student.getClass_num());
			st.setBoolean(4, student.isIs_attend());
			st.setString(5, student.getNo());
		}
			// SQLの実行実行
		st.executeUpdate();
		st.close();
		con.close();		
		return true;		
	}	
}
