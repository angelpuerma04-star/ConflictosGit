package conflictos;

public class GestorTareas {
	public static String obtenerEstado(int tareasPendientes) {
		if(tareasPendientes > 10) {
			System.out.println("Acumulación de tareas");
		}	else {
			System.out.println("Hay " + tareasPendientes);
		}
		return "Tareas pendientes: " + tareasPendientes;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(obtenerEstado(5));
	}

}
