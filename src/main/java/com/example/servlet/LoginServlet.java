package com.example.servlet;
import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import java.io.IOException;
@WebServlet("/login") public class LoginServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws IOException{
 if("admin".equals(req.getParameter("username"))&&"admin123".equals(req.getParameter("password"))){req.getSession(true).setAttribute("admin",true);resp.sendRedirect(req.getContextPath()+"/dashboard");}
 else resp.sendRedirect(req.getContextPath()+"/?error=1");
 }}