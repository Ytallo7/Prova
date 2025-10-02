package hospital;

public class Main {
    public static void main(String[] args) {
        
        EstruturaDados<Paciente> emergencia = new Fila<>(5);
        EstruturaDados<Paciente> uti = new Pilha<>(5);
        EstruturaDados<Paciente> consultas = new Lista<>(5);

        Historico historico = new Historico();

        emergencia.adicionar(new Paciente("Ytallo", 21, "Emergencia"));
        emergencia.adicionar(new Paciente("Gabriel", 32, "Emergencia"));

        uti.adicionar(new Paciente("Jasinto", 98, "UTI"));
        uti.adicionar(new Paciente("Jocelina", 75, "UTI"));

        consultas.adicionar(new Paciente("Lindonalvo", 35, "Consulta"));
        consultas.adicionar(new Paciente("Caio", 105, "Consulta"));

        Paciente atendido1 = emergencia.remover();
        historico.registrar(atendido1);

        Paciente atendido2 = uti.remover();
        historico.registrar(atendido2);

        Paciente atendido3 = consultas.remover();
        historico.registrar(atendido3);

        emergencia.exibir();
        uti.exibir();
        consultas.exibir();

        historico.exibir();
    }
}