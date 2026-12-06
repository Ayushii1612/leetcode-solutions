class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> result = new ArrayList<>();
        Set<String> dict = new HashSet<>(wordList);

        if (!dict.contains(endWord)) {
            return result;
        }

        Map<String, Integer> dist = new HashMap<>();
        Map<String, List<String>> parents = new HashMap<>();

        Queue<String> queue = new LinkedList<>();
        queue.add(beginWord);
        dist.put(beginWord, 0);

        boolean found = false;

        while (!queue.isEmpty() && !found) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                String word = queue.remove();
                int level = dist.get(word);

                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[pos] = c;
                        String next = new String(chars);

                        if (!dict.contains(next)) continue;

                        if (!dist.containsKey(next)) {
                            dist.put(next, level + 1);
                            parents.put(next, new ArrayList<>());
                            parents.get(next).add(word);
                            queue.add(next);
                            if (next.equals(endWord)) found = true;
                        } else if (dist.get(next) == level + 1) {
                            parents.get(next).add(word);
                        }
                    }
                    chars[pos] = original;
                }
            }
        }

        if (found) {
            LinkedList<String> path = new LinkedList<>();
            path.add(endWord);
            buildPaths(endWord, beginWord, parents, path, result);
        }

        return result;
    }

    private void buildPaths(String word, String beginWord,
                            Map<String, List<String>> parents,
                            LinkedList<String> path,
                            List<List<String>> result) {
        if (word.equals(beginWord)) {
            result.add(new ArrayList<>(path));   
            return;
        }

        for (String parent : parents.get(word)) {
            path.addFirst(parent);               
            buildPaths(parent, beginWord, parents, path, result);
            path.removeFirst();                  
        }
    }
}