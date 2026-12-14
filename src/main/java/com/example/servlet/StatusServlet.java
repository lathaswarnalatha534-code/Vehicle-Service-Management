package com.example.servlet;
import com.example.model.ServiceRecord; import com.example.service.ServiceStore; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import java.io.IOException; import java.util.Set;
@WebServlet("/status") public class StatusServlet extends HttpServlet {
 private static final Set<String> VALID=Set.of("Pending","In Progress","Completed");
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws IOException{
 if(!Boolean.TRUE.equals(q.getSession().getAttribute("admin"))){p.sendRedirect(q.getContextPath()+"/");return;}
 try{ServiceRecord r=ServiceStore.find(Integer.parseInt(q.getParameter("id")));String s=q.getParameter("status");if(r!=null&&VALID.contains(s))r.setStatus(s);p.sendRedirect(q.getContextPath()+"/dashboard");}
 catch(NumberFormatException e){p.sendError(400,"Invalid record ID.");}
 }}