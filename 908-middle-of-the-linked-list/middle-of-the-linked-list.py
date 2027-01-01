# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def middleNode(self, head: ListNode | None) -> ListNode | None:
        start = head
        count = 0

        while start:
            count += 1
            start = start.next

        start = head

        for i in range(count // 2):
            start = start.next

        return start
        