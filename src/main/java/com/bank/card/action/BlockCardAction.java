package com.bank.card.action;

import javax.servlet.http.*;
import org.apache.struts.action.*;

public class BlockCardAction extends Action {

    public ActionForward execute(
            ActionMapping mapping,
            ActionForm form,
            HttpServletRequest request,
            HttpServletResponse response) {

        request.setAttribute("message", "Credit card blocked successfully");
        return mapping.findForward("success");
    }
}