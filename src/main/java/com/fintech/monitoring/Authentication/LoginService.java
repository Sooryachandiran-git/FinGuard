package com.fintech.monitoring.Authentication;

import com.fintech.monitoring.Data_Base.DatabaseManager;
import com.fintech.monitoring.Model.UserModel;
import org.bson.Document;

public class LoginService {
    private DatabaseManager dbManager;

    public LoginService(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }

    public UserModel login(String username, String password) {
        Document userDoc = dbManager.getUserByUsername(username);
        if (userDoc != null && password.equals(userDoc.getString("password"))) {
            return new UserModel(userDoc.getString("username"), userDoc.getString("role"));
        }
        return null;
    }
}
