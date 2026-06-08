Task 2: ConcurrentModificationException Analysis


1. What is the exact cause?

ArrayList internally keeps a modification counter. When we try to remove or add elements while looping over the list, this counter gets updated but the
iterator is not aware of this change. So on the next iteration step it detects the mismatch and throws ConcurrentModificationException.



2. What code pattern triggered this at line 142?

I think somewhere in filterTransactions() method a list.remove() was called inside a for-each loop.it is common mistake.
The loop is still iterating and we are modifying the list at the same time
which causes the issue.

Also since this was happening only at peak load, there is a chance that multiple threads were accessing the same list simultaneously. ArrayList is
not thread safe so this could also trigger the same exception.



3. How to fix it?

The easiest fix I can suggest is to use removeIf() which takes care of the removalinternally without breaking the iteration.

If multiple threads are the reason then we need to ensure proper synchronization while accessing the list, either by making it thread safe
or by redesigning the flow so the list is not shared across threads.