package com.bank.card.form;

import org.apache.struts.action.ActionForm;

public class PaymentForm extends ActionForm {
    private double amount;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}