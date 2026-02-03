package pt.pa.model;

import java.util.Objects;

/**
 * A classe Stop representa uma estação de transporte, ou parada, em um sistema de transporte público.
 * Cada instância da classe contém informações detalhadas sobre a estação, como o código da parada, o nome da parada,
 * as coordenadas geográficas (latitude e longitude), bem como as posições X e Y para a visualização gráfica da estação no mapa.
 *
 * A classe também oferece métodos para manipulação dessas informações, além de permitir comparações entre diferentes paradas e a geração
 * de representações em formato de string das mesmas.
 *
 *
 * <p>Esta classe pode ser utilizada para armazenar, manipular e exibir informações sobre as paradas em um sistema de transporte.</p>
 */
public class Stop {
    private String stopCode;
    private String stopName;
    private double latitude;
    private double longitude;
    private int posX;
    private int posY;

    /**
     * Construtor para criar uma instância da paragem de transporte.
     *
     * Este construtor inicializa todos os atributos necessários para definir uma paragem de transporte, incluindo
     * o código da paragem, o nome, a localização geográfica (latitude e longitude), e as coordenadas para exibição
     * no sistema gráfico (posX e posY).
     *
     * @param code O código da paragem, um identificador único.
     * @param name O nome da paragem.
     * @param latitude A latitude da paragem (posição geográfica norte-sul).
     * @param longitude A longitude da paragem (posição geográfica leste-oeste).
     * @param posX A coordenada X para exibição gráfica da paragem.
     * @param posY A coordenada Y para exibição gráfica da paragem.
     */
    public Stop(String code, String name, double latitude, double longitude, int posX, int posY) {
        this.stopCode = code;
        this.stopName = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.posX = posX;
        this.posY = posY;
    }

    /**
     * Retorna uma representação em string da estação com seu nome.
     *
     * Este método sobrescreve o método `toString` da classe `Object`. Ele retorna o nome da estação como uma string,
     * fornecendo uma forma simples de exibir a estação em um formato legível.
     *
     * @return O nome da estação como uma string.
     */
    @Override
    public String toString() {
        return String.format("%s", stopName);
    }

    /**
     * Retorna uma representação detalhada em string de toda a informação da estação.
     *
     * Este método fornece uma visão completa da estação, incluindo seu código, nome, coordenadas geográficas
     * (latitude e longitude) e posição no sistema de coordenadas (X e Y). É útil para exibir todas as informações
     * associadas à estação de forma legível.
     *
     * @return Uma string contendo todas as informações da estação, incluindo código, nome, latitude, longitude,
     *         e as coordenadas X e Y.
     */
    //Alterar para ser o toString se for preciso mostrar a informação toda
    public String toStringAll() {
        return String.format("%s, %s : %f, %f - (X: %d, Y: %d)", stopCode, stopName, latitude, longitude, posX, posY);
    }


    /**
     * Retorna o código da estação.
     *
     * Este método retorna o código único da estação, que é um identificador utilizado para referenciar a estação de forma única.
     *
     * @return O código da estação.
     */
    public String getStopCode() { return stopCode; }

    /**
     * Define o código da estação.
     *
     * Este método define o código único da estação, que será usado para identificar a estação de forma exclusiva no sistema.
     *
     * @param stopCode O código a ser atribuído à estação.
     */
    public void setStopCode(String stopCode) { this.stopCode = stopCode; }
    /**
     * Retorna o nome da estação.
     *
     * Este método retorna o nome da estação, que é uma descrição textual da estação.
     *
     * @return O nome da estação.
     */
    public String getStopName() { return stopName; }
    /**
     * Define o nome da estação.
     *
     * Este método define o nome da estação, que é uma descrição textual usada para identificar a estação.
     *
     * @param stopName O nome a ser atribuído à estação.
     */
    public void setStopName(String stopName) { this.stopName = stopName; }
    /**
     * Retorna a coordenada de latitude da estação.
     *
     * Este método retorna a latitude geográfica da estação, que é uma medida vertical que define a localização da estação
     * na superfície terrestre.
     *
     * @return A coordenada de latitude da estação.
     */
    public double getLatitude() { return latitude; }
    /**
     * Define a coordenada de latitude da estação.
     *
     * Este método configura a coordenada de latitude da posição da estação, que representa a posição geográfica
     * vertical da estação em um sistema de coordenadas geográficas (longitude e latitude).
     *
     * @param latitude O novo valor para a coordenada de latitude da estação.
     */
    public void setLatitude(double latitude) { this.latitude = latitude; }

    /**
     * Retorna a coordenada de longitude da estação.
     *
     * Este método acessa e retorna o valor da coordenada de longitude, que representa a posição geográfica horizontal
     * da estação em um sistema de coordenadas geográficas (longitude e latitude).
     *
     * @return A coordenada de longitude (valor do tipo `double`) da estação.
     */
    public double getLongitude() { return longitude; }
    /**
     * Define a longitude da paragem.
     *
     * Este método permite definir a longitude para a paragem, representando a sua posição geográfica em termos de
     * coordenadas longitudinais.
     *
     * @param longitude A longitude a ser atribuída à paragem.
     */
    public void setLongitude(double longitude) { this.longitude = longitude; }

    /**
     * Retorna a coordenada X da posição da parada.
     *
     * Este método acessa e retorna o valor da coordenada X, que representa a posição horizontal da parada no mapa ou
     * sistema de coordenadas. A coordenada X é tipicamente usada em sistemas gráficos ou de posicionamento para definir
     * a localização de um objeto ou ponto em um plano bidimensional.
     *
     * @return A coordenada X (valor inteiro) da posição da parada.
     */
    public int getPosX() { return posX; }

    /**
     * Define a coordenada X da posição da estação.
     *
     * Este método configura a coordenada X da posição da estação, que representa a posição horizontal da estação no mapa ou
     * sistema de coordenadas. A coordenada X é usada em sistemas gráficos ou de posicionamento para alterar a localização
     * de um objeto ou ponto em um plano bidimensional.
     *
     * @param posX O novo valor para a coordenada X da estação.
     */
    public void setPosX(int posX) { this.posX = posX; }

    /**
     * Retorna a coordenada Y da posição da parada.
     *
     * Este método acessa e retorna o valor da coordenada Y, que representa a posição vertical da parada no mapa ou
     * sistema de coordenadas. A coordenada Y é tipicamente usada em sistemas gráficos ou de posicionamento para definir
     * a localização de um objeto ou ponto em um plano bidimensional.
     *
     * @return A coordenada Y (valor inteiro) da posição da parada.
     */
    public int getPosY() { return posY; }

    /**
     * Define a coordenada Y da posição da estação.
     *
     * Este método configura a coordenada Y da posição da estação, que representa a posição vertical da estação no mapa ou
     * sistema de coordenadas. A coordenada Y é usada em sistemas gráficos ou de posicionamento para alterar a localização
     * de um objeto ou ponto em um plano bidimensional.
     *
     * @param posY O novo valor para a coordenada Y da estação.
     */
    public void setPosY(int posY) { this.posY = posY; }


    /**
     * Compara se dois objetos `Stop` são iguais com base no código da parada.
     *
     * Este método sobrescreve o método `equals` da classe `Object`. Ele verifica se o objeto comparado é o mesmo
     * que o objeto atual (`this`) ou se é um objeto da mesma classe (`Stop`). Em seguida, ele compara o código da estação
     * (`stopCode`) de ambos os objetos. Se os códigos de estação forem iguais, os objetos são considerados iguais.
     *
     * A comparação de igualdade é baseada no código único da estação, garantindo que duas instâncias de `Stop` com o mesmo
     * código de estação sejam tratadas como iguais.
     *
     * @param o O objeto a ser comparado com o objeto atual.
     * @return `true` se os objetos forem iguais, caso contrário `false`.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Stop stop = (Stop) o;
        return stopCode.equals(stop.stopCode);
    }

    /**
     * Gera o código de hash para o objeto `Stop` com base no código da estação.
     *
     * Este método sobrescreve o método `hashCode` da classe `Object`. Ele calcula o código de hash de um objeto `Stop`
     * usando o código único da estação (`stopCode`). A função `Objects.hash` é utilizada para garantir que o código de
     * hash seja gerado de forma eficiente e consistente para objetos `Stop` com o mesmo código de estação.
     *
     * O código de hash é usado em estruturas de dados como `HashMap` e `HashSet` para melhorar a busca e a eficiência
     * das operações.
     *
     * @return O código de hash calculado para o objeto `Stop`, baseado no seu código de estação.
     */
    @Override
    public int hashCode() {
        return Objects.hash(stopCode);
    }
}
