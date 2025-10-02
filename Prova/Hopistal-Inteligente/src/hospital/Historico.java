package hospital;

import java.util.ArrayList;
import java.util.List;

public class Historico {
    private List<String> atendimentos = new ArrayList<>();

    public void registrar(Paciente paciente) {
        atendimentos.add("Atendido: " + paciente);
    }

    public void exibir() {
        System.out.println(" Histórico de atendimentos:");
        for (String s : atendimentos) {
            System.out.println(s);
        }
    }
}