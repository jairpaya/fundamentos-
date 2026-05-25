<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro RSU</title>
    <style>
        .error { color: red; font-size: 0.8em; display: block; margin-bottom: 10px; }
        input { display: block; margin-top: 5px; width: 250px; }
        form { border: 1px solid #ccc; padding: 20px; width: 300px; border-radius: 8px; }
    </style>
</head>
<body>
    <h2>Formulario de Registro</h2>
    <form id="formulario">
        <label>Nombre:</label>
        <input type="text" id="nombre">
        <span id="errorNombre" class="error"></span>

        <label>Correo (Username):</label>
        <input type="email" id="correo">
        <span id="errorCorreo" class="error"></span>

        <label>Teléfono:</label>
        <input type="text" id="telefono">
        <span id="errorTelefono" class="error"></span>

        <label>Fecha de Nacimiento:</label>
        <input type="date" id="fecha">
        <span id="errorFecha" class="error"></span>

        <label>Contraseña:</label>
        <input type="password" id="password">
        <span id="errorPassword" class="error"></span>

        <button type="submit">Enviar Datos</button>
    </form>

    <script>
        // Aquí va el código de validaciones que enviaste al inicio
        // ... (Agrega el script de JS que ya tienes)
    </script>
</body>
</html>