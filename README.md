# Sweep line in Java

## Meeting Rooms II

Find the fewest rooms needed to host every meeting. Each pair represents a half-open interval `[start, end)`. A room is available again at the end time. An empty schedule or a zero-duration meeting needs no rooms.

Record +1 at each start and −1 at each end in a TreeMap. Sweep through the timestamps in ascending order, adding each timestamp's net change to the occupied count. The peak count is the minimum room count: every meeting active at the peak needs its own room, and a room can be reused as soon as its meeting ends.

For `[0, 10)` followed by `[10, 20)`, the net change at time 10 is zero. One meeting ends as the next starts, so occupancy stays at one. Grouping events at the same time prevents counting a temporary overlap.

## Big O complexity

For n meetings and u distinct timestamps recorded in the map, building it takes O(n log(u + 2)) time and the sweep takes O(u) time. In the worst case, the method takes **O(n log n) time** and **O(n) auxiliary space**. It stores one map entry per distinct timestamp and leaves the input unchanged.

## Run

```sh
javac SweepLine.java
java SweepLine
```

Expected room counts for the overlapping and back-to-back examples

```text
2
1
```
