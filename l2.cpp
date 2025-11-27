#include <iostream>
#include <vector>
#include <limits>
using namespace std;

#define INF 9999

int main() {
    int n, source;

    cout << "Enter number of nodes: ";
    cin >> n;

    vector<vector<int>> graph(n, vector<int>(n));
    cout << "Enter adjacency matrix (enter 0 for no direct link except diagonal):\n";

    for(int i = 0; i < n; i++) {
        for(int j = 0; j < n; j++) {
            cin >> graph[i][j];
            if (graph[i][j] == 0 && i != j)
                graph[i][j] = INF;   // No direct path
        }
    }

    cout << "Enter source node index (0 to " << n-1 << "): ";
    cin >> source;

    vector<int> distance(n, INF);
    vector<bool> visited(n, false);
    vector<int> parent(n, -1);

    distance[source] = 0;

    // Dijkstra Algorithm
    for (int count = 0; count < n - 1; count++) {
        int minDist = INF, u = -1;

        // Select unvisited node with smallest distance
        for (int i = 0; i < n; i++) {
            if (!visited[i] && distance[i] < minDist) {
                minDist = distance[i];
                u = i;
            }
        }

        visited[u] = true;

        // Update distances of neighbors of u
        for (int v = 0; v < n; v++) {
            if (!visited[v] && graph[u][v] != INF &&
                distance[u] + graph[u][v] < distance[v]) {

                distance[v] = distance[u] + graph[u][v];
                parent[v] = u;
            }
        }
    }

    cout << "\nShortest paths from source " << source << ":\n";
    for (int i = 0; i < n; i++) {
        cout << "Node " << i << ", Distance = " << distance[i] << " Path: ";

        int v = i;
        while (v != -1) {
            cout << v << " ";
            v = parent[v];
        }
        cout << endl;
    }

    return 0;
}
