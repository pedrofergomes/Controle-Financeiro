import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

public class ControleFinanceiro {
    private ArrayList<Lancamento> lancamentos;
    private int proximoId;

    public ControleFinanceiro() {
        this.lancamentos = new ArrayList<>();
        this.proximoId = 1;
    }

    public Lancamento adicionarLancamento(String descricao, BigDecimal valor, LocalDate data, TipoLancamento tipo, Categoria categoria) {
        Lancamento novo = new Lancamento(proximoId++, descricao, valor, data, tipo, categoria);
        lancamentos.add(novo);
        return novo;
    }

    public ArrayList<Lancamento> listarLancamentos() {
        return lancamentos;
    }

    public Lancamento buscarPorId(int id) {
        for (Lancamento l : lancamentos) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }

    public boolean alterarLancamento(int id, String novaDescricao, BigDecimal novoValor, LocalDate novaData, TipoLancamento novoTipo, Categoria novaCategoria) {
        Lancamento l = buscarPorId(id);
        if (l == null) {
            return false;
        }
        l.setDescricao(novaDescricao);
        l.setValor(novoValor);
        l.setData(novaData);
        l.setTipo(novoTipo);
        l.setCategoria(novaCategoria);
        return true;
    }

    public boolean excluirLancamento(int id) {
        Lancamento l = buscarPorId(id);
        if (l == null) {
            return false;
        }
        lancamentos.remove(l);
        return true;
    }

    public ArrayList<Lancamento> filtrarPorTipo(TipoLancamento tipo) {
        ArrayList<Lancamento> filtrados = new ArrayList<>();
        for (Lancamento l : lancamentos) {
            if (l.getTipo() == tipo) {
                filtrados.add(l);
            }
        }
        return filtrados;
    }

    public ArrayList<Lancamento> consultarPorPeriodo(LocalDate dataInicial, LocalDate dataFinal) {
        ArrayList<Lancamento> filtrados = new ArrayList<>();
        for (Lancamento l : lancamentos) {
            if (!l.getData().isBefore(dataInicial) && !l.getData().isAfter(dataFinal)) {
                filtrados.add(l);
            }
        }
        return filtrados;
    }

    public BigDecimal calcularTotalReceitas() {
        BigDecimal total = BigDecimal.ZERO;
        for (Lancamento l : lancamentos) {
            if (l.getTipo() == TipoLancamento.RECEITA) {
                total = total.add(l.getValor());
            }
        }
        return total;
    }

    public BigDecimal calcularTotalDespesas() {
        BigDecimal total = BigDecimal.ZERO;
        for (Lancamento l : lancamentos) {
            if (l.getTipo() == TipoLancamento.DESPESA) {
                total = total.add(l.getValor());
            }
        }
        return total;
    }

    public BigDecimal calcularSaldo() {
        return calcularTotalReceitas().subtract(calcularTotalDespesas());
    }
}
