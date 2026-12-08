class RandomizedCollection {

    List<Integer> list;
    Map<Integer, Set<Integer>> map;
    Random random;

    public RandomizedCollection() {
        list = new ArrayList<>();
        map = new HashMap<>();
        random = new Random();
    }

    public boolean insert(int val) {

        boolean result = !map.containsKey(val);

        map.putIfAbsent(val, new HashSet<>());

        map.get(val).add(list.size());

        list.add(val);

        return result;
    }

    public boolean remove(int val) {

        if (!map.containsKey(val)) {
            return false;
        }

        // Get an index of val
        int index = map.get(val).iterator().next();

        // Get the last element
        int lastIndex = list.size() - 1;
        int lastVal = list.get(lastIndex);

        // Remove index from val's index set
        map.get(val).remove(index);

        // Remove last index from lastVal's index set
        map.get(lastVal).remove(lastIndex);

        // Move last element to the deleted position
        list.set(index, lastVal);

        // Update lastVal's index
        if (index != lastIndex) {
            map.get(lastVal).add(index);
        }

        // Remove last element
        list.remove(lastIndex);

        // Remove empty entry
        if (map.get(val).isEmpty()) {
            map.remove(val);
        }

        return true;
    }

    public int getRandom() {

        int index = random.nextInt(list.size());

        return list.get(index);
    }
}
