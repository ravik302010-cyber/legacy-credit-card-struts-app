package com.bank.card.action;

import javax.servlet.http.*;
import org.apache.struts.action.*;

public class CardSummaryAction extends Action {

    public ActionForward execute(
            ActionMapping mapping,
            ActionForm form,
            HttpServletRequest request,
            HttpServletResponse response) {

        request.setAttribute("cardNumber", "XXXX-XXXX-XXXX-4567");
        request.setAttribute("creditLimit", "500000");
        request.setAttribute("outstanding", "120000");
        request.setAttribute("dueDate", "25-Apr-2026");

        return mapping.findForward("success");
    }
}