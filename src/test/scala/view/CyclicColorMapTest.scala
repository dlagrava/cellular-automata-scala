package view

import munit.FunSuite

class CyclicColorMapTest extends FunSuite {

  private val map = CyclicColorMap(20)

  private def expectedArgb(value: Int): Int =
    val color = (value * 255 / 20) % 255
    0xff000000 | (color << 16) | (color << 8) | color

  test("CyclicColorMap(20) maps state 0 to black") {
    assertEquals(map.toArgb(0), 0xff000000)
  }

  test("CyclicColorMap(20) maps mid and high states to grayscale ARGB") {
    assertEquals(map.toArgb(1), expectedArgb(1))
    assertEquals(map.toArgb(10), expectedArgb(10))
    assertEquals(map.toArgb(19), expectedArgb(19))
  }

  test("CyclicColorMap(20) wraps state 20 back to black") {
    assertEquals(map.toArgb(20), 0xff000000)
  }

}
