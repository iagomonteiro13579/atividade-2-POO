package atv02;

class AlunoRegular extends Aluno {
    public AlunoRegular(String m, String n, String e, String s) {
        super(m, n, e, s);
    }

    @Override
    public double calcularMensalidade() {
        return valorBase;
    }
}

class AlunoBolsista extends Aluno {
    public AlunoBolsista(String m, String n, String e, String s) {
        super(m, n, e, s);
    }

    @Override
    public double calcularMensalidade() {
        return valorBase - 300;
    }
}

class AlunoIntegral extends Aluno {
    public AlunoIntegral(String m, String n, String e, String s) {
        super(m, n, e, s);
    }

    @Override
    public double calcularMensalidade() {
        return valorBase + 300;
    }
}