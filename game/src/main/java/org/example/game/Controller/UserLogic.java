package org.example.game.Controller;

import org.example.game.Database.Repository;

public class UserLogic {
    public static UserLogic instance;
    public static UserLogic getInstance() {
        if(instance == null) {
            instance = new UserLogic();
        }
        return instance;
    }

    Repository repository = Repository.getInstance();

    public void setName(String newName) {
        repository.updateUsername(newName);
    }
}
