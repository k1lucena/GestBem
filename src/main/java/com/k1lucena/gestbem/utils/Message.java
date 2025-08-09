package com.k1lucena.gestbem.utils;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

/**
 *
 * @author k1
 */
public class Message {

    public static void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().
                addMessage(null, new FacesMessage(severity, summary, detail));
    }

    public static void messageInfo(String msg) {
        addMessage(FacesMessage.SEVERITY_INFO, msg, msg);
    }

    public static void messageWarn(String msg) {
        addMessage(FacesMessage.SEVERITY_WARN, msg, msg);
    }

    public static void messageError(String msg) {
        addMessage(FacesMessage.SEVERITY_ERROR, msg, msg);
    }
}
