package pt.pa.controller;

import com.brunomnsilva.smartgraph.graph.Edge;
import com.brunomnsilva.smartgraph.graph.Graph;
import com.brunomnsilva.smartgraph.graph.Vertex;
import com.brunomnsilva.smartgraph.graphview.SmartGraphPanel;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import pt.pa.memento.Caretaker;
import pt.pa.memento.RouteMemento;
import pt.pa.model.Route;
import pt.pa.model.Stop;
import pt.pa.view.MapView;

import java.util.*;

/**
 * A classe `TransportMap` representa um mapa de transporte público, utilizando um grafo para armazenar as paradas de ônibus e as rotas entre elas.
 * Ela fornece funcionalidades para manipular e exibir informações sobre as paradas e rotas, como a adição de novas paradas e rotas,
 * a visualização de informações detalhadas sobre uma parada ou rota, e a capacidade de buscar o caminho mais curto entre duas cidades
 * com base em diferentes tipos de análise (distância, duração, sustentabilidade).
 *
 * <p>Esta classe também oferece suporte para desfazer e restaurar ações através do padrão de projeto Memento,
 * permitindo desativar rotas e restaurar seu estado anterior.</p>
 *
 *
 * <p>Principais funcionalidades:</p>
 * <ul>
 *   <li>Adicionar e verificar paradas e rotas.</li>
 *   <li>Exibir informações detalhadas de paradas e rotas.</li>
 *   <li>Calcular o caminho mais curto entre duas paradas, baseado em análise de distância, duração ou sustentabilidade.</li>
 *   <li>Desativar rotas e restaurar estados anteriores utilizando o padrão Memento.</li>
 * </ul>
 */
public class TransportMap {

    private final Caretaker caretaker = new Caretaker();
    private Graph<Stop, Route> graph;

    /**
     * Construtor para inicializar o mapa de transporte com um grafo fornecido.
     *
     * @param graph O grafo que representa o sistema de transporte, onde os vértices são as paradas e as arestas são as rotas.
     */
    public TransportMap(Graph<Stop, Route> graph){
        this.graph = graph;
    }

    /**
     * Adiciona uma nova parada ao grafo. Se a parada já existir, exibe um erro.
     *
     * @param stop A parada a ser adicionada ao mapa.
     * @return O vértice representando a parada adicionada, ou null se a parada já existir.
     * @throws IllegalArgumentException Se o código ou nome da parada for nulo.
     */
    //REFACTORING - PRIMITIVE OBSESSION e DUPLICATED CODE
    public Vertex<Stop> addStop(Stop stop) {
        if(stop.getStopCode() == null || stop.getStopName() == null  ) throw new IllegalArgumentException("Stop code cannot be empty.");


        for (Vertex<Stop> stopVertex : graph.vertices()) {
            if (stopVertex.element().equals(stop)) { // Usa equals() ou verifica por instância
                showError("Stop already exists.");
                return null;
            }
        }

        return graph.insertVertex(stop);

    }

    /**
     * Adiciona uma nova rota entre duas paradas no grafo.
     *
     * @param route A rota a ser adicionada.
     * @param stopStart A parada inicial da rota.
     * @param stopEnd A parada final da rota.
     */
    //REFACTORING - DEAD CODE, PRIMITIVE OBSESSION
    public void addRoute(Route route, Vertex<Stop> stopStart, Vertex<Stop> stopEnd) {
        if(route.getStopCodeStart() == null || route.getStopCodeEnd() == null){
            showError("start and end cannot be empty");
            return;
        }

        graph.insertEdge(stopStart, stopEnd, route);
    }

    /**
     * Obtém o grafo do mapa de transporte.
     *
     * @return O grafo que representa as paradas e rotas no sistema de transporte.
     */
    public Graph<Stop, Route> getGraph() {
        return graph;
    }

    /**
     * Obtém o vértice (parada) na posição especificada, em um painel gráfico.
     *
     * @param graphView O painel gráfico utilizado para visualizar o grafo.
     * @param x A coordenada X do ponto.
     * @param y A coordenada Y do ponto.
     * @return O vértice (parada) mais próximo, ou null se não encontrado.
     */
    public Vertex<Stop> getVertexAtPosition(SmartGraphPanel<Stop, Route> graphView, double x, double y) {
        for (Vertex<Stop> vertex : this.graph.vertices()) {
            double vertexX = graphView.getVertexPositionX(vertex);
            double vertexY = graphView.getVertexPositionY(vertex);

            if (Math.abs(vertexX - x) < 10 && Math.abs(vertexY - y) < 10) {
                return vertex;
            }
        }
        return null;
    }

    /**
     * Exibe informações detalhadas sobre uma parada.
     *
     * @param stop A parada cujas informações serão exibidas.
     */
    public void showStopInfo(Stop stop) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Stop Information");
        alert.setHeaderText("Stop Details: " + stop.getStopName());

        String info = "Stop Code: " + stop.getStopCode() + "\n" +
                "Name: " + stop.getStopName() + "\n" +
                "Latitude: " + stop.getLatitude() + "\n" +
                "Longitude: " + stop.getLongitude() + "\n" +
                "Position: (" + stop.getPosX() + ", " + stop.getPosY() + ")";
        alert.setContentText(info);

        alert.showAndWait();
    }

    /**
     * Obtém a rota que está mais próxima da posição dada no gráfico.
     * Este método verifica se a posição (x, y) fornecida está próxima de qualquer linha que representa uma rota
     * entre duas paragens no gráfico.
     *
     * @param graphView O painel do gráfico onde as rotas estão visualizadas.
     * @param x A coordenada X da posição no gráfico.
     * @param y A coordenada Y da posição no gráfico.
     * @return A rota que está mais próxima da posição fornecida, ou null se não houver rota próxima.
     */
    public Route getRouteAtPosition(SmartGraphPanel<Stop, Route> graphView, double x, double y) {
        for (Edge<Route, Stop> edge : this.graph.edges()) {
            List<Vertex<Stop>> vertices = List.of(edge.vertices());
            Vertex<Stop> startVertex = vertices.get(0);
            Vertex<Stop> endVertex = vertices.get(1);

            double startX = graphView.getVertexPositionX(startVertex);
            double startY = graphView.getVertexPositionY(startVertex);
            double endX = graphView.getVertexPositionX(endVertex);
            double endY = graphView.getVertexPositionY(endVertex);

            if (isNearLine(x, y, startX, startY, endX, endY)) {
                return edge.element();
            }
        }
        return null;
    }

    /**
     * Verifica se um ponto (x, y) está próximo de uma linha definida por dois pontos (startX, startY) e (endX, endY).
     * A distância entre o ponto e a linha é calculada usando a fórmula da distância de um ponto a uma linha.
     *
     * @param x A coordenada X do ponto a ser verificado.
     * @param y A coordenada Y do ponto a ser verificado.
     * @param startX A coordenada X do ponto inicial da linha.
     * @param startY A coordenada Y do ponto inicial da linha.
     * @param endX A coordenada X do ponto final da linha.
     * @param endY A coordenada Y do ponto final da linha.
     * @return Retorna true se a distância entre o ponto e a linha for menor que 1, indicando que o ponto está próximo da linha.
     */
    private boolean isNearLine(double x, double y, double startX, double startY, double endX, double endY) {
        double lineLength = Math.sqrt(Math.pow(endX - startX, 2) + Math.pow(endY - startY, 2));
        double distance = Math.abs((endY - startY) * x - (endX - startX) * y + endX * startY - endY * startX) / lineLength;
        return distance < 1;
    }

    /**
     * Exibe informações detalhadas sobre uma rota.
     *
     * @param route A rota cujas informações serão exibidas.
     */
    public void showRouteInfo(Route route) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Route Information");
        alert.setHeaderText("Route Details: " + route.getStopCodeStart() + " - " + route.getStopCodeEnd());

        String info = "Start Stop: " + route.getStopCodeStart() + "\n" +
                "End Stop: " + route.getStopCodeEnd() + "\n" +
                "Distance by Train: " + route.getDistanceTrain() + " km\n" +
                "Distance by Bus: " + route.getDistanceBus() + " km\n" +
                "Distance by Boat: " + route.getDistanceBoat() + " km\n" +
                "Distance by Walk: " + route.getDistanceWalk() + " km\n" +
                "Distance by Bicycle: " + route.getDistanceBicycle() + " km\n" +
                "Duration by Train: " + route.getDurationTrain() + " minutes\n" +
                "Duration by Bus: " + route.getDurationBus() + " minutes\n" +
                "Duration by Boat: " + route.getDurationBoat() + " minutes\n" +
                "Duration by Walk: " + route.getDurationWalk() + " minutes\n" +
                "Duration by Bicycle: " + route.getDurationBicycle() + " minutes\n" +
                "Sustainability by Train: " + route.getCostTrain() + " \n" +
                "Sustainability by Bus: " + route.getCostBus() + " \n" +
                "Sustainability by Boat: " + route.getCostBoat() + " \n" +
                "Sustainability by Walk: " + route.getCostWalk() + " \n" +
                "Sustainability by Bicycle: " + route.getCostBicycle();

        alert.setContentText(info);

        // Adiciona o botão de desativar rota
        Button deactivateButton = new Button("Deactivate Route");
        deactivateButton.setOnAction(event -> {
            deactivateRoute(route);
            alert.close();
            showRouteDeactivatedAlert(route);
        });

        // Adiciona o botão ao alerta
        alert.getDialogPane().setExpandableContent(deactivateButton);
        alert.showAndWait();
    }

    /**
     * Exibe um alerta informando que uma rota foi desativada.
     * O alerta contém a informação sobre a rota que foi desativada, incluindo o código da paragem de início e de fim.
     *
     * @param route A rota que foi desativada. Este objeto contém as informações da rota, como os códigos das paragens de início e de fim.
     */
    private void showRouteDeactivatedAlert(Route route) {
        Alert deactivatedAlert = new Alert(Alert.AlertType.INFORMATION, "Route " + route.getStopCodeStart() + " - " + route.getStopCodeEnd() + " has been deactivated.");
        deactivatedAlert.setTitle("Route Deactivated");
        deactivatedAlert.setHeaderText(null);
        deactivatedAlert.showAndWait();
    }

    /**
     * Exibe um alerta de erro com uma mensagem fornecida.
     *
     * @param message A mensagem de erro a ser exibida.
     */
    private void showError(String message) {
        if (Platform.isFxApplicationThread()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("An error has occurred. Description below:");
            alert.setContentText(message);
            alert.showAndWait();
        } else {
            // Se estiver em um thread não gráfico (como os testes), apenas exibe a mensagem no console
            System.err.println("Error: " + message);
        }
    }

    /**
     * Recupera todos os nomes das paragens de um grafo de transporte.
     * Este método percorre todos os vértices do grafo e obtém o nome de cada paragem (stop).
     *
     * @return Uma lista contendo os nomes de todas as paragens no grafo de transporte.
     */
    // Retorna todos os nomes das paragens
    public List<String> getAllStopNames() {
        List<String> stopNames = new ArrayList<>();
        for (Vertex<Stop> vertex : graph.vertices()) {
            stopNames.add(vertex.element().getStopName()); // Supondo que o método getName() retorna o nome da paragem
        }
        return stopNames;
    }

    private Double getDistanceByTransportType(Route route, String transportType) {
        switch (transportType.toLowerCase()) {
            case "train":
                if(route.getDistanceTrain() == null) return null;
                return (double) route.getDistanceTrain();
            case "bus":
                if(route.getDistanceBus() == null) return null;
                return (double) route.getDistanceBus();
            case "boat":
                if(route.getDistanceBoat() == null) return null;
                return (double) route.getDistanceBoat();
            case "walk":
                if(route.getDistanceWalk() == null) return null;
                return (double)  route.getDistanceWalk();
            case "bicycle":
                if(route.getDistanceBicycle() == null) return null;
                return (double) route.getDistanceBicycle();
            default:
                System.out.println("Invalid transport type: " + transportType);
                return null;
        }
    }

    private Double getDurationByTransportType(Route route, String transportType) {
        switch (transportType.toLowerCase()) {
            case "train":
                if(route.getDurationTrain() == null) return null;
                return (double) route.getDurationTrain();
            case "bus":
                if(route.getDurationBus() == null) return null;
                return (double) route.getDurationBus();
            case "boat":
                if(route.getDurationBoat() == null) return null;
                return (double) route.getDurationBoat();
            case "walk":
                if(route.getDurationWalk() == null) return null;
                return (double) route.getDurationWalk();
            case "bicycle":
                if(route.getDurationBicycle() == null) return null;
                return (double) route.getDurationBicycle();
            default:
                return 0.0;
        }
    }

    private Double getSustainabilityByTransportType(Route route, String transportType) {
        switch (transportType.toLowerCase()) {
            case "train": // Representa o custo ou impacto ambiental
                if(route.getCostTrain() == null) return null;
                return (double) route.getCostTrain();
            case "bus":
                if(route.getCostBus() == null) return null;
                return (double) route.getCostBus();
            case "boat":
                if(route.getCostBoat() == null) return null;
                return (double) route.getCostBoat();
            case "walk":
                if(route.getCostWalk() == null) return null;
                return (double) route.getCostWalk();
            case "bicycle":
                if(route.getCostBicycle() == null) return null;
                return (double) route.getCostBicycle();
            default:
                return 0.0;
        }
    }

    private Double getWeightByTransportAndAnalysisType(Route route, String analysisType, List<String> selectedTransportTypes) {

        Double weight = 0.0;
        Double weightBest = null;
        // Para cada transporte selecionado, adicionamos seu "peso" correspondente
        for (String transportType : selectedTransportTypes) {

            switch (analysisType.toLowerCase()) {
                case "distance":
                    if(getDistanceByTransportType(route, transportType) != null){
                        weight = getDistanceByTransportType(route, transportType);
                        if(weightBest == null) weightBest = weight;
                        else if(weight < weightBest) weightBest = weight;
                    }
                    break;
                case "duration":
                    if(getDurationByTransportType(route, transportType) != null){
                        weight = getDurationByTransportType(route, transportType);
                        if(weightBest == null) weightBest = weight;
                        else if(weight < weightBest) weightBest = weight;
                    }
                    break;
                case "sustainability":
                    if(getSustainabilityByTransportType(route, transportType) != null){
                        weight = getSustainabilityByTransportType(route, transportType);
                        if(weightBest == null) weightBest = weight;
                        else if(weight < weightBest) weightBest = weight;
                    }
                    break;
                default:
                    System.out.println("Invalid analysis type.");
                    return Double.MAX_VALUE;
            }

        }

        return weightBest;
    }

    /**
     * Obtém uma lista de paragens que estão a uma distância de até N rotas a partir de uma paragem inicial.
     * A pesquisa é realizada com base na distância em termos de número de rotas que podem ser percorridas a partir da paragem de origem.
     *
     * @param stopName O nome da paragem de origem a partir da qual a pesquisa será feita.
     * @param n O número máximo de rotas que a paragem deve estar distante.
     * @return Uma lista de paragens que estão a uma distância de até N rotas a partir da paragem de origem.
     * @throws IllegalArgumentException Se a paragem de origem não for encontrada no grafo.
     */
    public List<Stop> getStopsWithinNRoutes(String stopName, int n) {

        Vertex<Stop> startVertex = null;
        for (Vertex<Stop> vertex : graph.vertices()) {
            if (vertex.element().getStopName().equals(stopName)) {
                startVertex = vertex;
                break;
            }
        }

        if (startVertex == null) {
            throw new IllegalArgumentException("Paragem não encontrada para o código fornecido: " + stopName);
        }

        Queue<Vertex<Stop>> queue = new LinkedList<>();
        Map<Vertex<Stop>, Integer> distances = new HashMap<>();

        queue.add(startVertex);
        distances.put(startVertex, 0);

        List<Stop> resultStops = new ArrayList<>();

        while (!queue.isEmpty()) {
            Vertex<Stop> current = queue.poll();
            int currentDistance = distances.get(current);

            // Adiciona a paragem à lista se estiver dentro do limite
            if (currentDistance <= n) {
                resultStops.add(current.element());
            }

            // Expande os vértices adjacentes
            for (Edge<Route, Stop> edge : graph.incidentEdges(current)) {
                Vertex<Stop> adjacent = graph.opposite(current, edge);

                // Verifica se já existe
                if (!distances.containsKey(adjacent)) {
                    distances.put(adjacent, currentDistance + 1);
                    if (currentDistance + 1 <= n) {
                        queue.add(adjacent);
                    }
                }
            }
        }

        return resultStops;
    }


    /**
     * Encontra o caminho mais curto entre duas cidades, considerando o tipo de análise e os tipos de transporte selecionados.
     * O método usa uma abordagem de busca em profundidade (DFS) com retrocesso para explorar as rotas possíveis,
     * e seleciona o caminho com o menor "peso" (baseado no tipo de análise, como distância ou duração).
     *
     * @param city1 O nome da primeira cidade (paragem de origem).
     * @param city2 O nome da segunda cidade (paragem de destino).
     * @param analysisType O tipo de análise a ser utilizada para determinar o peso do caminho ("Distance", "Duration", etc.).
     * @param selectedTransportTypes A lista dos tipos de transporte selecionados (como "bus", "train", "boat", etc.).
     * @return Uma string contendo o caminho mais curto encontrado, com as rotas, transportes e o peso total, ou uma mensagem de erro se não for possível encontrar o caminho.
     */
    public String getShortestPath(String city1, String city2, String analysisType, List<String> selectedTransportTypes) {
        if (city1.equals(city2)) {
            return "Please select two different cities.";
        }

        Vertex<Stop> startVertex = null, endVertex = null;
        for (Vertex<Stop> vertex : graph.vertices()) {
            String stopName = vertex.element().getStopName();
            if (stopName.equals(city1)) startVertex = vertex;
            if (stopName.equals(city2)) endVertex = vertex;
        }

        if (startVertex == null || endVertex == null) {
            return "One or both cities do not exist in the transport map.";
        }

        // Initialize variables for tracking the best path
        List<Route> bestPath = new ArrayList<>();
        List<String> bestTransports = new ArrayList<>();
        double[] bestWeight = {Double.MAX_VALUE}; // Array to allow modification in recursive calls

        // Perform DFS with backtracking
        Set<Vertex<Stop>> visited = new HashSet<>();
        List<Route> currentPath = new ArrayList<>();
        List<String> currentTransports = new ArrayList<>();

        dfs(startVertex, endVertex, analysisType, selectedTransportTypes, 0.0, visited, currentPath, currentTransports, bestPath, bestTransports, bestWeight);

        // No path found
        if (bestWeight[0] == Double.MAX_VALUE) {
            return "No path found between the selected cities.";
        }

        // Format the result
        StringBuilder result = new StringBuilder();
        double totalWeight = bestWeight[0];
        for (int i = 0; i < bestPath.size(); i++) {
            Route route = bestPath.get(i);
            String transport = bestTransports.get(i);
            result.append("Route: ").append(route.getStopCodeStart()).append(" -> ").append(route.getStopCodeEnd()).append("\n")
                    .append("  - Transport: ").append(transport).append(", ").append(analysisType).append(": ").append(getWeightByTransportAndAnalysisType(route, analysisType, Collections.singletonList(transport))).append("\n");
        }
        result.append("\nTotal ").append(analysisType).append(": ").append(String.format("%.3f", totalWeight)).append("\n");
        return result.toString();
    }


    // Recursive DFS function
    private void dfs(Vertex<Stop> current, Vertex<Stop> target, String analysisType, List<String> selectedTransportTypes,
                     double currentWeight, Set<Vertex<Stop>> visited, List<Route> currentPath, List<String> currentTransports,
                     List<Route> bestPath, List<String> bestTransports, double[] bestWeight) {

        // If we reach the target, check if it's the best path
        if (current.equals(target)) {
            if (currentWeight < bestWeight[0]) {
                bestWeight[0] = currentWeight;
                bestPath.clear();
                bestPath.addAll(currentPath);
                bestTransports.clear();
                bestTransports.addAll(currentTransports);
            }
            return;
        }

        // Mark the current node as visited
        visited.add(current);

        // Explore neighbors
        for (Edge<Route, Stop> edge : graph.incidentEdges(current)) {
            Vertex<Stop> neighbor = graph.opposite(current, edge);
            Route route = edge.element();

            // Skip if already visited in this path
            if (visited.contains(neighbor)) {
                continue;
            }

            // Calculate the best weight for this route
            double minWeight = Double.MAX_VALUE;
            String bestTransport = null;

            for (String transport : selectedTransportTypes) {
                Double weight = getWeightByTransportAndAnalysisType(route, analysisType, Collections.singletonList(transport));
                if (weight == null) continue;

                if (weight < minWeight) {
                    minWeight = weight;
                    bestTransport = transport;
                }
            }

            // Skip if no valid transport found
            if (minWeight == Double.MAX_VALUE) continue;

            // Add current edge and transport to the path
            currentPath.add(route);
            currentTransports.add(bestTransport);

            // Recurse with the new weight
            dfs(neighbor, target, analysisType, selectedTransportTypes, currentWeight + minWeight,
                    visited, currentPath, currentTransports, bestPath, bestTransports, bestWeight);

            // Backtrack
            currentPath.remove(currentPath.size() - 1);
            currentTransports.remove(currentTransports.size() - 1);
        }

        // Unmark the current node as visited
        visited.remove(current);
    }

    /**
     * Retorna uma coleção de vértices do grafo.
     * Um vértice representa uma paragem no mapa de transportes.
     *
     * @return Uma coleção de vértices representando as paragens no grafo.
     */
    public Collection<Vertex<Stop>> getVertex (){
        return graph.vertices();
    }

    /**
     * Desativa uma rota, apagando seus dados de sustentabilidade, distância e duração, e salva o estado atual da rota.
     *
     * @param route A rota a ser desativada.
     */
    // Desativa uma rota (define todos os pesos para null e salva o estado anterior)
    public void deactivateRoute(Route route) {
        caretaker.save(route.saveState()); // Salva o estado atual em um memento

        // Definir todos os custos, distâncias e durações como null
        route.setCostTrain(null);
        route.setCostBus(null);
        route.setCostBoat(null);
        route.setCostWalk(null);
        route.setCostBicycle(null);

        route.setDistanceTrain(null);
        route.setDistanceBus(null);
        route.setDistanceBoat(null);
        route.setDistanceWalk(null);
        route.setDistanceBicycle(null);

        route.setDurationTrain(null);
        route.setDurationBus(null);
        route.setDurationBoat(null);
        route.setDurationWalk(null);
        route.setDurationBicycle(null);

    }

    /**
     * Restaura a rota ao seu estado anterior, utilizando o padrão Memento.
     */
    // Restaura o estado anterior da rota usando o memento
    public void undoDeactivate() {
        if (caretaker.hasMementos()) {
            RouteMemento memento = caretaker.undo();
            if (memento != null) {
                // Encontra a rota correspondente no grafo
                for (Edge<Route, Stop> edge : graph.edges()) {
                    Route route = edge.element();
                    if (route.getStopCodeStart().equals(memento.stopCodeStart()) &&
                            route.getStopCodeEnd().equals(memento.stopCodeEnd())) {

                        // Restaura o estado da rota
                        route.restoreState(memento);
                        showUndoSuccessAlert(route);
                        return;
                    }
                }

                // Se não encontrar a rota no grafo
                showError("No matching route found in the graph to restore.");
            }
        } else {
            showNoUndoAvailableAlert();
        }
    }

    // Mostra alerta de sucesso ao restaurar uma rota
    private void showUndoSuccessAlert(Route route) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Undo Successful");
        alert.setHeaderText("Route Restored");
        alert.setContentText("Route " + route.getStopCodeStart() + " - " + route.getStopCodeEnd() + " has been restored to its previous state.");
        alert.showAndWait();
    }

    // Mostra alerta de erro ao não haver mais ações para desfazer
    private void showNoUndoAvailableAlert() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Undo Unavailable");
        alert.setHeaderText("No More Undos");
        alert.setContentText("There are no actions to undo.");
        alert.showAndWait();
    }

}