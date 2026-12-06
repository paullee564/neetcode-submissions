class Solution {
    public int ladderLength(String beginWord, String endWord,
                            List<String> wordList) {

        Set<String> words = new HashSet<>(wordList);

        if (!words.contains(endWord)) {
            return 0;
        }

        Queue<String> que = new ArrayDeque<>();
        que.offer(beginWord);
        words.remove(beginWord);

        int length = 1;

        while (!que.isEmpty()) {
            int size = que.size();

            for (int i = 0; i < size; i++) {
                String cur = que.poll();

                if (cur.equals(endWord)) {
                    return length;
                }

                char[] chars = cur.toCharArray();

                for (int j = 0; j < chars.length; j++) {
                    char original = chars[j];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) {
                            continue;
                        }

                        chars[j] = c;
                        String next = new String(chars);

                        if (words.contains(next)) {
                            que.offer(next);
                            words.remove(next);
                        }
                    }

                    chars[j] = original;
                }
            }

            length++;
        }

        return 0;
    }
}