package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.ProductoService;
import service.ProductoServiceImplement;
import models.Producto;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@WebServlet({"/productos.xls","/productos.html","/producto.json"})
public class ProductosXlsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        ProductoService service = new ProductoServiceImplement();
        List<Producto> productos = service.listar();

        // Verificar si el usuario está logueado (tiene la cookie)
        Cookie[] cookies = req.getCookies() != null ? req.getCookies() : new Cookie[0];
        Optional<String> cookieOptional = Arrays.stream(cookies)
                .filter(c -> "username".equals(c.getName()))
                .map(Cookie::getValue)
                .findAny();

        boolean usuarioLogueado = cookieOptional.isPresent();

        resp.setContentType("text/html;charset=UTF-8");
        String servletPath = req.getServletPath();
        boolean esXls = servletPath.endsWith("xls");
        boolean esJson = servletPath.endsWith("json");

        if (esXls) {
            resp.setContentType("application/vnd.ms-excel");
            resp.setHeader("Content-Disposition", "attachment; filename=productos.xls");
        } else if (esJson) {
            resp.setContentType("application/json;charset=UTF-8");
        } else {
            resp.setContentType("text/html;charset=UTF-8");
        }

        try (PrintWriter out = resp.getWriter()) {
            if (esJson) {
                StringBuilder json = new StringBuilder();
                json.append("[\n");
                for (int i = 0; i < productos.size(); i++) {
                    Producto p = productos.get(i);
                    json.append("{\n");
                    json.append("    \"id\": ").append(p.getId()).append(",\n");
                    json.append("    \"nombre\": \"").append(p.getNombre()).append("\",\n");
                    json.append("    \"tipo\": \"").append(p.getTipo()).append("\",\n");
                    // En JSON también ocultamos el precio si no está logueado
                    if (usuarioLogueado) {
                        json.append("    \"precio\": ").append(p.getPrecio()).append("\n");
                    } else {
                        json.append("    \"precio\": \"***\"\n");
                    }
                    json.append("  }");
                    if (i < productos.size() - 1) {
                        json.append(",\n");
                    }
                }
                json.append("\n]");
                out.println(json.toString());
            } else {
                if (!esXls) {
                    out.println("<!DOCTYPE html>");
                    out.println("<html>");
                    out.println("<head>");
                    out.println("<meta charset='utf-8'>");
                    out.println("<title>Listado de productos</title>");
                    out.println("<style>");
                    out.println("body {");
                    out.println("font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;");
                    out.println("    background: linear-gradient(135deg, #a8edea, #fed6e3);");
                    out.println("    display: flex;");
                    out.println("    flex-direction: column;");
                    out.println("    align-items: center;");
                    out.println("    justify-content: center;");
                    out.println("    min-height: 100vh;");
                    out.println("    margin: 0;");
                    out.println("}");
                    out.println("h1 {");
                    out.println("    color: #333;");
                    out.println("    background-color: #fff;");
                    out.println("    padding: 15px 30px;");
                    out.println("    border-radius: 12px;");
                    out.println("    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.2);");
                    out.println("}");
                    out.println(".mensaje {");
                    out.println("    background-color: #fff3cd;");
                    out.println("    border: 1px solid #ffeaa7;");
                    out.println("    color: #856404;");
                    out.println("    padding: 10px;");
                    out.println("    border-radius: 5px;");
                    out.println("    margin: 10px 0;");
                    out.println("}");
                    out.println("table {");
                    out.println("    border-collapse: collapse;");
                    out.println("    width: 80%;");
                    out.println("    margin-top: 20px;");
                    out.println("    background-color: white;");
                    out.println("    border-radius: 10px;");
                    out.println("    overflow: hidden;");
                    out.println("    box-shadow: 0 4px 10px rgba(0,0,0,0.2);");
                    out.println("}");
                    out.println("th, td {");
                    out.println("    border: 1px solid #ddd;");
                    out.println("    text-align: center;");
                    out.println("    padding: 12px;");
                    out.println("}");
                    out.println("th {");
                    out.println("    background-color: #4CAF50;");
                    out.println("    color: white;");
                    out.println("}");
                    out.println("tr:nth-child(even) {background-color: #f2f2f2;}");
                    out.println("a {");
                    out.println("    display: inline-block;");
                    out.println("    margin: 10px;");
                    out.println("    padding: 10px 20px;");
                    out.println("    background-color: #4CAF50;");
                    out.println("    color: white;");
                    out.println("    text-decoration: none;");
                    out.println("    font-weight: bold;");
                    out.println("    border-radius: 8px;");
                    out.println("    transition: all 0.3s ease;");
                    out.println("}");
                    out.println("a:hover {");
                    out.println("    background-color: #45a049;");
                    out.println("    transform: scale(1.05);");
                    out.println("}");
                    out.println("</style>");
                    out.println("</head>");
                    out.println("<body>");
                    out.println("<h1>Listado de productos</h1>");

                    // Mostrar mensaje si no está logueado
                    if (!usuarioLogueado) {
                        out.println("<div class='mensaje'>");
                        out.println("⚠️ <strong>Para ver los precios, debes <a href='login.html'>iniciar sesión</a></strong>");
                        out.println("</div>");
                    } else {
                        out.println("<div style='background-color: #d4edda; color: #155724; padding: 10px; border-radius: 5px; margin: 10px 0;'>");
                        out.println("✅ <strong>Usuario: " + cookieOptional.get() + " - Precios visibles</strong>");
                        out.println("</div>");
                    }

                    out.println("<p><a href=\"" + req.getContextPath() + "/productos.xls" + "\">Exportar a excel</a></p>");
                    out.println("<p><a href=\"" + req.getContextPath() + "/producto.json" + "\">Mostrar JSON</a></p>");
                }

                out.println("<table>");
                out.println("<tr>");
                out.println("<th>ID</th>");
                out.println("<th>Nombre</th>");
                out.println("<th>Tipo</th>");
                out.println("<th>Precio</th>");
                out.println("</tr>");

                productos.forEach(p -> {
                    out.println("<tr>");
                    out.println("<td>" + p.getId() + "</td>");
                    out.println("<td>" + p.getNombre() + "</td>");
                    out.println("<td>" + p.getTipo() + "</td>");
                    // Mostrar precio solo si está logueado
                    if (usuarioLogueado) {
                        out.println("<td>$" + p.getPrecio() + "</td>");
                    } else {
                        out.println("<td>***</td>");
                    }
                    out.println("</tr>");
                });

                out.println("</table>");
                if (!esXls) {
                    out.println("<br>");
                    out.println("<a href='index.html'>Regresar</a>");
                    out.println("</body>");
                    out.println("</html>");
                }
            }
        }
    }
}