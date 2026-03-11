import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class dataservlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        PrintWriter out = resp.getWriter();

        String p = req.getPathInfo();

        if(p == null){

            for(item i : databaseservice.getall()){
                out.println(i.id + " " + i.name + " " + i.price + " " + i.quantiti);
            }

        }else{

            int id = Integer.parseInt(p.substring(1));

            item x = databaseservice.getone(id);

            if(x != null){
                out.println(x.name + " " + x.price + " " + x.quantiti);
            }else{
                out.println("not founD");
            }

        }

    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String m = req.getParameter("method");

        if(m == null){

            int id = Integer.parseInt(req.getParameter("id"));
            String n = req.getParameter("name");
            double p = Double.parseDouble(req.getParameter("price"));
            int q = Integer.parseInt(req.getParameter("quantity"));

            item i = new item(id,n,p,q);

            databaseservice.add(i);
        }

        if("PUT".equals(m)){

            int id = Integer.parseInt(req.getParameter("id"));
            double p = Double.parseDouble(req.getParameter("price"));
            int q = Integer.parseInt(req.getParameter("quantity"));

            databaseservice.updatE(id,p,q);
        }

        if("DELETE".equals(m)){

            int id = Integer.parseInt(req.getParameter("id"));

            databaseservice.del(id);
        }

    }

}