class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        Map<Integer, List<Integer>> courseMap = new HashMap<>();

        for(int[] prereq: prerequisites) {

            int course = prereq[0];
            int prerequisite = prereq[1];

            courseMap.computeIfAbsent(course, k -> new ArrayList<>()).add(prerequisite);
        }

        int[] visited = new int[numCourses];
        for(int course = 0; course < numCourses; course++) {

            if(!canDoCourse(course, courseMap, visited)) return false;

        }
        return true;
    }

    private boolean canDoCourse(
        int course, Map<Integer, List<Integer>> courseMap, int[] visited
    ) {

        if(visited[course] == 1) return false;
        if(visited[course] == 2) return true;

        visited[course] = 1;
        List<Integer> courses = courseMap.getOrDefault(course, new ArrayList<>());
        for(int i = 0; i < courses.size(); i++) {

            if(!canDoCourse(courses.get(i), courseMap, visited)) return false;

        }

        visited[course] = 2;
        return true;

    }
}
