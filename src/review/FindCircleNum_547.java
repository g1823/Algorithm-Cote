package review;

/**
 * @author: gj
 * @description: 547. 省份数量_复习
 */
public class FindCircleNum_547 {

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < isConnected.length; i++) {
            // 只需要遍历左上角就行，因为isConnected[i][j] == 1，那么isConnected[j][i]也一定==1
            for (int j = 0; j < i; j++) {
                if (isConnected[i][j] == 1) {
                    union(i, j, parent, rank);
                }
            }
        }
        int count = 0;
        for (int i = 0; i < parent.length; i++) {
            if(i == parent[i]){
                count++;
            }
        }
        return count;
    }

    private void union(int i, int j, int[] parent, int[] rank) {
        int rootI = find(i, parent);
        int rootJ = find(j, parent);
        if (rootI == rootJ) {
            return;
        }
        if (rank[rootI] > rank[rootJ]) {
            parent[rootJ] = rootI;
        } else if (rank[rootI] < rank[rootJ]) {
            parent[rootI] = rootJ;
        } else {
            parent[rootJ] = rootI;
            rank[rootI]++;
        }
    }

    private int find(int i, int[] parent) {
        if (i != parent[i]) {
            parent[i] = find(parent[i], parent);
        }
        return parent[i];
    }
}
