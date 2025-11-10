class Alunos {
    public static void main(String[] args) {
        // 1. Cria o objeto aluno
        Aluno aluno1 = new Aluno("Maria", 20, "Sistemas de Informação");

        // 2. Matricula o aluno
        aluno1.matricular();

        // 3. Cadastra as notas
        aluno1.cadastrarNotas(8.5, 7.0, 9.0);

        // 4. Exibe informações
        aluno1.exibirInformacoes();

        // 5. Mostra a média e verifica aprovação
        aluno1.verificarAprovacao();

        // 6. Cancela a matrícula e testa o comportamento
        aluno1.cancelarMatricula();

        // Tenta cadastrar nota após cancelamento
        aluno1.cadastrarNotas(10.0);
    }
}

