/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        // linkedlist k element ko stack me push
        while(l1 != null){
            s1.push(l1.val);
            l1 = l1.next;
        }
        while(l2 != null){
            s2.push(l2.val);
            l2= l2.next;
        }

        int carry =0;
        ListNode head =null;  // result ll is initially empty 

        // performing sum using both stacks
        while(!s1.isEmpty() || !s2.isEmpty() || carry != 0){
            int sum= carry;  // prev  carry ko store kr diya 

            if(!s1.isEmpty()){
                sum += s1.pop();
            }
            if(!s2.isEmpty()){
                sum += s2.pop();
            }

            int digit= sum % 10;
            carry = sum /10;

            // new node banaya aur usko 
            ListNode newNode = new ListNode(digit);
            newNode.next = head;
            head= newNode;

        }
        return head;
    }
}