
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Codec {

     // Encodes a tree to a single string.
     public String serialize(TreeNode root) {
         return recursiveSerialize(root, "");
        
    }

    
    
    private String recursiveSerialize(TreeNode root, String str) {
        if (root == null) {
            str += "null,";
        } else {
            /**
             * If root is not null, then it has left and/or right subtree
             */
            str += String.valueOf(root.val) + ",";
            str = recursiveSerialize(root.left, str);
            str = recursiveSerialize(root.right, str);
        }
        return str;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] strArray = data.split(",");
        List<String> strList = new LinkedList<>(Arrays.asList(strArray));
       return recursiveDeserialize(strList);

    }

    private TreeNode recursiveDeserialize(List<String> str) {
        /**
         * base case
         */
        if (str.get(0).equals("null")) {
            str.remove(0);
            return null;
        }
        /**
         * we ree the current value of str as a root node and we find left subtree and right subtree
         */
        TreeNode root = new TreeNode(Integer.parseInt(str.get(0)));
        /**
         * remove the 0th value since it is already converted in a TreeNode
         */
        str.remove(0);
        root.left = recursiveDeserialize(str);
        root.right = recursiveDeserialize(str);
        
        return root;
        
    }

}
