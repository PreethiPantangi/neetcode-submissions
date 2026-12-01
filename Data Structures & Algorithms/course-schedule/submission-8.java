class Solution {

    private int[] visited;
    private Map<Integer, List<Integer>> map;

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        map = new HashMap<>();

        for(int[] prerequisite : prerequisites) {

            int course = prerequisite[0];
            int prereq = prerequisite[1];

            map.computeIfAbsent(course, k -> new ArrayList<>()).add(prereq);

        }

        visited = new int[numCourses];

        for(int course = 0; course < numCourses; course++) {
            if(!canDoCourse(course)) return false;
        }
        return true;
    }

    private boolean canDoCourse(int course) {

        if(visited[course] == 1) return false;
        if(visited[course] == 2) return true;

        visited[course] = 1;

        List<Integer> courses = map.getOrDefault(course, new ArrayList<>());
        for(int i = 0; i < courses.size(); i++) {
            if(!canDoCourse(courses.get(i))) return false;
        }

        visited[course] = 2;
        return true;
    }
}
