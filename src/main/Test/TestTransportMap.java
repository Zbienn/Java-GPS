import com.brunomnsilva.smartgraph.graph.Edge;
import com.brunomnsilva.smartgraph.graph.Graph;
import com.brunomnsilva.smartgraph.graph.GraphEdgeList;
import com.brunomnsilva.smartgraph.graph.Vertex;
import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.pa.model.Route;
import pt.pa.model.Stop;
import static org.junit.jupiter.api.Assertions.*;
import pt.pa.controller.TransportMap;

import java.util.Collection;

public class TestTransportMap {

    private TransportMap transportMap;


    @BeforeEach
    void setUp() {
        Graph<Stop, Route> graph = new GraphEdgeList<>();
        transportMap = new TransportMap(graph);
    }


    @Test
    void testAddStopSuccessfully() {
        transportMap.addStop("S1", "Stop 1", 41.1579, -8.6291, 100, 200);

        Vertex<Stop> stopVertex = null;
        for (Vertex<Stop> vertex : transportMap.getGraph().vertices()) {
            if (vertex.element().getStopCode().equals("S1")) {
                stopVertex = vertex;
            }
        }

        // Verificar se o stop foi adicionado com sucesso
        assertNotNull(stopVertex, "Stop should be added to the graph.");
        assertEquals(1, transportMap.getGraph().numVertices(), "The graph should contain 1 stop.");
    }


    @Test
    void testAddStopDuplicate() {
        transportMap.addStop("S1", "Stop 1", 41.1579, -8.6291, 100, 200);
        // Tentar adicionar um stop com o mesmo código
        transportMap.addStop("S1", "Stop 1 Duplicate", 41.1580, -8.6292, 200, 300);

        // Verificar que o número de vértices no grafo não foi alterado
        assertEquals(1, transportMap.getGraph().numVertices(), "The graph should still contain only 1 stop after trying to add a duplicate.");
    }


    @Test
    void testAddStopWithNullCode() {
        try {
            transportMap.addStop(null, "Stop 1", 41.1579, -8.6291, 100, 200);
            fail("An exception should have been thrown due to null code.");
        } catch (IllegalArgumentException e) {
            assertEquals("Stop code cannot be empty.", e.getMessage());
        }
    }

    @Test
    void testAddStopWithNullName() {
        try {
            transportMap.addStop("S1", null, 41.1579, -8.6291, 100, 200);
            fail("An exception should have been thrown due to null name.");
        } catch (IllegalArgumentException e) {
            assertEquals("Stop code cannot be empty.", e.getMessage());
        }
    }

    @Test
    void testAddRouteSuccessfully() {
        transportMap.addStop("S1", "Stop 1", 41.1579, -8.6291, 100, 200);
        transportMap.addStop("S2", "Stop 2", 41.1580, -8.6292, 200, 300);

        Collection<Vertex<Stop>> vertices = transportMap.getGraph().vertices();
        Vertex<Stop> start = null;
        Vertex<Stop> end = null;

        // Encontrar os vértices correspondentes aos códigos "S1" e "S2"
        for (Vertex<Stop> vertex : vertices) {
            if (vertex.element().getStopCode().equals("S1")) {
                start = vertex;
            }
            if (vertex.element().getStopCode().equals("S2")) {
                end = vertex;
            }
        }

        // Adicionar a rota entre os stops
        transportMap.addRoute(start, end, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110, 120, 130, 140,3.2);

        // Verificar se a rota foi adicionada com sucesso
        assertEquals(1, transportMap.getGraph().numEdges(), "There should be 1 route between the stops.");
    }

    @Test
    void testAddRouteWithNegativeDistance() {
        transportMap.addStop("S1", "Stop 1", 41.1579, -8.6291, 100, 200);
        transportMap.addStop("S2", "Stop 2", 41.1580, -8.6292, 200, 300);

        Collection<Vertex<Stop>> vertices = transportMap.getGraph().vertices();
        Vertex<Stop> start = null;
        Vertex<Stop> end = null;

        // Encontrar os vértices correspondentes aos códigos "S1" e "S2"
        for (Vertex<Stop> vertex : vertices) {
            if (vertex.element().getStopCode().equals("S1")) {
                start = vertex;
            }
            if (vertex.element().getStopCode().equals("S2")) {
                end = vertex;
            }
        }

        transportMap.addRoute(start, end, -10, -20, -30, -40, -50, -60, -70, -80, -90, -100, -110, -120, -130, -140, -32);

        // Verificar que a rota não foi adicionada
        assertEquals(0, transportMap.getGraph().numEdges(), "Route should not be added due to negative distances.");
    }

    @Test
    void testRemoveRouteSuccessfully() {
        transportMap.addStop("S1", "Stop 1", 41.1579, -8.6291, 100, 200);
        transportMap.addStop("S2", "Stop 2", 41.1580, -8.6292, 200, 300);

        Collection<Vertex<Stop>> vertices = transportMap.getGraph().vertices();
        Vertex<Stop> start = null;
        Vertex<Stop> end = null;

        for (Vertex<Stop> vertex : vertices) {
            if (vertex.element().getStopCode().equals("S1")) {
                start = vertex;
            }
            if (vertex.element().getStopCode().equals("S2")) {
                end = vertex;
            }
        }

        Edge<Route, Stop> routeEdge = transportMap.getGraph().insertEdge(start, end, new Route("S1", "S2", 20.0,20.0,20.0,20.5,20.5,20,20,20,20,20,20.5,20.5,20.5,0.0,20.3)); // Adiciona a rota ao grafo

        // Remover a rota
        transportMap.removeRoute(routeEdge); // Remove a rota

        // Verificar que a rota foi removida (não deve existir mais arestas entre S1 e S2)
        assertEquals(0, transportMap.getGraph().numEdges(), "Route should be removed.");
    }

    @Test
    void testRemoveRouteNotExist() {
        transportMap.addStop("S1", "Stop 1", 41.1579, -8.6291, 100, 200);
        transportMap.addStop("S2", "Stop 2", 41.1580, -8.6292, 200, 300);

        Collection<Vertex<Stop>> vertices = transportMap.getGraph().vertices();
        Vertex<Stop> start = null;
        Vertex<Stop> end = null;

        for (Vertex<Stop> vertex : vertices) {
            if (vertex.element().getStopCode().equals("S1")) {
                start = vertex;
            }
            if (vertex.element().getStopCode().equals("S2")) {
                end = vertex;
            }
        }

        // Não adicionamos nenhuma aresta, então tentaremos remover uma rota inexistente
        Edge<Route, Stop> routeEdge = transportMap.getGraph().insertEdge(start, end, new Route("S1", "S2", 20.5,20.6,20.2,20.3,20.3,20,20,20,20,20,20.6,20.3,20.3,0.0,20.3));

        // Tentando remover uma rota que não existe
        transportMap.removeRoute(routeEdge);

        // Verificar que a rota não foi removida (o número de arestas deve continuar igual)
        assertEquals(0, transportMap.getGraph().numEdges(), "No route should be removed as it doesn't exist.");
    }

    @Test
    void testRemoveStopSuccessfully() {
        transportMap.addStop("S1", "Stop 1", 41.1579, -8.6291, 100, 200);

        Vertex<Stop> stopVertex = null;
        for (Vertex<Stop> vertex : transportMap.getGraph().vertices()) {
            if (vertex.element().getStopCode().equals("S1")) {
                stopVertex = vertex;
            }
        }
        transportMap.removeStop(stopVertex);

        // Verificar se o stop foi removido (o número de vértices deve ser 0)
        assertEquals(0, transportMap.getGraph().numVertices(), "Stop should be removed from the graph.");
    }

    @Test
    void testRemoveStopNotExist() {
        transportMap.addStop("S1", "Stop 1", 41.1579, -8.6291, 100, 200);

        Stop stopInexistente = new Stop("S2", "Stop 2", 41.1580, -8.6292, 200, 300);

        Vertex<Stop> stopVertexNotExist = null;
        for (Vertex<Stop> vertex : transportMap.getGraph().vertices()) {
            if (vertex.element().getStopCode().equals("S2")) {
                stopVertexNotExist = vertex;
            }
        }

        // Tentar remover um stop inexistente
        transportMap.removeStop(stopVertexNotExist);

        // Verificar se o número de vértices não foi alterado
        // Esperamos que o número de vértices seja 1, pois a parada "S2" não existia no grafo
        assertEquals(1, transportMap.getGraph().numVertices(), "Stop that doesn't exist should not be removed.");
    }



}
