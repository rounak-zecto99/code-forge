class Bitset {
    boolean[] set;
    int one;
    int zero;
    boolean expected;

    public Bitset(int size) {
        set = new boolean[size];
        one = 0;
        zero = size;
        expected = true;
    }

    public void fix(int idx) {
        if (set[idx] == expected) {
            return;
        }
        set[idx] = expected;
        one++;
        zero--;
    }

    public void unfix(int idx) {
        if (set[idx] != expected) {
            return;
        }
        set[idx] = !expected;
        zero++;
        one--;
    }

    public void flip() {
        expected = !expected;
        int temp = one;
        one = zero;
        zero = temp;
    }

    public boolean all() {
        return one == set.length;
    }

    public boolean one() {
        return one > 0;
    }

    public int count() {
        return one;
    }

    public String toString() {
        char[] result = new char[set.length];

        for (int i = 0; i < set.length; i++) {
            result[i] = set[i] == expected ? '1' : '0';
        }

        return new String(result);
    }
}

/**
 * Your Bitset object will be instantiated and called as such:
 * Bitset obj = new Bitset(size);
 * obj.fix(idx);
 * obj.unfix(idx);
 * obj.flip();
 * boolean param_4 = obj.all();
 * boolean param_5 = obj.one();
 * int param_6 = obj.count();
 * String param_7 = obj.toString();
 */