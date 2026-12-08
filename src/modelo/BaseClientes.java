package modelo;

public class BaseClientes {
    private String[] nombres = new String[100];
    private String[] fechas = new String[100];
    private String[] profesiones = new String[100];
    private String[] resultados = new String[100];
    private int total = 0;

    public boolean guardar(String nombre, String fecha, String profesion, String resultado) {
        if (total < 100) {
            nombres[total] = nombre;
            fechas[total] = fecha;
            profesiones[total] = profesion;
            resultados[total] = resultado;
            total++;
            return true;
        }
        return false;
    }

    public int getTotal() {
        return total;
    }

    public String getNombre(int i) {
        return nombres[i];
    }

    public String getFecha(int i) {
        return fechas[i];
    }

    public String getProfesion(int i) {
        return profesiones[i];
    }

    public String getResultado(int i) {
        return resultados[i];
    }
}
