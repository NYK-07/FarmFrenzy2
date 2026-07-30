package org.example.game.Exeptions;

public class DatabaseException extends GameExeption {
    public DatabaseException(String message, Throwable cause) {
        super(message + " : " + cause);
    }
}
