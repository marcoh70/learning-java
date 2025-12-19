package org.java.streams;


/*
    distinct() returns a stream with duplicate values removed.
    equals() is used i.e. case sensitive

    distinct() is a stateful intermediate operation.
    It behaves like a filter - if it has not seen  the object previously, it passes it on and remembers it;
    if it has seen it already, it filters it out.
 */
public class IntermediateOperationDistinct {
}
