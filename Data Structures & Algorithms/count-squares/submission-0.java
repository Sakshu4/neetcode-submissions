class CountSquares {
    private int[][] counts;
    private List<int[]> uniquePoints;

    public CountSquares() {
        counts = new int[1001][1001];
        uniquePoints = new ArrayList<>();
    }
    
    public void add(int[] point) {
        int x = point[0];
        int y = point[1];
        if (counts[x][y] == 0) {
            uniquePoints.add(point);
        }
        counts[x][y]++;
    }
    
    public int count(int[] point) {
        int qx = point[0];
        int qy = point[1];
        int totalSquares = 0;

        for (int[] p : uniquePoints) {
            int px = p[0];
            int py = p[1];

            if (Math.abs(qx - px) != Math.abs(qy - py) || qx == px) {
                continue;
            }

            totalSquares += counts[px][py] * counts[qx][py] * counts[px][qy];
        }

        return totalSquares;
    }
}