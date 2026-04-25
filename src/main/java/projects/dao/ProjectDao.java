package projects.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import projects.entity.Project;
import projects.exception.DbException;
import java.util.List;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProjectDao {

    public Project insertProject(Project project) {
        String sql = ""
                + "INSERT INTO project "
                + "(project_name, estimated_hours, actual_hours, difficulty, notes) "
                + "VALUES "
                + "(?, ?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection()) {
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, project.getProjectName());
                stmt.setDouble(2, project.getEstimatedHours());
                stmt.setDouble(3, project.getActualHours());
                stmt.setInt(4, project.getDifficulty());
                stmt.setString(5, project.getNotes());

                stmt.executeUpdate();
                return project;
            }
        } catch (SQLException e) {
            throw new DbException("Error inserting project", e);
        }
    }
    public List<Project> fetchAllProjects() {
        String sql = "SELECT * FROM project";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Project> projects = new ArrayList<>();

            while (rs.next()) {
                Project project = new Project();

                project.setProjectId(rs.getInt("project_id"));
                project.setProjectName(rs.getString("project_name"));
                project.setEstimatedHours(rs.getDouble("estimated_hours"));
                project.setActualHours(rs.getDouble("actual_hours"));
                project.setDifficulty(rs.getInt("difficulty"));
                project.setNotes(rs.getString("notes"));

                projects.add(project);
            }

            return projects;

        } catch (SQLException e) {
            throw new DbException("Error fetching projects", e);
        }
    }
    public Project fetchProjectById(Integer projectId) {
        String sql = "SELECT * FROM project WHERE project_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, projectId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Project project = new Project();

                    project.setProjectId(rs.getInt("project_id"));
                    project.setProjectName(rs.getString("project_name"));
                    project.setEstimatedHours(rs.getDouble("estimated_hours"));
                    project.setActualHours(rs.getDouble("actual_hours"));
                    project.setDifficulty(rs.getInt("difficulty"));
                    project.setNotes(rs.getString("notes"));

                    return project;
                }
            }

            return null;

        } catch (SQLException e) {
            throw new DbException("Error fetching project", e);
        }
    }
    public void modifyProjectDetails(Project project) {
    	String sql = "UPDATE project SET project_name = ?, estimated_hours = ?, actual_hours = ?, difficulty = ?, notes = ? WHERE project_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, project.getProjectName());
            ps.setDouble(2, project.getEstimatedHours());
            ps.setDouble(3, project.getActualHours());
            ps.setInt(4, project.getDifficulty());
            ps.setString(5, project.getNotes());
            ps.setInt(6, project.getProjectId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DbException("Error updating project", e);
        }
    }
    public void deleteProject(Integer projectId) {
        String sql = "DELETE FROM project WHERE project_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, projectId);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DbException("Error deleting project", e);
        }
    }
}