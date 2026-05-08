package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Subject;

public class SubjectDAO extends DAO {

    // 一覧取得
    public List<Subject> findBySchoolCd(
            String schoolCd
    ) throws Exception {

        List<Subject> list =
                new ArrayList<>();

        Connection con = getConnection();

        String sql =
            "SELECT CD, NAME " +
            "FROM SUBJECT " +
            "WHERE SCHOOL_CD = ?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, schoolCd);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Subject subject =
                    new Subject();

            subject.setCd(
                rs.getString("CD")
            );

            subject.setName(
                rs.getString("NAME")
            );

            list.add(subject);
        }

        rs.close();
        ps.close();
        con.close();

        return list;
    }

    // 1件取得
    public Subject findByCd(
            String cd
    ) throws Exception {

        Subject subject = null;

        Connection con = getConnection();

        String sql =
            "SELECT CD, NAME " +
            "FROM SUBJECT " +
            "WHERE CD = ?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, cd);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            subject = new Subject();

            subject.setCd(
                rs.getString("CD")
            );

            subject.setName(
                rs.getString("NAME")
            );
        }

        rs.close();
        ps.close();
        con.close();

        return subject;
    }

    // 新規登録
    public void insert(
            String schoolCd,
            String cd,
            String name
    ) throws Exception {

        Connection con = getConnection();

        String sql =
            "INSERT INTO SUBJECT " +
            "(SCHOOL_CD, CD, NAME) " +
            "VALUES (?, ?, ?)";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, schoolCd);
        ps.setString(2, cd);
        ps.setString(3, name);

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    // 更新
    public void update(
            String cd,
            String name
    ) throws Exception {

        Connection con = getConnection();

        String sql =
            "UPDATE SUBJECT " +
            "SET NAME = ? " +
            "WHERE CD = ?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setString(2, cd);

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    // 削除
    public void delete(
            String cd
    ) throws Exception {

        Connection con = getConnection();

        String sql =
            "DELETE FROM SUBJECT " +
            "WHERE CD = ?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, cd);

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}