import java.util.Scanner;

public class recursosHumanos {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String usuario = "admin";
        String contrasena = "rabanitosEmpresa09";
        int maxIntentos = 3;
        int intento = 1;
        boolean acceso = false;

        int maxEmpleados = 10;
        int totalEmpleados = 0;

        String[] numeros = new String[maxEmpleados];
        String[] nombres = new String[maxEmpleados];
        String[] puestos = new String[maxEmpleados];
        String[] departamentos = new String[maxEmpleados];
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado"};


        double[] sueldosHora = new double[maxEmpleados];
        boolean[] activos = new boolean[maxEmpleados];
        double[] pagos = new double[maxEmpleados]; // último recibo generado
        double[][] horas = new double[maxEmpleados][6]; // lunes a sábado

        while (intento <= maxIntentos && !acceso) {
            System.out.print("Usuario: ");
            String usuarioIngresado = teclado.nextLine();
            System.out.print("Contraseña: ");
            String contrasenaIngresada = teclado.nextLine();

            if (usuarioIngresado.equals(usuario) && contrasenaIngresada.equals(contrasena)) {
                acceso = true;
            } else {
                System.out.println("Credenciales incorrectas. Intentos restantes: "
                        + (maxIntentos - intento));
                intento++;
            }
        }

        if (!acceso) {
            System.out.println("Demasiados intentos fallidos. Solicitud rechazada.");
        } else {
            System.out.println("Acceso concedido. Bienvenido.");

            String opcion;
            do {
                System.out.println("\n.......... RABANNITO'S - RECURSOS HUMANOS ..........");
                System.out.println("1) Alta de empleado");
                System.out.println("2) Consulta general");
                System.out.println("3) Búsqueda individual");
                System.out.println("4) Modificar empleado");
                System.out.println("5) Baja de empleado");
                System.out.println("6) Captura de horas");
                System.out.println("7) Recibo de nómina");
                System.out.println("8) Salir");
                System.out.print("Elige una opción: ");
                opcion = teclado.nextLine().trim();

                switch (opcion) {

                    case "1": {
                        if (totalEmpleados >= maxEmpleados) {
                            System.out.println("Ya no hay espacio para más empleados.");
                        } else {

                            String numero = "";
                            boolean valido = false;
                            while (!valido) {
                                System.out.print("Número de empleado: ");
                                numero = teclado.nextLine().trim();
                                valido = true;

                                if (numero.length() == 0) {
                                    System.err.println("No puede quedar vacío.");
                                    valido = false;
                                } else {
                                    for (int i = 0; i < numero.length(); i++) {
                                        char c = numero.charAt(i);
                                        if (c < '0' || c > '9') {
                                            valido = false;
                                        }
                                    }
                                    if (!valido) {
                                        System.err.println("Solo se permiten números.");
                                    } else {
                                        for (int i = 0; i < totalEmpleados; i++) {
                                            if (numeros[i].equals(numero)) {
                                                valido = false;
                                            }
                                        }
                                        if (!valido) {
                                            System.err.println("Ese número ya existe.");
                                        }
                                    }
                                }
                            }

                            String nombre = "";
                            while (nombre.length() == 0) {
                                System.out.print("Nombre completo: ");
                                nombre = teclado.nextLine().trim();
                                if (nombre.length() == 0) {
                                    System.err.println("No puede quedar vacío.");
                                }
                            }

                            String puesto = "";
                            while (puesto.length() == 0) {
                                System.out.print("Puesto: ");
                                puesto = teclado.nextLine().trim();
                                if (puesto.length() == 0) {
                                    System.err.println("No puede quedar vacío.");
                                }
                            }

                            String departamento = "";
                            while (departamento.length() == 0) {
                                System.out.println("Departamento: 1. Producción  2. Almacén  3. Administración");
                                System.out.print("Elige (1-3): ");
                                String d = teclado.nextLine().trim();
                                if (d.equals("1")) {
                                    departamento = "Producción";
                                } else if (d.equals("2")) {
                                    departamento = "Almacén";
                                } else if (d.equals("3")) {
                                    departamento = "Administración";
                                } else {
                                    System.err.println("Opción no válida.");
                                }
                            }

                            double sueldo = 0;
                            while (sueldo <= 0) {
                                System.out.print("Sueldo por hora: ");
                                sueldo = teclado.nextDouble();
                                teclado.nextLine();
                                if (sueldo <= 0) {
                                    System.err.println("Debe ser mauor que 0.");
                                }
                            }

                            numeros[totalEmpleados] = numero;
                            nombres[totalEmpleados] = nombre;
                            puestos[totalEmpleados] = puesto;
                            departamentos[totalEmpleados] = departamento;
                            sueldosHora[totalEmpleados] = sueldo;
                            activos[totalEmpleados] = true;
                            totalEmpleados++;

                            System.out.println("Empleado registrado correctamente.");
                        }
                        break;
                    }

                    case "2": {
                        int mostrados = 0;
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (activos[i]) {
                                System.out.println("No. empleado: " + numeros[i]);
                                System.out.println("Nombre:       " + nombres[i]);
                                System.out.println("Puesto:       " + puestos[i]);
                                System.out.println("Departamento: " + departamentos[i]);
                                System.out.println("Sueldo/hora:  $" + sueldosHora[i]);
                                System.out.println("----------------------------------");
                                mostrados++;
                            }
                        }
                        if (mostrados == 0) {
                            System.err.println("No hay empleados registrados.");
                        }
                        break;
                    }

                    case "3": {
                        System.out.print("Número de empleado a buscar: ");
                        String buscado = teclado.nextLine().trim();
                        int pos = -1;
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (numeros[i].equals(buscado) && activos[i]) {
                                pos = i;
                            }
                        }
                        if (pos == -1) {
                            System.err.println("No se encontró el empleado.");
                        } else {
                            System.out.println("No. empleado: " + numeros[pos]);
                            System.out.println("Nombre:       " + nombres[pos]);
                            System.out.println("Puesto:       " + puestos[pos]);
                            System.out.println("Departamento: " + departamentos[pos]);
                            System.out.println("Sueldo/hora:  $" + sueldosHora[pos]);
                        }
                        break;
                    }

                    case "4": {
                        System.out.print("Número de empleado a modificar: ");
                        String buscado = teclado.nextLine().trim();
                        int pos = -1;
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (numeros[i].equals(buscado) && activos[i]) {
                                pos = i;
                            }
                        }
                        if (pos == -1) {
                            System.err.println("No se encontró el empleado.");
                        } else {
                            System.out.println("Modificando a " + nombres[pos]
                                    + " (el número de empleado no se puede cambiar).");

                            String nombre = "";
                            while (nombre.length() == 0) {
                                System.out.print("Nuevo nombre completo: ");
                                nombre = teclado.nextLine().trim();
                                if (nombre.length() == 0) {
                                    System.err.println("Error: no puede quedar vacío.");
                                }
                            }

                            String puesto = "";
                            while (puesto.length() == 0) {
                                System.out.print("Nuevo puesto: ");
                                puesto = teclado.nextLine().trim();
                                if (puesto.length() == 0) {
                                    System.err.println("Error: no puede quedar vacío.");
                                }
                            }

                            String departamento = "";
                            while (departamento.length() == 0) {
                                System.out.println("Departamento: 1. Producción  2. Almacén  3. Administración");
                                System.out.print("Elige (1-3): ");
                                String d = teclado.nextLine().trim();
                                if (d.equals("1")) {
                                    departamento = "Producción";
                                } else if (d.equals("2")) {
                                    departamento = "Almacén";
                                } else if (d.equals("3")) {
                                    departamento = "Administración";
                                } else {
                                    System.err.println("Opción no válida.");
                                }
                            }

                            double sueldo = 0;
                            while (sueldo <= 0) {
                                System.out.print("Nuevo sueldo por hora: ");
                                sueldo = teclado.nextDouble();
                                teclado.nextLine();
                                if (sueldo <= 0) {
                                    System.err.println("Error: debe ser mayor que 0.");
                                }
                            }

                            nombres[pos] = nombre;
                            puestos[pos] = puesto;
                            departamentos[pos] = departamento;
                            sueldosHora[pos] = sueldo;
                            System.out.println("Datos actualizados.");
                        }
                        break;
                    }

                    teclado.close();
                }
            }
        }
    }
}


