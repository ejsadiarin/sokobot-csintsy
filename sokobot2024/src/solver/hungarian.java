package solver;
import java.util.Arrays;

public class hungarian {
    public static int n;
    public static int cost[][];
    public static int matched;
    public static int label_X[], label_Y[];
    public static int vertex_X[];
    public static int vertex_Y[];
    public static boolean C[], G[];
    public static int slack[];
    public static int slackx[];
    public static int prev[];

    public static void init_labels() {
        Arrays.fill(label_X, 0);
        Arrays.fill(label_Y, 0);
        for (int x = 0; x < n; x++) {
            for (int y = 0; y < n; y++) {
                label_X[x] = Math.max(label_X[x], cost[x][y]);
            }
        }
    }

    public static void update_labels() {
        int x, y;
        int delta = 99999999;
        
        for (y = 0; y < n; y++) {
            if (!G[y]) {
                delta = Math.min(delta, slack[y]);
            }
        }
        
        for (x = 0; x < n; x++) {
            if (C[x]) {
                label_X[x] -= delta;
            }
        }
        
        for (y = 0; y < n; y++) {
            if (G[y]) {
                label_Y[y] += delta;
            }
        }
        
        for (y = 0; y < n; y++) {
            if (!G[y]) {
                slack[y] -= delta;
            }
        }
    }

    public static void add_to_tree(int x, int prev_x) {
        C[x] = true; 
        prev[x] = prev_x;
        
        for (int y = 0; y < n; y++) {
            if (label_X[x] + label_Y[y] - cost[x][y] < slack[y]) {
                slack[y] = label_X[x] + label_Y[y] - cost[x][y];
                slackx[y] = x;
            }
        }
    }

    public static void augment() {
        if (matched == n) {
            return; 
        }
        
        int x, y; 
        int q[] = new int[n], wr = 0, rd = 0; 

        Arrays.fill(C, false); 
        Arrays.fill(G, false); 
        Arrays.fill(prev, -1); 
        int root = -1;

        for (x = 0; x < n; x++) {
            if (vertex_X[x] == -1) {
                q[wr++] = root = x;
                prev[x] = -2;
                C[x] = true;
                break;
            }
        }
        
        if (root == -1) {
            return;
        }
        
        for (y = 0; y < n; y++) {
            slack[y] = label_X[root] + label_Y[y] - cost[root][y];
            slackx[y] = root;
        }

        while (true) {
            while (rd < wr) {
                x = q[rd++];
                
                for (y = 0; y < n; y++) {
                    if (cost[x][y] == label_X[x] + label_Y[y] && !G[y]) {
                        if (vertex_Y[y] == -1) {
                            break;
                        } else {
                            G[y] = true; // Else just add y to T
                            q[wr++] = vertex_Y[y]; // Add vertex vertex_Y[y], which is matched
                            add_to_tree(vertex_Y[y], x); 
                        }
                    }
                }
                
                if (y < n) {
                    break; // Augmenting path found!
                }
            }
            
            if (y < n) {
                break; // Augmenting path found!
            }

            update_labels(); // Augmenting path not found, so improve labeling

            wr = rd = 0; 
            for (y = 0; y < n; y++) {
                if (!G[y] && slack[y] == 0) {
                    if (vertex_Y[y] == -1) {
                        x = slackx[y];
                        break;
                    } else {
                        G[y] = true; 
                        if (!C[vertex_Y[y]]) {
                            q[wr++] = vertex_Y[y]; 
                            add_to_tree(vertex_Y[y], slackx[y]); 
                        }
                    }
                }
            }
            
            if (y < n) {
                break;
            }
        }

        if (y < n) {
            matched++;
            for (int cx = x, cy = y, ty; cx != -2; cx = prev[cx], cy = ty) {
                ty = vertex_X[cx];
                vertex_Y[cy] = cx;
                vertex_X[cx] = cy;
            }
            augment(); 
        }
    }

    public static int[] hungarian() {
        matched = 0;
        vertex_X = new int[n];
        vertex_Y = new int[n];
        Arrays.fill(vertex_X, -1);
        Arrays.fill(vertex_Y, -1);
        init_labels();
        augment();
        return vertex_X;
    }

    public static int[] assignmentProblem(int Arr[], int N) {
        n = N;
        cost = new int[n][n];
        label_X = new int[n];
        label_Y = new int[n];
        C = new boolean[n];
        G = new boolean[n];
        slack = new int[n];
        slackx = new int[n];
        prev = new int[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cost[i][j] = -1 * Arr[i * n + j];
            }
        }

        int[] ans = hungarian();
        return ans;

        // returns the index of crate assigned to goal i;
    }
}
