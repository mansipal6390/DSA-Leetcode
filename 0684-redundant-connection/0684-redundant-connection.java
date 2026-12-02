class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        DisjointSetUnion dsu = new DisjointSetUnion();
        for(int i = 1 ; i<=edges.length ; i++){
            dsu.createSet(i);
        }
        for(int arr[] : edges){
            int u = arr[0];
            int v = arr[1];

            if(dsu.find(u)==dsu.find(v)){
                return arr;
            }else{
                dsu.union(u, v);
            }
        }
     return new int[0];  
        
    }
    public class DisjointSetUnion {
	class Node{
		int data;
		int rank;
		Node parent;
	}
	HashMap<Integer,Node> map = new HashMap<>();
	public void createSet(int v) {
		Node nn = new Node();
		nn.data=v;
		nn.rank=0;
		nn.parent=nn;
		map.put(v,nn);
	}
	public int find(int v) {
		Node nn= map.get(v);
		return find(nn).data;
	}
	public Node find(Node nn) {
		if(nn.parent==nn) {
			return nn;
		}
		return find(nn.parent);
	}
	public void union(int v1,int v2) {
		Node nn1=map.get(v1);
		Node nn2=map.get(v2);
		Node rn1=find(nn1);
		Node rn2=find(nn2);
		if(rn1.rank==rn2.rank) {
			rn1.parent=rn2;
			rn2.rank++;
		}
		if(rn1.rank>rn2.rank) {
			rn2.parent=rn1;
		}
		else {
			rn1.parent=rn2;
    }	}
}
}