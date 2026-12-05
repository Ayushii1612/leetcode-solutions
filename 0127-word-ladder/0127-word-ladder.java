class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);

        if (!dict.contains(endWord)) {
            return 0;                          
        }

        Queue<String> queue = new LinkedList<>();
        queue.add(beginWord);
        dict.remove(beginWord);                
        int steps = 1;                         

        while (!queue.isEmpty()) {
            int size = queue.size();           

            for (int i = 0; i < size; i++) {
                String word = queue.remove();

                if (word.equals(endWord)) {
                    return steps;
                }

                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) {
                            continue;
                        }
                        chars[pos] = c;
                        String next = new String(chars);

                        if (dict.contains(next)) {
                            dict.remove(next);    
                            queue.add(next);
                        }
                    }

                    chars[pos] = original;          
                }
            }

            steps = steps + 1;                     
        }

        return 0;
    }
}