package org.example.game.Exeptions;

public class DatabaseException extends org.example.game.Exeptions.GameExeption {
    public DatabaseException(String message, Throwable cause) {
        super(message + " : " + cause);
    }
}
