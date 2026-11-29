
## demo01 - Queue
* FIFO - Queue as (String) --ArrayDeque/LinkedList
    * offer() -- add 
    * poll()  -- remove 
    * peek()  -- element 

## demo02 - Deque
#Deque<Integer> q = new ArrayDeque<>()
* Deque as Stack
    * offerFirst()
    * pollFirst()
    * peekFirst() *
* Deque as Queue
    * offerLast()
    * pollFirst()
    * peekFirst() *
* Time complexity --> O(1) , O(1) 

## demo03 - Queue as PriorityQueue(offer,poll ,String)(Elements are retrieved as per priority -- decided by Comparable (Natural Ordering)
* Comparable
* Comparator --- StringDescComparator(Elements are retrieved as per priority -- decided by given Comparator)
* Time complexity , heap sort , O(logn) 
## demo04 - Set of Strings
  #String
* HashSet
* LinkedHashSet
* TreeSet
* for-each loop

## demo05 - Set of Books ( id , name , subject , price) 
#set.add(new Book(4, "The Alchemist", "Novel", 493.23));
set.add(new Book(1, "The Archer", "Novel", 723.53));
set.add(new Book(5, "The Fountainhead", "Novel", 652.73));
set.add(new Book(2, "Atlas Shrugged", "Novel", 872.94));
set.add(new Book(6, "Harry Potter", "Novel", 423.68));
set.add(new Book(1, "The Archer", "Novel", 723.53));
set.add(new Book(3, "Lord of Rings", "Novel", 621.53));
System.out.println("Set Size: " + set.size());

* equals() and hashCode()
* Comparable TreeSet (Natural ordering) 
* TreeSet --- BookPriceComparator (Duplicates are removed) 

## demo06 - TreeSet<String>
* print set
* first(), last()
* headSet(), tailSet(), subSet()
* higer(), lower()
* descendingIterator()
* descendingSet() ( descSet) 

## demo07 - hashCode()
* Box class-

## demo08 - Maps
* HashMap --- Map<Integer,String> map = new HashMap<>();
map.put(415110, "Karad - Satara"); // returns -- null
map.put(411052, "Hinjawadi - Pune"); // returns -- null
map.put(411046, "Katraj - Pune"); // returns -- null
map.put(400027, "Byculla - Mumbai"); // returns -- null
map.put(411002, "Bajirao Rd - Pune"); // returns -- null
map.put(411037, "Marketyard - Pune"); // returns -- null
map.put(411007, "Aundh - Pune"); // returns -- null
map.put(411052, "HINJEWADI - Pune"); // when key is duplicate, value is overwritten
* size()
* put()
* get(pin) 
*getOrDefault() 
* map.keySet()
* map.values()
* entrySet() 


#####
getKeys(map);  
getValues(map); 
getKeyValuePair(map);
getValueByKey(map); 
removeEntry(map);  

