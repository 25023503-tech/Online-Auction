package Network;

import AuthModule.AuthService;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

public class RequestParser {

    public static String handle(String request) {
        String[] parts = request.split(":");
        String action = parts[0];
        switch (action) {
            case "LOGIN":
                return handleLogin(parts);
            default:
                return "ERROR:Unknown action";
        }
    }
    private static String handleLogin(String[] parts) {
        try {
            String username = parts[1];
            String password = parts[2];
            String sessionId = AuthService.login(username, password);
            if (sessionId != null) return "OK:" + sessionId;
            else return "ERROR:Sai tên đăng nhập hoặc mật khẩu";
        } catch (Exception e) {
            return "ERROR:" + e.getMessage();
        }
    }}