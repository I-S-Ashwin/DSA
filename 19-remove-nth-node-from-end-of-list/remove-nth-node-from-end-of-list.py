# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def removeNthFromEnd(self, head: ListNode | None, n: int) -> ListNode | None:
        count = 0
        start = head

        while start:
            count += 1
            start = start.next

        if count == n:
            return head.next

        start = head

        for i in range(count - n - 1):
            start = start.next

        start.next = start.next.next

        return head