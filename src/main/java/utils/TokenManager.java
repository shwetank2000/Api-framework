package utils;

import clients.AuthClient;

public class TokenManager {

    private static String token;

    public static String getToken() {
        if (token == null) {
            token = AuthClient.getAccessToken();
        }
        return token;
    }
}
