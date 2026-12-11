package br.com.alcidesthiago.enterprise.exception;

public class InvalidHourMeterException extends IllegalArgumentException {
    
    public InvalidHourMeterException(String msg){
        super(msg);
    }
}
