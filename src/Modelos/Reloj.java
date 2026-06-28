package Modelos;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Reloj extends Thread {

    private volatile String horaActual = "";
    private DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public void run() {
        while (true) {
            horaActual = LocalTime.now().format(formato);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
                break;
            }
        }
    }

    public String getHoraActual() {
        return horaActual;
    }
}