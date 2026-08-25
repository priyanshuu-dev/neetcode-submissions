# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution(object):
    def reverseList(self, head):
        prev=None
        temp=head
        while temp:
            second=temp.next
            temp.next=prev
            prev=temp
            temp=second

        return prev
        