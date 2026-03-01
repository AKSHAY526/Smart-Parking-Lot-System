package com.smartparking.exception;

public class InvalidTicketException extends RuntimeException {
    public InvalidTicketException(String msg) { super(msg); }
}
