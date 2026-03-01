package com.smartparking.exception;

public class DuplicateCheckInException extends RuntimeException {
    public DuplicateCheckInException(String msg) { super(msg); }
}
