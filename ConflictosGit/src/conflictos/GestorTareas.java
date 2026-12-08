package conflictos;

public class GestorTareas {
	public static String obtenerEstado(int tareasPendientes) {
		
		if(tareasPendientes == 0) {
			System.out.println("No hay tareas pendientes");
		}	else if(tareasPendientes >= 1 && tareasPendientes <= 10) {
			System.out.println("Hay: " + tareasPendientes + " tareas pendientes");
		}	else if(tareasPendientes > 10) {
			System.out.println("Acumulación de tareas");
		}
		return "Tareas pendientes: " + tareasPendientes;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(obtenerEstado(5));
	}

}
