$(document).ready(function() {
    cargarProductos();
});

function cargarProductos() {
    $.ajax({
        url: '/productos',
        type: 'GET',
        dataType: 'json',
        success: function(datos) {
            generarTabla(datos);
        },
        error: function() {
            $('#productos-contenedor').html('<p class="alert alert-danger">Error al cargar los productos</p>');
        }
    });
}

function generarTabla(datos) {
    if (datos.length === 0) {
        $('#productos-contenedor').html('<p class="alert alert-info">No hay productos disponibles</p>');
        return;
    }

    let tabla = '<table class="table table-dark table-striped">';
    tabla += '<thead><tr>';
    tabla += '<th>Código</th>';
    tabla += '<th>Nombre</th>';
    tabla += '<th>Descripción</th>';
    tabla += '<th>Categoría</th>';
    tabla += '</tr></thead>';
    tabla += '<tbody>';

    $.each(datos, function(index, producto) {
        tabla += '<tr>';
        tabla += '<td><strong>' + producto.codigo + '</strong></td>';
        tabla += '<td>' + producto.nombre + '</td>';
        tabla += '<td>' + producto.descripcion + '</td>';
        tabla += '<td>' + producto.categoria + '</td>';
        tabla += '</tr>';
    });

    tabla += '</tbody></table>';

    $('#productos-contenedor').html(tabla);
}
