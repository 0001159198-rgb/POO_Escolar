class Aluno {
    private String nome;
    private int idade;
    private String curso;
    private double[] notas;
    private int quantidadeNotas;
    private boolean matriculado;
    private String matricula; // ← novo atributo

    // Construtor
    public Aluno(String nome, int idade, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false;
        this.matricula = gerarMatricula(); // cria uma matrícula automaticamente
    }

    // Gera número de matrícula (simples exemplo)
    private String gerarMatricula() {
        int numeroAleatorio = (int) (Math.random() * 9000 + 1000); // de 1000 a 9999
        return "SI" + numeroAleatorio; // Ex: SI1234
    }

    // Matricular aluno
    public void matricular() {
        if (!matriculado) {
            matriculado = true;
            System.out.println(nome + " foi matriculado(a) com sucesso!");
            System.out.println("Matrícula: " + matricula);
        } else {
            System.out.println(nome + " já está matriculado(a).");
        }
    }

    // Cadastrar notas
    public void cadastrarNotas(double... notas) {
        if (!matriculado) {
            System.out.println("Não é possível cadastrar notas: o aluno não está matriculado.");
            return;
        }
        this.notas = notas;
        this.quantidadeNotas = notas.length;
        System.out.println("Notas cadastradas com sucesso!");
    }

    // Exibir informações
    public void exibirInformacoes() {
        System.out.println("\n---- INFORMAÇÕES DO ALUNO ----");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Matriculado: " + (matriculado ? "Sim" : "Não"));
        if (notas != null && quantidadeNotas > 0) {
            System.out.print("Notas: ");
            for (double n : notas) {
                System.out.print(n + " ");
            }
            System.out.println();
        }
        System.out.println("-------------------------------");
    }

    // Calcular média
    public double calcularMedia() {
        if (notas == null || quantidadeNotas == 0) {
            System.out.println("Nenhuma nota cadastrada.");
            return 0.0;
        }
        double soma = 0;
        for (double n : notas) soma += n;
        return soma / quantidadeNotas;
    }

    // Verificar aprovação
    public void verificarAprovacao() {
        double media = calcularMedia();
        if (media >= 6.0) {
            System.out.println("Aluno aprovado com média " + media);
        } else {
            System.out.println("Aluno reprovado com média " + media);
        }
    }

    // Cancelar matrícula
    public void cancelarMatricula() {
        if (matriculado) {
            matriculado = false;
            System.out.println(nome + " teve a matrícula cancelada.");
        } else {
            System.out.println("O aluno já não está matriculado.");
        }
    }
}
