package servicio;

import modelo.Empleado;

import java.util.ArrayList;

public class EmpleadoServicio {

    private ArrayList<Empleado> empleados =
            new ArrayList<>();

    public void agregarEmpleado(Empleado empleado) {

        empleados.add(empleado);
    }

    public void mostrarEmpleados() {

        if (empleados.isEmpty()) {

            System.out.println("No hay empleados.");
            return;
        }

        for (Empleado e : empleados) {

            System.out.println("----------------");

            e.mostrarInformacion();
        }
    }

    public Empleado buscarPorCedula(String cedula) {

        for (Empleado e : empleados) {

            if (e.getCedula().equals(cedula)) {

                return e;
            }
        }

        return null;
    }

    public boolean cedulaExiste(String cedula) {

        for (Empleado e : empleados) {

            if (e.getCedula().equals(cedula)) {

                return true;
            }
        }

        return false;
    }

    public void eliminarEmpleado(String cedula) {

        Empleado empleado =
                buscarPorCedula(cedula);

        if (empleado != null) {

            empleados.remove(empleado);

            System.out.println(
                    "Empleado eliminado."
            );

        } else {

            System.out.println(
                    "Empleado no encontrado."
            );
        }
    }
}