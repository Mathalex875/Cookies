<%--
  Created by IntelliJ IDEA.
  User: ASUS
  Date: 10/11/2025
  Time: 20:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulario de Login</title>
    <style>
        /* ===== RESET Y CONFIGURACIÓN GENERAL ===== */
        /* Elimina márgenes y paddings por defecto y establece box-sizing para todos los elementos */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        /* ===== ESTILOS DEL CUERPO ===== */
        /* Fondo con gradiente y centrado del contenido */
        body {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        /* ===== CONTENEDOR PRINCIPAL DEL LOGIN ===== */
        /* Tarjeta blanca con sombra y bordes redondeados */
        .login-container {
            background-color: white;
            border-radius: 15px;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
            width: 100%;
            max-width: 450px;
            overflow: hidden;
        }

        /* ===== CABECERA DEL LOGIN ===== */
        /* Sección superior con gradiente verde */
        .login-header {
            background: linear-gradient(135deg, #4CAF50, #45a049);
            color: white;
            padding: 25px;
            text-align: center;
        }

        /* Título principal */
        .login-header h1 {
            font-size: 28px;
            margin-bottom: 8px;
            font-weight: 600;
        }

        /* Texto descriptivo */
        .login-header p {
            font-size: 14px;
            opacity: 0.9;
        }

        /* ===== CUERPO DEL FORMULARIO ===== */
        /* Área de contenido del formulario */
        .login-body {
            padding: 30px;
        }

        /* ===== GRUPOS DE FORMULARIO ===== */
        /* Contenedor para cada campo del formulario */
        .form-group {
            margin-bottom: 20px;
        }

        /* Etiquetas de los campos */
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: 500;
            color: #333;
        }

        /* Contenedor para inputs con posicionamiento relativo */
        .input-container {
            position: relative;
        }

        /* ===== ESTILOS DE LOS CAMPOS DE ENTRADA ===== */
        /* Campos de texto y contraseña */
        input[type="text"],
        input[type="password"] {
            width: 100%;
            padding: 14px 15px;
            border: 2px solid #e1e5ee;
            border-radius: 8px;
            font-size: 16px;
            transition: all 0.3s ease;
            background-color: #f8f9fa;
        }

        /* Efectos al enfocar los campos */
        input[type="text"]:focus,
        input[type="password"]:focus {
            outline: none;
            border-color: #4CAF50;
            background-color: white;
            box-shadow: 0 0 0 3px rgba(76, 175, 80, 0.2);
        }

        /* ===== BOTÓN DE ENVÍO ===== */
        /* Estilos del botón principal */
        .submit-btn {
            width: 100%;
            padding: 14px;
            background: linear-gradient(135deg, #4CAF50, #45a049);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s ease;
            margin-top: 10px;
        }

        /* Efecto hover del botón */
        .submit-btn:hover {
            background: linear-gradient(135deg, #45a049, #4CAF50);
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(76, 175, 80, 0.4);
        }

        /* Efecto al hacer clic */
        .submit-btn:active {
            transform: translateY(0);
        }

        /* ===== PIE DEL FORMULARIO ===== */
        /* Sección inferior informativa */
        .login-footer {
            text-align: center;
            margin-top: 20px;
            padding-top: 20px;
            border-top: 1px solid #eaeaea;
        }

        .login-footer p {
            color: #6c757d;
            font-size: 14px;
        }

        /* ===== PANEL DE CREDENCIALES ===== */
        /* Caja informativa con credenciales de prueba */
        .credentials-hint {
            background-color: #e8f5e9;
            border-left: 4px solid #4CAF50;
            padding: 12px 15px;
            margin-bottom: 20px;
            border-radius: 4px;
            font-size: 14px;
        }

        .credentials-hint strong {
            color: #2e7d32;
        }

        /* ===== ANIMACIONES ===== */
        /* Animación de entrada suave */
        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translateY(20px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        /* Aplicar animación al contenedor */
        .login-container {
            animation: fadeIn 0.5s ease-out;
        }

        /* ===== DISEÑO RESPONSIVE ===== */
        /* Ajustes para dispositivos móviles */
        @media (max-width: 480px) {
            .login-container {
                border-radius: 10px;
            }

            .login-header {
                padding: 20px;
            }

            .login-body {
                padding: 20px;
            }
        }
    </style>
</head>
<body>
<!-- CONTENEDOR PRINCIPAL DEL FORMULARIO -->
<div class="login-container">

    <!-- CABECERA CON TÍTULO Y DESCRIPCIÓN -->
    <div class="login-header">
        <h1>Iniciar Sesión</h1>
        <p>Accede a tu cuenta administrativa</p>
    </div>

    <!-- CUERPO DEL FORMULARIO -->
    <div class="login-body">

        <!-- PANEL INFORMATIVO CON CREDENCIALES DE PRUEBA -->
        <div class="credentials-hint">
            <strong>Credenciales de prueba:</strong><br>
            Usuario: <strong>admin</strong> | Contraseña: <strong>12345</strong>
        </div>

        <!-- FORMULARIO DE LOGIN -->
        <form method="post" action="login">

            <!-- GRUPO: CAMPO DE USUARIO -->
            <div class="form-group">
                <label for="user">Usuario:</label>
                <div class="input-container">
                    <input type="text" id="user" name="user" placeholder="Ingresa tu usuario" required>
                </div>
            </div>

            <!-- GRUPO: CAMPO DE CONTRASEÑA -->
            <div class="form-group">
                <label for="password">Contraseña:</label>
                <div class="input-container">
                    <input type="password" id="password" name="password" placeholder="Ingresa tu contraseña" required>
                </div>
            </div>

            <!-- BOTÓN DE ENVÍO DEL FORMULARIO -->
            <button type="submit" class="submit-btn">Entrar al Sistema</button>
        </form>

        <!-- PIE DE PÁGINA INFORMATIVO -->
        <div class="login-footer">
            <p>Sistema de Gestión de Productos</p>
        </div>
    </div>
</div>
</body>
</html>
