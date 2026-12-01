class Solution {
    public int countComponents(int n, int[][] edges) {
        Node[] found = new Node[n];

        for(int[] edge: edges){
            int a = edge[0];
            int b = edge[1];

            if(found[a] == null){
                found[a] = new Node(a);
            }
            if(found[b] == null){
                found[b] = new Node(b);
            }
            found[a].neighbors.add(found[b]);
            found[b].neighbors.add(found[a]);
        }

        for(int i = 0; i < n; i++){
            if(found[i] == null){
                found[i] = new Node(i);
            }
        }

        Set<Node> seen = new HashSet<Node>();
        int count = 0;
        for(Node x: found){
            if(seen.size() == n){
                break;
            }
            if(seen.contains(x)){
                continue;
            }
            dfs(x, seen);
            count++;
        }
        return count;
    }

    public void dfs(Node cur, Set<Node> seen){
       if(seen.contains(cur)){
            return;
       }
        seen.add(cur);
        for(Node neighbor: cur.neighbors){
            dfs(neighbor, seen);
            neighbor.neighbors.remove(neighbor);
        }
    }
}

class Node{
    int value;
    List<Node> neighbors;

    public Node(int value){
        this.value = value;
        this.neighbors = new ArrayList<>();
    }
}
