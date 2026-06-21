package viduink.utils;

import java.time.LocalDate;

//Classe utilitária para operações relacionadas a datas:
public class DateUtils {

    //Método para verificar se uma data está vencida:
    public static boolean estaVencido(LocalDate dataValidade) {

        //Obtendo a data atual:
        var dataAtual = LocalDate.now();

        //Retornando o resultado da verificação:
        return dataValidade.isBefore(dataAtual);
    }

    //Método para verificar se uma data está próxima de vencer:
    public static boolean estaExpirando(LocalDate dataValidade, int diasLimite) {

        //Obtendo a data atual:
        var dataAtual = LocalDate.now();

        //Calculando a data limite:
        var limiteExpiracao = dataAtual.plusDays(diasLimite);

        //Retornando falso caso já esteja vencido:
        if (estaVencido(dataValidade)) {
            return false;
        }

        //Retornando o resultado da verificação:
        return (dataValidade.isEqual(dataAtual)
                || dataValidade.isAfter(dataAtual))
                && dataValidade.isBefore(limiteExpiracao);
    }
}
