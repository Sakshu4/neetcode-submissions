class TimeMap {
    private Map<String, List<Pair>> store;

    private static class Pair {
        int timestamp;
        String value;

        Pair(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    public TimeMap() {
        store = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Pair> list = store.get(key);
        if (list == null) {
            return "";
        }

        int left = 0;
        int right = list.size() - 1;
        String result = "";

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Pair current = list.get(mid);

            if (current.timestamp <= timestamp) {
                result = current.value;
                left = mid + 1; 
            } else {
                right = mid - 1;
            }
        }

        return result;
    }
}