import br.com.dio.desafio.dominio.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso = new Curso();
        curso.setTitulo("Curso java");
        curso.setDescricao(" curso  de java");
        curso.setCargaHoraria(8);

        Curso curso1 = new Curso();
        curso1.setTitulo("Curso c#");
        curso1.setDescricao(" curso  de c#");
        curso1.setCargaHoraria(4);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("mentoria java");
        mentoria.setDescricao("mentoria de java");
        mentoria.setData(LocalDate.now());

        System.out.println(curso);
        System.out.println(curso1);
        System.out.println(mentoria);

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp java developer");
        bootcamp.setDescricao("Bootcamp de java");
        bootcamp.getConteudos().add(curso);
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(mentoria);

        Dev devMaria = new Dev();
        devMaria.setNome("Maria");
        devMaria.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos inscritos" + devMaria.getConteudosInscritos());
        devMaria.progedir();
        devMaria.progedir();
        System.out.println("Conteudos inscritos" + devMaria.getConteudosInscritos());
        System.out.println("Conteudos concluido" + devMaria.getConteudosConcluidos());
        System.out.println("XP: " + devMaria.calcularTotalXp());

        System.out.println("--------------------");

        Dev devJonas = new Dev();
        devJonas.setNome("Jonas");
        devJonas.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos inscritos" + devJonas.getConteudosInscritos());
        devJonas.progedir();
        System.out.println("Conteudos inscritos" + devJonas.getConteudosInscritos());
        System.out.println("Conteudos concluido" + devJonas.getConteudosConcluidos());
        System.out.println("XP " + devJonas.calcularTotalXp());
    }
}
