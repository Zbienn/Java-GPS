package pt.pa.memento;

/**
 * A classe RouteMemento armazena o estado de uma rota, incluindo informações sobre o código das estações de origem e destino,
 * as distâncias, durações e custos associados aos diferentes meios de transporte, como trem, ônibus, barco, caminhada e bicicleta.
 *
 * O Memento é usado para salvar o estado atual de uma rota, permitindo que o estado seja restaurado posteriormente.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * RouteMemento memento = new RouteMemento(stopCodeStart, stopCodeEnd, distanceTrain, distanceBus, distanceBoat, distanceWalk, distanceBicycle,
 *                                          durationTrain, durationBus, durationBoat, durationWalk, durationBicycle,
 *                                          costTrain, costBus, costBoat, costWalk, costBicycle);
 * </pre>
 *
 * Esta classe é imutável e usa o padrão de projeto Memento para capturar e restaurar o estado de uma rota.
 */
public record RouteMemento(String stopCodeStart, String stopCodeEnd, Double distanceTrain, Double distanceBus,
                           Double distanceBoat, Double distanceWalk, Double distanceBicycle, Integer durationTrain,
                           Integer durationBus, Integer durationBoat, Integer durationWalk, Integer durationBicycle,
                           Double costTrain, Double costBus, Double costBoat, Double costWalk, Double costBicycle) {
}
