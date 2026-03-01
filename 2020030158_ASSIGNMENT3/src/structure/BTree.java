package structure;

import counters.NodeAccesses;
import nodes.*;

/**
 * A B+ tree
 * Since the structures and behaviors between internal node and external node are different, 
 * so there are two different classes for each kind of node.
 * @param <TKey> the data type of the key
 * @param <TValue> the data type of the value
 */

public class BTree<TKey extends Comparable<TKey>, TValue> {
	private BTreeNode<TKey> root;
	private int leafOrder;
	
	public BTree(int leafOrder) {
		this.leafOrder = leafOrder;
		this.root = new BTreeLeafNode<TKey, TValue>(this.leafOrder);
	}

	/**
	 * Insert a new key and its associated value into the B+ tree.
	 */
	public void insert(TKey key, TValue value,int counterIndex,int cmpNum) {
		BTreeLeafNode<TKey, TValue> leaf = this.findLeafNodeShouldContainKey(key,counterIndex,cmpNum);
		leaf.insertKey(key, value);
		
		if (leaf.isOverflow()) {
			BTreeNode<TKey> n = leaf.dealOverflow();
			if (n != null)
				this.root = n; 
		}
	}
	
	/**
	 * Search a key value on the tree and return its associated value.
	 */
	public TValue search(TKey key,int counterIndex,int cmpNum) {
		BTreeLeafNode<TKey, TValue> leaf = this.findLeafNodeShouldContainKey(key,counterIndex,cmpNum);
		
		int index = leaf.search(key,cmpNum);
		return (index == -1) ? null : leaf.getValue(index);
	}
	
	/**
	 * Delete a key and its associated value from the tree.
	 */
	public void delete(TKey key,int counterIndex,int cmpNum) {
		BTreeLeafNode<TKey, TValue> leaf = this.findLeafNodeShouldContainKey(key,counterIndex,cmpNum);
		
		if (leaf.delete(key,cmpNum) && leaf.isUnderflow()) {
			BTreeNode<TKey> n = leaf.dealUnderflow();
			if (n != null)
				this.root = n; 
		}
	}
	
	/**
	 * Search the leaf node which should contain the specified key
	 */
	@SuppressWarnings("unchecked")
	private BTreeLeafNode<TKey, TValue> findLeafNodeShouldContainKey(TKey key,int counterIndex,int cmpNum) {
		BTreeNode<TKey> node = this.root;
		while (NodeAccesses.increaseCounter(counterIndex) && node.getNodeType() == TreeNodeType.InnerNode ) {
			node = ((BTreeInnerNode<TKey>)node).getChild( node.search(key,cmpNum) );
		}
		
		return (BTreeLeafNode<TKey, TValue>)node;
	}

	public int getLeafOrder() {
		return leafOrder;
	}
	
}
