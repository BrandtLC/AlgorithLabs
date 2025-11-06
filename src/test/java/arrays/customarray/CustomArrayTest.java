package arrays.customarray;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.brandt.algorithlabs.arrays.customarray.CustomArray;

public class CustomArrayTest {

    private CustomArray array;

    @BeforeEach
    private void beforeEach() {
        array = new CustomArray(5);
        array.insert(0);
        array.insert(7);
        array.insert(8);

    }

    @Test
    void testInsert() {
        int value = 12;
        array.insert(value);

        assertEquals(4, array.getSize(),"Array deveria possuir 4 elementos válidos mas possui " + array.getSize());

        assertEquals(value, array.retrieve(3), "O elemento de índice 3 deveria ser 12");

        array.insert(value);

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> array.insert(value));
    }

    @Test
    void testInsertAt() {
        int value = 12;
        int index = 1;
        array.insertAt(index, value);

        assertEquals(4, array.getSize(),"Array deveria possuir 4 elementos válidos mas possui " + array.getSize());

        assertEquals(8, array.retrieve(3),"Elemento na posição 3 do array deveria ser 8" + array.getSize());

        assertEquals(12 , array.retrieve(index),
            String.format("Elemento de índice %d deveria ser %d",index, value)
            );

        
        IndexOutOfBoundsException ex1 = assertThrows(IndexOutOfBoundsException.class, () -> array.insertAt(-1, value));

        IndexOutOfBoundsException ex2 = assertThrows(IndexOutOfBoundsException.class, () -> array.insertAt(5, value));

        array.insert(value);

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> array.insert(value));
    }

    @Test
    void testDeleteAt() {
        int index = 1;
        array.deleteAt(index);

        assertEquals(8, array.retrieve(index), String.format("Valor do elemento de índice %d no array deveria ser 8", index));

        IndexOutOfBoundsException ex1 = assertThrows(IndexOutOfBoundsException.class, () -> array.deleteAt(-1));

        IndexOutOfBoundsException ex2 = assertThrows(IndexOutOfBoundsException.class, () -> array.deleteAt(3));
    }

    @Test
    void testFind() {
        int elementPosition = array.find(8);
        assertEquals(2, elementPosition);

        int invalidElement = array.find(12);
        assertEquals(-1, invalidElement);
    }

    @Test
    void testUpdate() {
        int newValue = 33;
        int index = 2;
        array.update(index, newValue);

        assertEquals(33, array.retrieve(index));

        IndexOutOfBoundsException ex1 = assertThrows(IndexOutOfBoundsException.class, () -> array.update(-1, newValue));

        IndexOutOfBoundsException ex2 = assertThrows(IndexOutOfBoundsException.class, () -> array.update(3, newValue));
    }
}
