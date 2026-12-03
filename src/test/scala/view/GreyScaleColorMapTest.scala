package view

import munit.FunSuite

class GreyScaleColorMapTest extends FunSuite {

  private val states = 100
  private val map = GreyScaleColorMap(states)

  private def expectedArgb(value: Int): Int =
    val color = (value * 255 / states) % 255
    0xff000000 | (color << 16) | (color << 8) | color

  test("GreyScaleColorMap(20) maps state 0 to black") {
    assertEquals(map.toArgb(0), 0xff000000)
  }

  test("CyclicColorMap(20) maps mid and high states to grayscale ARGB") {
    assertEquals(map.toArgb(1), expectedArgb(1))
    assertEquals(map.toArgb(10), expectedArgb(10))
    assertEquals(map.toArgb(255), expectedArgb(255))
  }

  test("CyclicColorMap(states) wraps state back to black") {
    assertEquals(map.toArgb(states), 0xff000000)
  }

}
