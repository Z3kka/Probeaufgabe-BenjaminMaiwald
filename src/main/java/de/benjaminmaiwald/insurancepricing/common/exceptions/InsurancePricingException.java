package de.benjaminmaiwald.insurancepricing.common.exceptions;

public abstract class InsurancePricingException extends RuntimeException{
    protected InsurancePricingException(String message) {
        super(message);
    }
}
