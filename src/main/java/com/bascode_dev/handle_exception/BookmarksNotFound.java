package com.bascode_dev.handle_exception;

public class BookmarksNotFound extends RuntimeException{
    public BookmarksNotFound(String message) {
        super(message);
    }
}
