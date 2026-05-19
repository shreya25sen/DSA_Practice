import java.util.*;
import java.util.LinkedList;
import java.util.HashMap;
public class BinaryTreesB{
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    // static class BinaryTree{//will return root
    //     static int indx=-1; //static coz we have to update levels in the tree
    //     public static Node buildTree(int nodes[]){
    //         indx++;
    //         if(nodes[indx]==-1){
    //             return null;
    //         }

    //         Node newNode=new Node(nodes[indx]);
    //         newNode.left=buildTree(nodes);
    //         newNode.right=buildTree(nodes);

    //         return newNode;
    //     }
    //     public static void preorder(Node root){
    //         if(root==null){
    //             System.out.print(" -1 ");
    //             return;
                
    //         }
    //         System.out.print(" "+root.data+" ");
    //         preorder(root.left);
    //         preorder(root.right);
    //     }
    //     public static void inorder(Node root){
    //         if(root==null){
    //             return;
    //         }
    //         inorder(root.left);
    //         System.out.print(root.data+" ");
    //         inorder(root.right);
    //     }
    //     public static void postorder(Node root){
    //         if(root==null){
    //             return;
    //         }
    //         postorder(root.left);
    //         postorder(root.right);
    //         System.out.print(root.data+" ");
    //     }

        //level order traversal
        public static void levelOrder(Node root){
            if(root==null){
                return;
            }
            Queue<Node>q=new LinkedList<>();
            q.add(root);
            q.add(null);
            while(!q.isEmpty()){
                Node currNode=q.remove();
                if(currNode==null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }else{
                        q.add(null);
                    }
                }else{
                    System.out.print(currNode.data+" ");
                    if(currNode.left!=null){
                        q.add(currNode.left);
                    }
                    if(currNode.right!=null){
                        q.add(currNode.right);
                    }
                }
            }
        }
        public static int height(Node root){
            if(root==null){
                return 0;
            }
            int lh=height(root.left);
            int rh=height(root.right);
            return Math.max(lh,rh)+1;
        //}
    }
    public static int count(Node root){
        if(root==null){
            return 0;
        }
        int lh=count(root.left);
        int rh=count(root.right);
        return lh+rh+1;
    }
    public static int sum(Node root){
        if(root==null){
            return 0;
        }
        int leftSum=sum(root.left);
        int rightSum=sum(root.right);
        return leftSum+rightSum+root.data;
    }

    //diameter of a tree
    public static int diameter2(Node root){
        if(root==null){
            return 0;
        }
        int leftDia=diameter2(root.left);
        int leftHt=height(root.left);
        int rightDia=diameter2(root.right);
        int rightHt=height(root.right);

        int selfDia=leftHt+rightHt+1;

        return Math.max(selfDia,Math.max(leftDia,rightDia));
    }

    //for dia and ht calc with a complexity of 0(n)
    // static class Info{ //we make this class and then return its obj
    //     int dia;
    //     int ht;
    //     Info(int dia, int ht){
    //         this.dia=dia;
    //         this.ht=ht;
    //     }
    // }
    // public static Info diameter(Node root){ //0(n)
    //     if(root==null){
    //         return new Info(0,0);
    //     }
    //     Info leftInfo=diameter(root.left);
    //     Info rightInfo=diameter(root.right);

    //     int dia=Math.max(Math.max(leftInfo.dia,rightInfo.dia),leftInfo.ht+rightInfo.ht+1);
    //     int ht=Math.max(leftInfo.ht,rightInfo.ht)+1;

    //     return new Info(dia,ht);
    // }

    // finding subtree if exists or not
    public static boolean isIdentical(Node node,Node subRoot){
        if(node ==null && subRoot==null){ //if both null then identical
            return true;
        }else if(node==null || subRoot==null || node.data!=subRoot.data){ //one of them is not same then false
            return false;
        }
        if(!isIdentical(node.left, subRoot.left)){
            return false;
        }
        if(!isIdentical(node.right, subRoot.right)){
            return false;
        }
        return true;// when identical
    }

    public static boolean isSubTree(Node root,Node subRoot){
        if(root==null){
            return false;
        }
        if(root.data==subRoot.data){
            if(isIdentical(root,subRoot)){
                return true;
            }
        }
        boolean leftAns= isSubTree(root.left,subRoot); //lsubtree->true
        boolean rightAns= isSubTree(root.right,subRoot); 

        return leftAns||rightAns;
    }

    //top view of tree. here we will not have a return type of node coz we now will store the node val as well as the horizontal dist with it so
    static class Info{
        Node node;
        int hd; //horizontal dist from y-axis to the x axis where the node is located

        public Info(Node node, int hd){
            this.node=node;
            this.hd=hd;
        }
    }
    public static void TopView(Node root){
        //level order traversal hence we will require a queue data str.(bfs)
        Queue<Info>q=new LinkedList<>();
        //int for the hd and node for the node value
        HashMap<Integer,Node>map=new HashMap<>();
        int min=0,max=0;
        q.add(new Info(root,0));
        q.add(null);

        while(!q.isEmpty()){
            Info curr=q.remove(); //stores the values removed
            if(curr==null){
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                if(!map.containsKey(curr.hd)){//first time hd is occuring
                    map.put(curr.hd,curr.node);
                }
    
                if(curr.node.left!=null){
                    q.add(new Info(curr.node.left,curr.hd-1));  
                    min=Math.min(min,curr.hd-1);
                }
    
                if(curr.node.right!=null){
                    q.add(new Info(curr.node.right,curr.hd+1));  
                    max=Math.max(max,curr.hd+1);
                }         
            }
        }
        for(int i=min;i<=max;i++){
            System.out.print(map.get(i).data+" ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        // int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1}; 
        // BinaryTree tree=new BinaryTree();
        // Node root=tree.buildTree(nodes);
        // //System.out.println(root.data);

        // //tree.preorder(root);
        // //tree.inorder(root);
        // //tree.postorder(root);
        // tree.levelOrder(root);

        /*
         *     1
         *   /   \
         *  2     3
         * / \    /\
         * 4  5   6  7
         */
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);

        System.out.println(height(root));
        System.out.println(count(root));
        System.out.println(sum(root));

        //System.out.println(diameter(root).dia);
        //System.out.println(diameter(root).ht);
        /*
         *    2
         *   / \
            4    5
        */
       Node subRoot=new Node(2);
        subRoot.left=new Node(4);
        subRoot.right=new Node(5);

        System.out.println(isSubTree(root, subRoot));
        
        TopView(root);
    }
}

