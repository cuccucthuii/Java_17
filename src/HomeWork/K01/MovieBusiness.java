package HomeWork.K01;

import HomeWork.K01.Movie;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieBusiness {

    public static List<Movie> findAllMovies() {
        List<Movie> list = new ArrayList<>();
        String sql = "{CALL list_movies()}";

        try (
                Connection conn = ConnectionDB.openconnection();
                CallableStatement cs = conn.prepareCall(sql);
                ResultSet rs = cs.executeQuery()
        ) {
            while (rs.next()) {
                Movie movie = new Movie(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("director"),
                        rs.getInt("year")
                );
                list.add(movie);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static boolean createMovie(Movie movie) {
        String sql = "CALL add_movie(?,?,?)";
        try (
                Connection conn = ConnectionDB.openconnection();
                CallableStatement cs = conn.prepareCall(sql)
        ) {
            cs.setString(1, movie.getTitle());
            cs.setString(2, movie.getDirector());
            cs.setInt(3, movie.getYear());
            cs.execute();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static Movie findMovieById(int id) {
        String sql = "SELECT * FROM movies WHERE id = ?";
        try (
                Connection conn = ConnectionDB.openconnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Movie(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("director"),
                        rs.getInt("year")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean updateMovie(Movie movie) {
        String sql = "CALL update_movie(?,?,?,?)";
        try (
                Connection conn = ConnectionDB.openconnection();
                CallableStatement cs = conn.prepareCall(sql)
        ) {
            cs.setInt(1, movie.getId());
            cs.setString(2, movie.getTitle());
            cs.setString(3, movie.getDirector());
            cs.setInt(4, movie.getYear());
            cs.executeUpdate();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean deleteMovieById(int id) {
        String sql = "CALL delete_movie(?)";
        try (
                Connection conn = ConnectionDB.openconnection();
                CallableStatement cs = conn.prepareCall(sql)
        ) {
            cs.setInt(1, id);
            cs.executeUpdate();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
