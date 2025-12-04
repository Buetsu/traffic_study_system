package com.graduation.trafficstudysystem.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.graduation.trafficstudysystem.dao.AdminUserDao;
import com.graduation.trafficstudysystem.domain.po.AdminUser;
import com.graduation.trafficstudysystem.domain.vo.AdminUserVO;
import com.graduation.trafficstudysystem.utils.DbUtil;

/**
 * 管理者データアクセス実装クラス
 */
public class AdminUserDaoImpl implements AdminUserDao {
    
    @Override
    public AdminUser findByUserName(String userName) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        AdminUser adminUser = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "SELECT id, user_name, password, school_id, type, create_time " +
                        "FROM admin_user WHERE user_name = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, userName);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                adminUser = buildAdminUser(rs);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询管理员信息失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }
        
        return adminUser;
    }
    
    @Override
    public AdminUser findById(Long id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        AdminUser adminUser = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "SELECT id, user_name, password, school_id, type, create_time " +
                        "FROM admin_user WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                adminUser = buildAdminUser(rs);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询管理员信息失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }
        
        return adminUser;
    }
    
    @Override
    public int insert(AdminUser adminUser) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "INSERT INTO admin_user(user_name, password, school_id, type, create_time) " +
                        "VALUES(?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, adminUser.getUserName());
            ps.setString(2, adminUser.getPassword());
            if (adminUser.getSchoolId() != null) {
                ps.setLong(3, adminUser.getSchoolId());
            } else {
                ps.setNull(3, Types.BIGINT);
            }
            if (adminUser.getType() != null) {
                ps.setInt(4, adminUser.getType());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            if (adminUser.getCreateTime() != null) {
                ps.setTimestamp(5, Timestamp.valueOf(adminUser.getCreateTime()));
            } else {
                ps.setTimestamp(5, null);
            }
            
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("新增管理员失败", e);
        } finally {
            DbUtil.close(conn, ps);
        }
    }
    
    @Override
    public int update(AdminUser adminUser) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "UPDATE admin_user SET user_name=?, password=?, school_id=?, type=? WHERE id=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, adminUser.getUserName());
            ps.setString(2, adminUser.getPassword());
            if (adminUser.getSchoolId() != null) {
                ps.setLong(3, adminUser.getSchoolId());
            } else {
                ps.setNull(3, Types.BIGINT);
            }
            if (adminUser.getType() != null) {
                ps.setInt(4, adminUser.getType());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            ps.setLong(5, adminUser.getId());
            
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("更新管理员信息失败", e);
        } finally {
            DbUtil.close(conn, ps);
        }
    }
    
    @Override
    public int delete(Long id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "DELETE FROM admin_user WHERE id=?";
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("删除管理员失败", e);
        } finally {
            DbUtil.close(conn, ps);
        }
    }

    @Override
    public List<AdminUserVO> listWithSchool(String keyword) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<AdminUserVO> results = new ArrayList<>();

        try {
            conn = DbUtil.getConnection();
            StringBuilder sql = new StringBuilder();
            sql.append("SELECT au.id, au.user_name, au.password, au.school_id, au.type, au.create_time, ");
            sql.append("s.school_name ");
            sql.append("FROM admin_user au ");
            sql.append("LEFT JOIN school s ON au.school_id = s.id ");
            if (keyword != null && !keyword.trim().isEmpty()) {
                sql.append("WHERE au.user_name LIKE ? ");
            }
            sql.append("ORDER BY au.create_time DESC");

            ps = conn.prepareStatement(sql.toString());
            if (keyword != null && !keyword.trim().isEmpty()) {
                ps.setString(1, "%" + keyword.trim() + "%");
            }
            rs = ps.executeQuery();

            while (rs.next()) {
                AdminUserVO vo = new AdminUserVO();
                vo.setId(rs.getLong("id"));
                vo.setUserName(rs.getString("user_name"));
                vo.setPassword(rs.getString("password"));
                vo.setSchoolId(rs.getLong("school_id"));
                if (rs.wasNull()) {
                    vo.setSchoolId(null);
                }
                vo.setSchoolName(rs.getString("school_name"));
                vo.setType(rs.getInt("type"));
                if (rs.wasNull()) {
                    vo.setType(null);
                }
                Timestamp createTime = rs.getTimestamp("create_time");
                if (createTime != null) {
                    vo.setCreateTime(createTime.toLocalDateTime());
                }
                results.add(vo);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询管理员列表失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }

        return results;
    }

    private AdminUser buildAdminUser(ResultSet rs) throws Exception {
        AdminUser adminUser = new AdminUser();
        adminUser.setId(rs.getLong("id"));
        adminUser.setUserName(rs.getString("user_name"));
        adminUser.setPassword(rs.getString("password"));
        adminUser.setSchoolId(rs.getLong("school_id"));
        if (rs.wasNull()) {
            adminUser.setSchoolId(null);
        }
        adminUser.setType(rs.getInt("type"));
        if (rs.wasNull()) {
            adminUser.setType(null);
        }
        Timestamp createTime = rs.getTimestamp("create_time");
        if (createTime != null) {
            adminUser.setCreateTime(createTime.toLocalDateTime());
        }
        return adminUser;
    }
}


