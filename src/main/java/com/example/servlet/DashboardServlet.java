package com.example.servlet;
import com.example.model.ServiceRecord; import com.example.service.ServiceStore; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import java.io.*; import java.util.*;
@WebServlet("/dashboard") public class DashboardServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws IOException{
 if(!Boolean.TRUE.equals(req.getSession().getAttribute("admin"))){resp.sendRedirect(req.getContextPath()+"/");return;}
 resp.setContentType("text/html;charset=UTF-8"); PrintWriter o=resp.getWriter();
 o.println("<!doctype html><html><head><meta charset='UTF-8'><title>Vehicle Service Dashboard</title><link rel='stylesheet' href='styles.css'></head><body><main class='container'><header><div><h1>Vehicle Service Management</h1><p>Admin dashboard</p></div><a class='btn' href='logout'>Logout</a></header>");
 o.println("<section class='panel'><h2>Book a Service</h2><form action='book' method='post' class='grid'>");
 field(o,"Customer name","customerName","text"); field(o,"Phone (10 digits)","phone","tel"); field(o,"Vehicle number","vehicleNumber","text"); field(o,"Vehicle model","vehicleModel","text");
 o.println("<label>Service type<select name='serviceType'><option>General Service</option><option>Oil Change</option><option>Full Service</option><option>General Repair</option><option>Brake Service</option></select></label><label>Booking date<input type='date' name='bookingDate' required></label><button>Book Service</button></form></section>");
 o.println("<section class='panel'><h2>Service Records</h2><div class='scroll'><table><tr><th>ID</th><th>Customer</th><th>Phone</th><th>Vehicle</th><th>Model</th><th>Service</th><th>Date</th><th>Status</th><th>Estimate</th><th>Update</th></tr>");
 for(ServiceRecord r:ServiceStore.all()){o.printf("<tr><td>%d</td><td>%s</td><td>%s</td><td>%s</td><td>%s</td><td>%s</td><td>%s</td><td>%s</td><td>Rs. %d</td><td><form class='inline' action='status' method='post'><input type='hidden' name='id' value='%d'><select name='status'>",r.getId(),e(r.getCustomerName()),e(r.getPhone()),e(r.getVehicleNumber()),e(r.getVehicleModel()),e(r.getServiceType()),r.getBookingDate(),e(r.getStatus()),r.getEstimatedCost(),r.getId());
 for(String s:List.of("Pending","In Progress","Completed"))o.printf("<option %s>%s</option>",r.getStatus().equals(s)?"selected":"",s);
 o.println("</select><button class='small'>Save</button></form></td></tr>");}
 o.println("</table></div><p class='note'>Estimated charges only; final bill may vary after vehicle inspection. Data is stored in memory and resets after restart.</p></section></main></body></html>");
 }
 private void field(PrintWriter o,String label,String name,String type){o.printf("<label>%s<input type='%s' name='%s' required></label>",label,type,name);}
 private String e(String s){return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&#39;");}
}