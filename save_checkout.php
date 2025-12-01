<?php
$conexion = new mysqli("localhost", "root", "", "mundocraft");

if ($conexion->connect_error) {
    die("Error de conexión: " . $conexion->connect_error);
}

$first = $_POST['first_name'];
$last = $_POST['last_name'];
$email = $_POST['email'];
$mobile = $_POST['mobile'];
$address1 = $_POST['address1'];
$address2 = $_POST['address2'];
$country = $_POST['country'];
$city = $_POST['city'];
$state = $_POST['state'];
$zip = $_POST['zip'];

$sql = "INSERT INTO checkout 
(first_name, last_name, email, mobile, address1, address2, country, city, state, zip) 
VALUES 
('$first', '$last', '$email', '$mobile', '$address1', '$address2', '$country', '$city', '$state', '$zip')";

if ($conexion->query($sql) === TRUE) {
    echo "Registro guardado correctamente.";
} else {
    echo "Error: " . $conexion->error;
}

$conexion->close();
?>
