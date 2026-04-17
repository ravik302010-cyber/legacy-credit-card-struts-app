package com.bank.card.action;

import javax.servlet.http.*;
import org.apache.struts.action.*;
import com.bank.card.form.LoginForm;

public class LoginAction extends Action {

    public ActionForward execute(
            ActionMapping mapping,
            ActionForm form,
            HttpServletRequest request,
            HttpServletResponse response) {

        LoginForm loginForm = (LoginForm) form;

        if ("cust123".equals(loginForm.getCustomerId())
                && "password".equals(loginForm.getPassword())) {
            return mapping.findForward("success");
        }

        return mapping.findForward("failure");
    }
}