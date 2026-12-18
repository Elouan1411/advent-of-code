package day05

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ButtonsActionTest {
    @Test
    fun append() {
        assertEquals(2, append(2, 0))
        assertEquals(35, append(5, 3))
    }

    @Test
    fun divide(){
        assertEquals(16, divide(7, 118))
        assertEquals(2, divide(7, 16))
    }

    @Test
    fun replace(){
        assertEquals(808, replace(1,8,101))
        assertEquals(8, replace(0,8,8))
    }

    @Test
    fun toOctal(){
        assertEquals(173, toOctal(123))
        assertEquals(255, toOctal(173))
    }

    @Test
    fun backspace(){
        assertEquals(0, backspace(8))
        assertEquals(2, backspace(26))
        assertEquals(0, backspace(0))
    }

}