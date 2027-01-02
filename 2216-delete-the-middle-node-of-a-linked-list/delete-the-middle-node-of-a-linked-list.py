# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def deleteMiddle(self, head: ListNode | None) -> ListNode | None:
        if not head or not head.next:
            return None

        count = 0
        i = 0
        start = head

        while start:
            count += 1
            start = start.next

        start = head

        while i < (count // 2) - 1:
            start = start.next
            i += 1

        start.next = start.next.next

        return head