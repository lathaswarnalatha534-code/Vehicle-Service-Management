package com.example.servlet;
import com.example.service.ServiceStore; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import java.io.IOException; import java.time.LocalDate;
@WebServlet("/book") public class BookingServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws IOException{
 if(!Boolean.TRUE.equals(q.getSession().getAttribute("admin"))){p.sendRedirect(q.getContextPath()+"/");return;}
 try{ServiceStore.add(q.getParameter("customerName").trim(),q.getParameter("phone").trim(),q.getParameter("vehicleNumber").trim(),q.getParameter("vehicleModel").trim(),q.getParameter("serviceType"),LocalDate.parse(q.getParameter("bookingDate")));p.sendRedirect(q.getContextPath()+"/dashboard");}
 catch(RuntimeException ex){p.sendError(400,"Invalid booking details.");}
 }}