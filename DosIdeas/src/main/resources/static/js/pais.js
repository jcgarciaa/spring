function inicializar() {
	$("#comboMostrar").change(function() { refrescar($(this).val()); });
	$("#tpaises tbody tr").click(function() { $(this).addClass("bg-primary text-white").siblings().removeClass("bg-primary text-white"); });
}

function refrescar(cantidad) {
	var url = "/paises?size=" + cantidad;
	window.location.replace(url);
}

$(document).ready(function() {
	inicializar();
});
