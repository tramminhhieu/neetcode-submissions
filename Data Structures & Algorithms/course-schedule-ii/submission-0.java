class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        int[] indegree = new int[numCourses];

        for (int[] pre : prerequisites) {
            int course = pre[0], prereq = pre[1];
            graph.get(prereq).add(course);   // cạnh prereq → course (prereq học TRƯỚC)
            indegree[course]++;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) queue.offer(i);
        }

        int[] order = new int[numCourses];
        int index = 0;
        while (!queue.isEmpty()) {
            int current = queue.poll();
            order[index++] = current;        // học xong môn này → ghi vào thứ tự
            for (int next : graph.get(current)) {
                if (--indegree[next] == 0) { // đã đủ tiên quyết
                    queue.offer(next);
                }
            }
        }

        // Chưa ghi đủ → còn môn kẹt trong chu trình
        return index == numCourses ? order : new int[0];
    }
}