/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/TagHandler.java to edit this template
 */
package ict.tag;

import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.JspFragment;
import javax.servlet.jsp.tagext.SimpleTagSupport;

/**
 *
 * @author s1919
 */
public class checkStatusHandler extends SimpleTagSupport {

    private String bookID;
    private String bookStatus;

    /**
     * Called by the container to invoke this tag. The implementation of this
     * method is provided by the tag library developer, and handles all tag
     * processing, body iteration, etc.
     */
    @Override
    public void doTag() throws JspException {
        JspWriter out = getJspContext().getOut();
        
        try {
            // TODO: insert code to write html before writing the body content.
            // e.g.:
            //
            // out.println("<strong>" + attribute_1 + "</strong>");
            // out.println("    <blockquote>");

//            JspFragment f = getJspBody();
//            if (f != null) {
//                f.invoke(out);
//            }

            // TODO: insert code to write html after writing the body content.
            // e.g.:
            //
            // out.println("    </blockquote>");
            
            
            if ("Waiting to Accept".equalsIgnoreCase( bookStatus)) {

                out.println("<a id='aBtn' href=\"HandleBooking?action=confirmRequest&id=" + bookID + "&bookStatus="+ bookStatus  +" \">Confirm Request</a>");
                              
            } else if ("Waiting for payment".equalsIgnoreCase( bookStatus)) {

            } else if ("Already paid".equalsIgnoreCase( bookStatus)) {
                
                out.println("<a id='aBtn' href=\"HandleBooking?action=confirmRequest&id=" + bookID + "&bookStatus="+ bookStatus  +" \">Confirm Request</a>");
                
            } else if ("confirmed".equalsIgnoreCase( bookStatus)) {
                out.println("<a id='aBtn' href=\"HandleBooking?action=checkIn&id=" + bookID + "\">Check-In</a>");
                out.println("<a id='aBtn' href=\"HandleBooking?action=checkOut&id=" + bookID + "\">Check-Out</a>");
                
            } else {
               out.println("No such type");
            }
            
        } catch (java.io.IOException ex) {
            throw new JspException("Error in checkStatusHandler tag", ex);
        }
    }

    public void setBookID(String bookID) {
        this.bookID = bookID;
    }

    public void setBookStatus(String bookStatus) {
        this.bookStatus = bookStatus;
    }
    
}
