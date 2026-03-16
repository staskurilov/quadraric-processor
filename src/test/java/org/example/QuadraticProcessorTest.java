package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuadraticProcessorTest {
    
    @Test
    public void testLargestRoot() throws QuadraticProcessor.NoRootsException {
        // Два корня
        QuadraticProcessor p1 = new QuadraticProcessor(new QuadraticEquation(1, -3, 2));
        assertEquals(2.0, p1.getLargestRoot(), 0.000000000000001);
        
        // Один корень
        QuadraticProcessor p2 = new QuadraticProcessor(new QuadraticEquation(1, -2, 1));
        assertEquals(1.0, p2.getLargestRoot(), 0.000000000000001);
        
        // Отрицательные корни
        QuadraticProcessor p3 = new QuadraticProcessor(new QuadraticEquation(1, 5, 6));
        assertEquals(-2.0, p3.getLargestRoot(), 0.000000000000001);
    }
    
    @Test
    public void testNoRoots() {
        QuadraticProcessor p = new QuadraticProcessor(new QuadraticEquation(1, 0, 1));
        assertThrows(QuadraticProcessor.NoRootsException.class, p::getLargestRoot);
    }
}