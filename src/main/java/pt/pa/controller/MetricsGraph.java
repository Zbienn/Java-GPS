package pt.pa.controller;

import com.brunomnsilva.smartgraph.graph.Graph;
import com.brunomnsilva.smartgraph.graph.Vertex;
import pt.pa.model.Route;
import pt.pa.model.Stop;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * Classe que calcula métricas relacionadas ao grafo de transporte.
 */
public class MetricsGraph {

    /**
     * Constrói um objeto MetricsGraph.
     */
    public MetricsGraph() {  }

    /**
     * Obtém as métricas sobre as paragens do grafo.
     *
     * @param graph O grafo que contém as paragens e rotas.
     * @return Um mapa com as métricas de paragens, incluindo o total,
     *         paragens isoladas e paragens não isoladas.
     */
    private Map<String, Integer> getStopMetrics(Graph<Stop, Route> graph) {
        int totalStops = graph.vertices().size();
        int isolatedStops = 0;
        int nonIsolatedStops = 0;

        for (Vertex<Stop> stop : graph.vertices()) {
            if (graph.incidentEdges(stop).isEmpty()) {
                isolatedStops++;
            } else {
                nonIsolatedStops++;
            }
        }

        Map<String, Integer> metrics = new HashMap<>();
        metrics.put("Total Stops", totalStops);
        metrics.put("Isolated Stops", isolatedStops);
        metrics.put("Non Isolated Stops", nonIsolatedStops);

        return metrics;
    }

    /**
     * Obtém as métricas sobre as rotas do grafo.
     *
     * @param graph O grafo que contém as paragens e rotas.
     * @return Um mapa com as métricas de rotas, incluindo o total de rotas
     *         e o total de rotas possíveis.
     */
    private Map<String, Integer> getRouteMetrics(Graph<Stop, Route> graph) {
        int totalRoutes = graph.edges().size();
        int possibleRoutes = 0;

        int totalStops = graph.vertices().size();
        if (totalStops > 1) {
            possibleRoutes = (totalStops * (totalStops - 1)) / 2; // Fórmula C(n, 2) (Combinatória)
        }

        Map<String, Integer> metrics = new HashMap<>();
        metrics.put("Total Routes", totalRoutes);
        metrics.put("Possible Routes", possibleRoutes);

        return metrics;
    }

    /**
     * Calcula a centralidade de cada paragem no grafo.
     *
     * @param graph O grafo que contém as paragens e rotas.
     * @return Uma lista de entradas (paragem e centralidade) ordenada
     *         pela centralidade em ordem decrescente.
     */
    private List<Map.Entry<Stop, Integer>> getCentralityMetrics(Graph<Stop, Route> graph) {
        Map<Stop, Integer> centralityMap = new HashMap<>();

        for (Vertex<Stop> stop : graph.vertices()) {
            int adjacentStops = graph.incidentEdges(stop).size();
            centralityMap.put(stop.element(), adjacentStops);
        }

        // Ordenar a lista de paragens por número de adjacências
        List<Map.Entry<Stop, Integer>> centralityList = new ArrayList<>(centralityMap.entrySet());
        centralityList.sort((entry1, entry2) -> entry2.getValue() - entry1.getValue());

        return centralityList;
    }

    /**
     * Obtém as 5 paragens com maior centralidade.
     *
     * @param graph O grafo que contém as paragens e rotas.
     * @return Uma lista das 5 paragens mais centrais, ordenada pela centralidade.
     */
    public List<Map.Entry<Stop, Integer>> getTop5Centrality(Graph<Stop, Route> graph) {
        List<Map.Entry<Stop, Integer>> sortedCentralityMetrics = getCentralityMetrics(graph).stream()
                .sorted((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue())) // Ordena decrescentemente
                .limit(5) // Limita aos 5 primeiros
                .collect(Collectors.toList());
        return sortedCentralityMetrics;
    }

    /**
     * Gera uma representação textual com as métricas do grafo.
     *
     * @param graph O grafo que contém as paragens e rotas.
     * @return Uma string formatada com todas as métricas calculadas.
     */
    public String getMetricsString(Graph<Stop, Route> graph) {
        Map<String, Integer> stopMetrics = getStopMetrics(graph);
        Map<String, Integer> routeMetrics = getRouteMetrics(graph);
        List<Map.Entry<Stop, Integer>> centralityMetrics = getCentralityMetrics(graph);

        StringBuilder metricsMessage = new StringBuilder("Transport Metrics:\n\n");

        // Paragens
        metricsMessage.append("Stops:\n")
                .append("Total: ").append(stopMetrics.get("Total Stops")).append("\n")
                .append("Isolated: ").append(stopMetrics.get("Isolated Stops")).append("\n")
                .append("Non Isolated: ").append(stopMetrics.get("Non Isolated Stops")).append("\n\n");

        // Rotas
        metricsMessage.append("Routes:\n")
                .append("Total: ").append(routeMetrics.get("Total Routes")).append("\n")
                .append("Possible: ").append(routeMetrics.get("Possible Routes")).append("\n\n");

        // Centralidade
        metricsMessage.append("Centrality:\n");
        for (Map.Entry<Stop, Integer> entry : centralityMetrics) {
            metricsMessage.append(entry.getKey().getStopName())
                    .append(" - ").append(entry.getValue()).append(" adjacent stops\n");
        }

        return metricsMessage.toString();
    }
}
