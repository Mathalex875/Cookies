package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import models.Producto;
import service.ProductoService;
import service.ProductoServiceImplement;

/**
 * SERVLET DE AUTENTICACIÓN DE USUARIO
 *
 * Este servlet maneja el proceso de login y logout del sistema.
 * Utiliza cookies para mantener la sesión del usuario.
 *
 * Mapeado a dos URLs: "/login" y "/login.html"
 */
@WebServlet({"/login", "/login.html"})
public class LoginServlet extends HttpServlet {

    // ===== CONSTANTES DE CONFIGURACIÓN =====
    /**
     * Credenciales hardcodeadas para demostración.
     * En una aplicación real, estas deberían estar en una base de datos.
     */
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    // ===== MÉTODO GET =====
    /**
     * Maneja las solicitudes GET al endpoint de login.
     *
     * Comportamiento:
     * - Si el usuario YA tiene una cookie de sesión válida → Muestra página de bienvenida
     * - Si el usuario NO tiene cookie de sesión → Muestra formulario de login
     *
     * @param req  Objeto HttpServletRequest con la solicitud del cliente
     * @param resp Objeto HttpServletResponse para enviar la respuesta
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Configurar el tipo de contenido de la respuesta
        resp.setContentType("text/html;charset=UTF-8");

        // ===== VERIFICACIÓN DE COOKIES EXISTENTES =====
        // Obtener todas las cookies de la solicitud (si existen)
        Cookie[] cookies = req.getCookies() != null ? req.getCookies() : new Cookie[0];

        // Buscar la cookie llamada "username" usando Streams de Java
        Optional<String> cookieOptional = Arrays.stream(cookies)
                .filter(c -> "username".equals(c.getName()))  // Filtrar por nombre
                .map(Cookie::getValue)                        // Obtener el valor
                .findAny();                                   // Encontrar cualquier coincidencia

        // ===== LÓGICA DE REDIRECCIÓN BASADA EN COOKIES =====
        if (cookieOptional.isPresent()) {
            // CASO 1: Usuario YA está autenticado (tiene cookie)
            try (PrintWriter out = resp.getWriter()) {
                // Generar HTML dinámicamente para usuario autenticado
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=utf-8>");
                out.println("<title>Login " + cookieOptional.get() + " </title>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Login</h1>");
                out.println("<h2>Bienvenido a mi Sistema Usuario: " + cookieOptional.get() + " haz iniciado sesión</h2>");
                out.println("<br>");
                out.println("<a href='productos.html'> Ir a productos </a>");
                out.println("<br>");
                out.println("<a href='index.html'> Volver al inicio </a>");
                out.println("</body>");
                out.println("</html>");
            }
        } else {
            // CASO 2: Usuario NO está autenticado → Mostrar formulario de login
            getServletContext().getRequestDispatcher("/Login.jsp").forward(req, resp);
        }
    }

    // ===== MÉTODO POST =====
    /**
     * Maneja las solicitudes POST del formulario de login.
     *
     * Proceso:
     * 1. Obtiene usuario y contraseña del formulario
     * 2. Valida contra las credenciales predefinidas
     * 3. Si son válidas: crea cookie y redirige a productos
     * 4. Si son inválidas: muestra mensaje de error
     *
     * @param req  Objeto HttpServletRequest con los datos del formulario
     * @param resp Objeto HttpServletResponse para enviar la respuesta
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // ===== INICIALIZACIÓN DE SERVICIO =====
        // Obtener instancia del servicio de productos
        ProductoService service = new ProductoServiceImplement();
        List<Producto> productos = service.listar();

        // ===== OBTENCIÓN DE PARÁMETROS DEL FORMULARIO =====
        String username = req.getParameter("user");
        String password = req.getParameter("password");

        // ===== VALIDACIÓN DE CREDENCIALES =====
        if (username.equals(USERNAME) && password.equals(PASSWORD)) {
            // ===== CREDENCIALES VÁLIDAS =====

            // Crear nueva cookie de sesión con el nombre de usuario
            Cookie cookie = new Cookie("username", username);
            cookie.setMaxAge(3600); // Duración de 1 hora (3600 segundos)
            resp.addCookie(cookie); // Agregar cookie a la respuesta

            // ===== REDIRECCIÓN A PÁGINA DE PRODUCTOS =====
            // Usar sendRedirect para evitar reenvío del formulario al recargar
            resp.sendRedirect(req.getContextPath() + "/productos.html");

        } else {
            // ===== CREDENCIALES INVÁLIDAS =====

            // Configurar tipo de contenido para respuesta de error
            resp.setContentType("text/html;charset=UTF-8");

            try (PrintWriter out = resp.getWriter()) {
                // Generar página de error HTML
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=utf-8>");
                out.println("<title>Error de Login</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Error de autenticación</h1>");
                out.println("<p>Lo sentimos, usuario o contraseña incorrectos.</p>");
                out.println("<a href='login.html'>Volver a intentar</a>");
                out.println("</body>");
                out.println("</html>");
            }
        }
    }
}