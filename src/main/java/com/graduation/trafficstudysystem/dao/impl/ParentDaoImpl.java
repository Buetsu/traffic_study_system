package com.graduation.trafficstudysystem.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.graduation.trafficstudysystem.dao.ParentDao;
import com.graduation.trafficstudysystem.domain.po.Parent;
import com.graduation.trafficstudysystem.utils.DbUtil;

/**
 * 保護者情報データアクセス実装クラス
 */
public class ParentDaoImpl implements ParentDao {

    @Override
    public List<Parent> findAll() {
        final String sql = "SELECT id, first_name, last_name, create_time FROM parent ORDER BY create_time DESC";
        return queryList(sql, null);
    }

    @Override
    public List<Parent> search(String keyword) {
        final String sql = "SELECT id, first_name, last_name, create_time FROM parent " +
                "WHERE first_name LIKE ? OR last_name LIKE ? ORDER BY create_time DESC";
        return queryList(sql, ps -> {
            String like = "%" + keyword + "%";
            ps.setString(1, like);
            ps.setString(2, like);
        });
    }

    @Override
    public Parent findById(Long id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DbUtil.getConnection();
            ps = conn.prepareStatement("SELECT id, first_name, last_name, create_time FROM parent WHERE id = ?");
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return buildParent(rs);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询家长失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }
        return null;
    }

    @Override
    public Parent findByName(String firstName, String lastName) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DbUtil.getConnection();
            ps = conn.prepareStatement("SELECT id, first_name, last_name, create_time FROM parent WHERE first_name = ? AND last_name = ?");
            ps.setString(1, firstName);
            ps.setString(2, lastName);
            rs = ps.executeQuery();
            if (rs.next()) {
                return buildParent(rs);
            }
        } catch (Exception e) {
            throw new RuntimeException("根据姓名查询家长失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }
        return null;
    }

    @Override
    public int insert(Parent parent) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DbUtil.getConnection();
            ps = conn.prepareStatement("INSERT INTO parent(first_name, last_name, create_time) VALUES(?, ?, ?)");
            ps.setString(1, parent.getFirstName());
            ps.setString(2, parent.getLastName());
            ps.setTimestamp(3, Timestamp.valueOf(parent.getCreateTime()));
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("新增家长失败", e);
        } finally {
            DbUtil.close(conn, ps, null);
        }
    }

    @Override
    public int update(Parent parent) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DbUtil.getConnection();
            ps = conn.prepareStatement("UPDATE parent SET first_name = ?, last_name = ? WHERE id = ?");
            ps.setString(1, parent.getFirstName());
            ps.setString(2, parent.getLastName());
            ps.setLong(3, parent.getId());
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("更新家长失败", e);
        } finally {
            DbUtil.close(conn, ps, null);
        }
    }

    @Override
    public int delete(Long id) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DbUtil.getConnection();
            ps = conn.prepareStatement("DELETE FROM parent WHERE id = ?");
            ps.setLong(1, id);
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("删除家长失败", e);
        } finally {
            DbUtil.close(conn, ps, null);
        }
    }

    private List<Parent> queryList(String sql, StatementSetter setter) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Parent> parents = new ArrayList<>();
        try {
            conn = DbUtil.getConnection();
            ps = conn.prepareStatement(sql);
            if (setter != null) {
                setter.accept(ps);
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                parents.add(buildParent(rs));
            }
        } catch (Exception e) {
            throw new RuntimeException("查询家长列表失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }
        return parents;
    }

    private Parent buildParent(ResultSet rs) throws Exception {
        Parent parent = new Parent();
        parent.setId(rs.getLong("id"));
        parent.setFirstName(rs.getString("first_name"));
        parent.setLastName(rs.getString("last_name"));
        Timestamp createTime = rs.getTimestamp("create_time");
        if (createTime != null) {
            parent.setCreateTime(createTime.toLocalDateTime());
        }
        return parent;
    }

    @FunctionalInterface
    private interface StatementSetter {
        void accept(PreparedStatement ps) throws Exception;
    }
}

