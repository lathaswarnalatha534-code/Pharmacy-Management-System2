package com.example.pharmacy;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

@WebServlet("/pharmacy")
public class PharmacyServlet extends HttpServlet {
    private final List<Medicine> medicines = new ArrayList<>();
    private final List<Sale> sales = new ArrayList<>();
    private int nextId = 4;

    @Override public void init() {
        medicines.add(new Medicine(1,"Paracetamol 500mg","Tablet",2.50,100));
        medicines.add(new Medicine(2,"Cetirizine 10mg","Tablet",3.00,45));
        medicines.add(new Medicine(3,"Antiseptic Cream","Cream",35.00,8));
    }

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        render(req, resp, null);
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        String action=req.getParameter("action");
        String message="";
        try {
            if ("add".equals(action)) {
                String name=req.getParameter("name").trim();
                String category=req.getParameter("category").trim();
                double price=Double.parseDouble(req.getParameter("price"));
                int qty=Integer.parseInt(req.getParameter("quantity"));
                if(name.isEmpty() || category.isEmpty() || price<0 || qty<0) throw new IllegalArgumentException();
                medicines.add(new Medicine(nextId++,name,category,price,qty));
                message="Medicine added successfully.";
            } else if ("delete".equals(action)) {
                int id=Integer.parseInt(req.getParameter("id"));
                medicines.removeIf(m -> m.getId()==id);
                message="Medicine deleted (if it existed).";
            } else if ("update".equals(action)) {
                int id=Integer.parseInt(req.getParameter("id"));
                int qty=Integer.parseInt(req.getParameter("quantity"));
                for(Medicine m:medicines) if(m.getId()==id) m.setQuantity(qty);
                message="Stock quantity updated.";
            } else if ("sell".equals(action)) {
                int id=Integer.parseInt(req.getParameter("id"));
                int qty=Integer.parseInt(req.getParameter("quantity"));
                Medicine found=null;
                for(Medicine m:medicines) if(m.getId()==id) found=m;
                if(found==null || qty<=0 || found.getQuantity()<qty) {
                    message="Sale not completed. Check the medicine and available stock.";
                } else {
                    found.setQuantity(found.getQuantity()-qty);
                    sales.add(new Sale(found.getName(),qty,found.getPrice()*qty));
                    message="Sale recorded. Total: ₹"+String.format(Locale.US,"%.2f",found.getPrice()*qty);
                }
            }
        } catch(Exception ex) { message="Please enter valid details. Price and quantity must be non-negative."; }
        render(req,resp,message);
    }

    private void render(HttpServletRequest req,HttpServletResponse resp,String message) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out=resp.getWriter();
        out.println("<!doctype html><html><head><meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1'><title>Pharmacy Management</title><link rel='stylesheet' href='styles.css'></head><body>");
        out.println("<header><h1>💊 Pharmacy Management System</h1><p>Medicine inventory · Stock control · Sales</p></header><main>");
        if(message!=null) out.println("<div class='notice'>"+escape(message)+"</div>");
        out.println("<section class='panel'><h2>Add New Medicine</h2><form method='post' class='form-grid'><input type='hidden' name='action' value='add'><label>Medicine name<input name='name' required></label><label>Category<input name='category' placeholder='Tablet / Syrup / Cream' required></label><label>Price (₹)<input name='price' type='number' min='0' step='0.01' required></label><label>Quantity<input name='quantity' type='number' min='0' required></label><button>Add Medicine</button></form></section>");
        out.println("<section class='panel'><h2>Medicine Inventory</h2><div class='table-wrap'><table><tr><th>ID</th><th>Medicine</th><th>Category</th><th>Price</th><th>Stock</th><th>Update stock</th><th>Delete</th></tr>");
        for(Medicine m:medicines) {
            out.println("<tr><td>"+m.getId()+"</td><td>"+escape(m.getName())+"</td><td>"+escape(m.getCategory())+"</td><td>₹"+String.format(Locale.US,"%.2f",m.getPrice())+"</td><td>"+m.getQuantity()+(m.getQuantity()<=10?" <span class='low'>Low stock</span>":"")+"</td><td><form method='post' class='inline'><input type='hidden' name='action' value='update'><input type='hidden' name='id' value='"+m.getId()+"'><input name='quantity' type='number' min='0' value='"+m.getQuantity()+"' required><button class='small'>Save</button></form></td><td><form method='post'><input type='hidden' name='action' value='delete'><input type='hidden' name='id' value='"+m.getId()+"'><button class='danger small'>Delete</button></form></td></tr>");
        }
        out.println("</table></div></section>");
        out.println("<section class='panel'><h2>Record a Sale</h2><form method='post' class='form-grid'><input type='hidden' name='action' value='sell'><label>Medicine<select name='id' required>");
        for(Medicine m:medicines) out.println("<option value='"+m.getId()+"'>"+escape(m.getName())+" (stock: "+m.getQuantity()+")</option>");
        out.println("</select></label><label>Quantity sold<input name='quantity' type='number' min='1' required></label><button>Record Sale</button></form></section>");
        out.println("<section class='panel'><h2>Sales History</h2><div class='table-wrap'><table><tr><th>Medicine</th><th>Quantity</th><th>Total</th><th>Date &amp; Time</th></tr>");
        for(int i=sales.size()-1;i>=0;i--){ Sale s=sales.get(i); out.println("<tr><td>"+escape(s.getMedicineName())+"</td><td>"+s.getQuantity()+"</td><td>₹"+String.format(Locale.US,"%.2f",s.getTotal())+"</td><td>"+s.getDate().toString().replace('T',' ')+"</td></tr>");}
        if(sales.isEmpty()) out.println("<tr><td colspan='4'>No sales recorded yet.</td></tr>");
        out.println("</table></div></section><footer>Demo application for learning purposes. Use only with appropriate professional and regulatory checks.</footer></main></body></html>");
    }
    private String escape(String s) {
        return s==null?"":s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&#39;");
    }
}
