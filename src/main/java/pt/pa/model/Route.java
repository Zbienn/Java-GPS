package pt.pa.model;

import pt.pa.memento.RouteMemento;

/**
 * A classe Route representa uma rota de transporte entre duas estações (paradas), contendo informações detalhadas sobre distâncias, durações e custos
 * para diferentes meios de transporte, como trem, ônibus, barco, caminhada e bicicleta.
 *
 * A classe é utilizada para modelar a conexão entre duas estações, incluindo detalhes sobre a distância, a duração e o custo associados a cada tipo de transporte.
 * Além disso, ela permite o gerenciamento dessas informações para ser usada em sistemas de transporte, como planejamento de rotas e cálculo de custos.
 *
 *
 * <p>A classe permite a manipulação de todas as propriedades relacionadas à rota, bem como a comparação e a criação de cópias de seu estado.</p>
 */
public class Route {

    private String stopCodeStart;
    private String stopCodeEnd;
    private Double distanceTrain;
    private Double distanceBus;
    private Double distanceBoat;
    private Double distanceWalk;
    private Double distanceBicycle;
    private Integer durationTrain;
    private Integer durationBus;
    private Integer durationBoat;
    private Integer durationWalk;
    private Integer durationBicycle;
    private Double costTrain;
    private Double costBus;
    private Double costBoat;
    private Double costWalk;
    private Double costBicycle;

    /**
     * Constrói uma rota com informações detalhadas sobre diferentes meios de transporte.
     *
     * Este construtor é utilizado para criar uma instância de `Route` (rota), que contém informações sobre
     * as distâncias, durações e custos para vários tipos de transporte (comboio, autocarro, barco, caminhada e bicicleta),
     * entre duas paragens especificadas.
     *
     * @param stopCodeStart Código da paragem de início da rota.
     * @param stopCodeEnd Código da paragem de fim da rota.
     * @param distanceTrain Distância para o transporte de comboio.
     * @param distanceBus Distância para o transporte de autocarro.
     * @param distanceBoat Distância para o transporte de barco.
     * @param distanceWalk Distância para o transporte a pé.
     * @param distanceBicycle Distância para o transporte de bicicleta.
     * @param durationTrain Duração do percurso para o transporte de comboio, em minutos.
     * @param durationBus Duração do percurso para o transporte de autocarro, em minutos.
     * @param durationBoat Duração do percurso para o transporte de barco, em minutos.
     * @param durationWalk Duração do percurso para o transporte a pé, em minutos.
     * @param durationBicycle Duração do percurso para o transporte de bicicleta, em minutos.
     * @param costTrain Custo para o transporte de comboio.
     * @param costBus Custo para o transporte de autocarro.
     * @param costBoat Custo para o transporte de barco.
     * @param costWalk Custo para o transporte a pé.
     * @param costBicycle Custo para o transporte de bicicleta.
     */
    public Route(String stopCodeStart, String stopCodeEnd, Double distanceTrain, Double distanceBus, Double distanceBoat, Double distanceWalk, Double distanceBicycle, Integer durationTrain, Integer durationBus, Integer durationBoat, Integer durationWalk, Integer durationBicycle, Double costTrain, Double costBus, Double costBoat, Double costWalk, Double costBicycle) {
        this.stopCodeStart = stopCodeStart;
        this.stopCodeEnd = stopCodeEnd;
        this.distanceTrain = distanceTrain;
        this.distanceBus = distanceBus;
        this.distanceBoat = distanceBoat;
        this.distanceWalk = distanceWalk;
        this.distanceBicycle = distanceBicycle;
        this.durationTrain = durationTrain;
        this.durationBus = durationBus;
        this.durationBoat = durationBoat;
        this.durationWalk = durationWalk;
        this.durationBicycle = durationBicycle;
        this.costTrain = costTrain;
        this.costBus = costBus;
        this.costBoat = costBoat;
        this.costWalk = costWalk;
        this.costBicycle = costBicycle;
    }
    /**
     * Retorna o código da estação de origem.
     *
     * Este método retorna o código único da estação de origem, usado para identificar a estação de início de uma rota.
     *
     * @return O código da estação de origem.
     */
    public String getStopCodeStart() {
        return stopCodeStart;
    }

    /**
     * Retorna o código da estação de destino.
     *
     * Este método retorna o código único da estação de destino, usado para identificar a estação final de uma rota.
     *
     * @return O código da estação de destino.
     */
    public String getStopCodeEnd() {
        return stopCodeEnd;
    }
    /**
     * Retorna a distância em trem entre as estações.
     *
     * Este método retorna a distância percorrida de trem entre a estação de origem e a estação de destino.
     *
     * @return A distância percorrida em trem, ou `null` se não houver dados.
     */
    public Double getDistanceTrain() {
        return distanceTrain;
    }

    /**
     * Retorna a distância em ônibus entre as estações.
     *
     * Este método retorna a distância percorrida de ônibus entre a estação de origem e a estação de destino.
     *
     * @return A distância percorrida em ônibus, ou `null` se não houver dados.
     */
    public Double getDistanceBus() {
        return distanceBus;
    }

    /**
     * Retorna a distância de barco entre as estações.
     *
     * Este método retorna a distância percorrida de barco entre a estação de origem e a estação de destino.
     *
     * @return A distância percorrida de barco, ou `null` se não houver dados.
     */
    public Double getDistanceBoat() {
        return distanceBoat;
    }

    /**
     * Retorna a distância a pé entre as estações.
     *
     * Este método retorna a distância percorrida a pé entre a estação de origem e a estação de destino.
     *
     * @return A distância percorrida a pé, ou `null` se não houver dados.
     */
    public Double getDistanceWalk() {
        return distanceWalk;
    }

    /**
     * Retorna a distância de bicicleta entre as estações.
     *
     * Este método retorna a distância percorrida de bicicleta entre a estação de origem e a estação de destino.
     *
     * @return A distância percorrida de bicicleta, ou `null` se não houver dados.
     */
    public Double getDistanceBicycle() {
        return distanceBicycle;
    }

    /**
     * Retorna a duração do percurso de trem entre as estações.
     *
     * Este método retorna o tempo estimado de duração do percurso de trem entre a estação de origem e a estação de destino.
     *
     * @return A duração do percurso de trem, ou `null` se não houver dados.
     */
    public Integer getDurationTrain() {
        return durationTrain;
    }

    /**
     * Retorna a duração do percurso de ônibus entre as estações.
     *
     * Este método retorna o tempo estimado de duração do percurso de ônibus entre a estação de origem e a estação de destino.
     *
     * @return A duração do percurso de ônibus, ou `null` se não houver dados.
     */
    public Integer getDurationBus() {
        return durationBus;
    }

    /**
     * Retorna a duração do percurso de barco entre as estações.
     *
     * Este método retorna o tempo estimado de duração do percurso de barco entre a estação de origem e a estação de destino.
     *
     * @return A duração do percurso de barco, ou `null` se não houver dados.
     */
    public Integer getDurationBoat() {
        return durationBoat;
    }

    /**
     * Retorna a duração do percurso a pé entre as estações.
     *
     * Este método retorna o tempo estimado de duração do percurso a pé entre a estação de origem e a estação de destino.
     *
     * @return A duração do percurso a pé, ou `null` se não houver dados.
     */
    public Integer getDurationWalk() {
        return durationWalk;
    }

    /**
     * Retorna a duração do percurso de bicicleta entre as estações.
     *
     * Este método retorna o tempo estimado de duração do percurso de bicicleta entre a estação de origem e a estação de destino.
     *
     * @return A duração do percurso de bicicleta, ou `null` se não houver dados.
     */
    public Integer getDurationBicycle() {
        return durationBicycle;
    }

    /**
     * Retorna o custo do percurso de trem entre as estações.
     *
     * Este método retorna o custo estimado do percurso de trem entre a estação de origem e a estação de destino.
     *
     * @return O custo do percurso de trem, ou `null` se não houver dados.
     */
    public Double getCostTrain() {
        return costTrain;
    }

    /**
     * Retorna o custo do percurso de ônibus entre as estações.
     *
     * Este método retorna o custo estimado do percurso de ônibus entre a estação de origem e a estação de destino.
     *
     * @return O custo do percurso de ônibus, ou `null` se não houver dados.
     */
    public Double getCostBus() {
        return costBus;
    }

    /**
     * Retorna o custo do percurso de barco entre as estações.
     *
     * Este método retorna o custo estimado do percurso de barco entre a estação de origem e a estação de destino.
     *
     * @return O custo do percurso de barco, ou `null` se não houver dados.
     */
    public Double getCostBoat() {
        return costBoat;
    }

    /**
     * Retorna o custo do percurso a pé entre as estações.
     *
     * Este método retorna o custo estimado do percurso a pé entre a estação de origem e a estação de destino.
     *
     * @return O custo do percurso a pé, ou `null` se não houver dados.
     */
    public Double getCostWalk() {
        return costWalk;
    }

    /**
     * Retorna o custo do percurso de bicicleta entre as estações.
     *
     * Este método retorna o custo estimado do percurso de bicicleta entre a estação de origem e a estação de destino.
     *
     * @return O custo do percurso de bicicleta, ou `null` se não houver dados.
     */
    public Double getCostBicycle() {
        return costBicycle;
    }


    /**
     * Define o código da paragem de início da rota.
     *
     * Este método permite definir o código da paragem de início de uma rota. O código da paragem de início
     * é utilizado para identificar de onde a rota começa.
     *
     * @param stopCodeStart O código da paragem de início a ser atribuído.
     */
    public void setStopCodeStart(String stopCodeStart) {
        this.stopCodeStart = stopCodeStart;
    }

    public void setStopCodeEnd(String stopCodeEnd) {
        this.stopCodeEnd = stopCodeEnd;
    }

    /**
     * Define a distância em trem entre as estações.
     *
     * Este método define a distância percorrida de trem entre a estação de origem e a estação de destino.
     *
     * @param distanceTrain A distância a ser definida para o percurso de trem.
     */
    public void setDistanceTrain(Double distanceTrain) {
        this.distanceTrain = distanceTrain;
    }


    /**
     * Define a distância em ônibus entre as estações.
     *
     * Este método define a distância percorrida de ônibus entre a estação de origem e a estação de destino.
     *
     * @param distanceBus A distância a ser definida para o percurso de ônibus.
     */
    public void setDistanceBus(Double distanceBus) {
        this.distanceBus = distanceBus;
    }

    /**
     * Define a distância de barco entre as estações.
     *
     * Este método define a distância percorrida de barco entre a estação de origem e a estação de destino.
     *
     * @param distanceBoat A distância a ser definida para o percurso de barco.
     */
    public void setDistanceBoat(Double distanceBoat) {
        this.distanceBoat = distanceBoat;
    }

    /**
     * Define a distância a pé entre as estações.
     *
     * Este método define a distância percorrida a pé entre a estação de origem e a estação de destino.
     *
     * @param distanceWalk A distância a ser definida para o percurso a pé.
     */
    public void setDistanceWalk(Double distanceWalk) {
        this.distanceWalk = distanceWalk;
    }

    /**
     * Define a distância de bicicleta entre as estações.
     *
     * Este método define a distância percorrida de bicicleta entre a estação de origem e a estação de destino.
     *
     * @param distanceBicycle A distância a ser definida para o percurso de bicicleta.
     */
    public void setDistanceBicycle(Double distanceBicycle) {
        this.distanceBicycle = distanceBicycle;
    }

    /**
     * Define a duração do percurso de trem entre as estações.
     *
     * Este método define o tempo estimado de duração do percurso de trem entre a estação de origem e a estação de destino.
     *
     * @param durationTrain A duração a ser definida para o percurso de trem.
     */
    public void setDurationTrain(Integer durationTrain) {
        this.durationTrain = durationTrain;
    }

    /**
     * Define a duração do percurso de ônibus entre as estações.
     *
     * Este método define o tempo estimado de duração do percurso de ônibus entre a estação de origem e a estação de destino.
     *
     * @param durationBus A duração a ser definida para o percurso de ônibus.
     */
    public void setDurationBus(Integer durationBus) {
        this.durationBus = durationBus;
    }

    /**
     * Define a duração do percurso de barco entre as estações.
     *
     * Este método define o tempo estimado de duração do percurso de barco entre a estação de origem e a estação de destino.
     *
     * @param durationBoat A duração a ser definida para o percurso de barco.
     */
    public void setDurationBoat(Integer durationBoat) {
        this.durationBoat = durationBoat;
    }

    /**
     * Define a duração do percurso a pé entre as estações.
     *
     * Este método define o tempo estimado de duração do percurso a pé entre a estação de origem e a estação de destino.
     *
     * @param durationWalk A duração a ser definida para o percurso a pé.
     */
    public void setDurationWalk(Integer durationWalk) {
        this.durationWalk = durationWalk;
    }

    /**
     * Define a duração do percurso de bicicleta entre as estações.
     *
     * Este método define o tempo estimado de duração do percurso de bicicleta entre a estação de origem e a estação de destino.
     *
     * @param durationBicycle A duração a ser definida para o percurso de bicicleta.
     */
    public void setDurationBicycle(Integer durationBicycle) {
        this.durationBicycle = durationBicycle;
    }


    /**
     * Define o custo do percurso de trem entre as estações.
     *
     * Este método define o custo estimado do percurso de trem entre a estação de origem e a estação de destino.
     *
     * @param costTrain O custo a ser definido para o percurso de trem.
     */
    public void setCostTrain(Double costTrain) {
        this.costTrain = costTrain;
    }

    /**
     * Define o custo do percurso de ônibus entre as estações.
     *
     * Este método define o custo estimado do percurso de ônibus entre a estação de origem e a estação de destino.
     *
     * @param costBus O custo a ser definido para o percurso de ônibus.
     */
    public void setCostBus(Double costBus) {
        this.costBus = costBus;
    }

    /**
     * Define o custo do percurso de barco entre as estações.
     *
     * Este método define o custo estimado do percurso de barco entre a estação de origem e a estação de destino.
     *
     * @param costBoat O custo a ser definido para o percurso de barco.
     */
    public void setCostBoat(Double costBoat) {
        this.costBoat = costBoat;
    }

    /**
     * Define o custo do percurso a pé entre as estações.
     *
     * Este método define o custo estimado do percurso a pé entre a estação de origem e a estação de destino.
     *
     * @param costWalk O custo a ser definido para o percurso a pé.
     */
    public void setCostWalk(Double costWalk) {
        this.costWalk = costWalk;
    }

    /**
     * Define o custo do percurso de bicicleta entre as estações.
     *
     * Este método define o custo estimado do percurso de bicicleta entre a estação de origem e a estação de destino.
     *
     * @param costBicycle O custo a ser definido para o percurso de bicicleta.
     */
    public void setCostBicycle(Double costBicycle) {
        this.costBicycle = costBicycle;
    }


    @Override
    public String toString() {
        return "Route{" +
                "start='" + stopCodeStart + '\'' +
                ", end='" + stopCodeEnd + '\'' +
                ", distanceTrain=" + distanceTrain +
                ", distanceBus=" + distanceBus +
                ", distanceBoat=" + distanceBoat +
                ", distanceWalk=" + distanceWalk +
                ", distanceBicycle=" + distanceBicycle +
                ", durationTrain=" + durationTrain +
                ", durationBus=" + durationBus +
                ", durationBoat=" + durationBoat +
                ", durationWalk=" + durationWalk +
                ", durationBicycle=" + durationBicycle +
                ", costTrain=" + costTrain +
                ", costBus=" + costBus +
                ", costBoat=" + costBoat +
                ", costWalk=" + costWalk +
                ", costBicycle=" + costBicycle +
                '}';
    }

    /**
     * Salva o estado atual da rota como um Memento.
     *
     * Este método cria um Memento que contém o estado atual da rota, incluindo todos os detalhes como distâncias, durações
     * e custos de diferentes meios de transporte.
     *
     * @return O Memento que contém o estado atual da rota.
     */
    // Método para salvar o estado atual da rota como um Memento
    public RouteMemento saveState() {
        return new RouteMemento(
                stopCodeStart, stopCodeEnd, distanceTrain, distanceBus, distanceBoat, distanceWalk, distanceBicycle,
                durationTrain, durationBus, durationBoat, durationWalk, durationBicycle,
                costTrain, costBus, costBoat, costWalk, costBicycle
        );
    }

    /**
     * Restaura o estado da rota a partir de um Memento.
     *
     * Este método restaura o estado da rota usando um Memento previamente salvo.
     *
     * @param memento O Memento que contém o estado restaurado da rota.
     */
    // Método para restaurar o estado a partir de um Memento
    public void restoreState(RouteMemento memento) {
        this.stopCodeStart = memento.stopCodeStart();
        this.stopCodeEnd = memento.stopCodeEnd();
        this.distanceTrain = memento.distanceTrain();
        this.distanceBus = memento.distanceBus();
        this.distanceBoat = memento.distanceBoat();
        this.distanceWalk = memento.distanceWalk();
        this.distanceBicycle = memento.distanceBicycle();
        this.durationTrain = memento.durationTrain();
        this.durationBus = memento.durationBus();
        this.durationBoat = memento.durationBoat();
        this.durationWalk = memento.durationWalk();
        this.durationBicycle = memento.durationBicycle();
        this.costTrain = memento.costTrain();
        this.costBus = memento.costBus();
        this.costBoat = memento.costBoat();
        this.costWalk = memento.costWalk();
        this.costBicycle = memento.costBicycle();
    }

}
