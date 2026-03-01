package com.smartparking.exception;

public class NoAvailableSpotException extends RuntimeException {
    public NoAvailableSpotException(String msg) { super(msg); }
}
