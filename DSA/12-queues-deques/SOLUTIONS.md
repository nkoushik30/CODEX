# Queue/deque worked answers

## 1. FIFO representations

After offer1/2,poll1,offer3/4 at capacity3,physical ring cells are[4,2,3],head1,size3,logical[2,3,4]. Poll returns2,3,4; full offers fail before writes. Explicit size distinguishes full/empty. Capacity0 returns before modulo; capacity1 wraps to0 after a removal. Linked poll must clear tail when head becomes null,so the next offer establishes both endpoints. Linear shifts remaining elements,so dequeueO(n);linked/ring editsO(1),with fixed ring storageO(capacity). [Complete implementations](examples/QueueStructures.java),[model tests](tests/QueueChecks.java),[proof/two traces](01-fifo-representations/README.md).

## 2. Deques and adapters

Ring offerFirst moves head backward and writes;pollLast reads(head+size−1)%capacity before decrement. Two-stack logical order is outgoing top-to-bottom followed by incoming bottom-to-top. Transfer only when outgoing empty:offer1/2,poll1,offer3,poll2,poll3 must preserve2before3. Each item transfers once,so amortizedO(1),although one poll/peek may costO(n). One-queue stack push appends then rotates the old size:backing[2,1]+push3→[2,1,3]→[3,2,1]. PushO(n),pop/peekO(1). [Source](examples/QueueStructures.java),[independent sequence models](tests/QueueChecks.java),[lesson](02-deques-adapters/README.md).

## 3. Priority stream and scheduling

Stream[2,3,2,4,3,4]answers2,2,3,3,4,absent. Enqueue only first occurrences;counts saturate2;discard repeated front candidates. Front is earliest unique because candidates retain first occurrence order. Task0runs[0,5),then shortest ready2runs[5,6),then1runs[6,9). FCFS instead runs1then2,but still ends9;individual completion times differ. Empty ready heap jumps to next arrival;admit ALL arrivals≤clock before choosing. Ties are duration,arrival,id. Equal-duration tasks(9,4,2),(3,4,2)run3then9 after idle0..4. Heap iteration is not sorted;remove selects the minimum. RuntimeO(nlog n),stream expectedO(n). [Source](examples/QueueApplications.java),[prefix/ready-set rescan tests](tests/QueueChecks.java),[proof/traces](03-priority-stream-scheduling/README.md).

## 4. Monotonic windows

Maxima[3,3,5,5,6,7],minima[−1,−3,−3,−3,3,3]. Store indices;expire front≤right−width;pop back≤incoming for max or≥incoming for min. New equal candidates dominate older equals because they expire later. Front is the best eligible candidate;each index enters/leaves once,soO(n)time/O(width)auxiliary space plus output. Width1returns input values,widthn one extremum,invalid widthrejects. [Canonical source](../05-sliding-window/examples/WindowApplications.java),[independent scans](../05-sliding-window/tests/WindowChecks.java),[lesson](04-monotonic-windows/README.md).

## 5. Breadth first frontiers

FIFO dequeues nondecreasing distance layers. Any shorter path's predecessor would be processed earlier,so marking on enqueue makes first distance shortest and prevents duplicates. Initialize all distinct sources at0before processing. On0→1,2;1→3;2→3;4isolated,source0gives[0,1,1,2,−1]. Grid011/110with both zeros initialized gives[[0,1,1],[1,1,0]];no zero gives−1everywhere.

Adversary0neighbors[2,1],1→3,2→4,3→4:using same-end push/pop may process1then3andmark4at3before2can offer its length2path. Original code uses addLast/removeFirst and returns2. Multi-source chain0→1→2→3→4,sources0/3gives[0,1,2,0,1]. RuntimeO(V+E+S),including duplicate-source processing;adjacency copyO(V+E)keeps arbitrary list inputs efficient. GridO(RC). [Complete implementations](examples/QueueBfs.java),[Floyd/Manhattan/adversarial tests](tests/QueueBfsChecks.java),[proof/traces](05-breadth-first-frontiers/README.md).

[Exercises](EXERCISES.md) · [Chapter](README.md)
