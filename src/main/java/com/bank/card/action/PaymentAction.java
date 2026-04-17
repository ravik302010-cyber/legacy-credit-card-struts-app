package com.bank.card.action;

import javax.servlet.http.*;
import org.apache.struts.action.*;
import com.bank.card.form.PaymentForm;

public class PaymentAction extends Action {

    public ActionForward execute(
            ActionMapping mapping,
            ActionForm form,
            HttpServletRequest request,
            HttpServletResponse response) {

        PaymentForm paymentForm = (PaymentForm) form;

        request.setAttribute(
            "message",
            "Payment of INR " + paymentForm.getAmount() + " successful"
        );

        return mapping.findForward("success");
    }
}