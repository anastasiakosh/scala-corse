package example

object Lists:

  /**
   * This method computes the sum of all elements in the list xs.
   *
   * @param xs A list of natural numbers
   * @return The sum of all elements in `xs`
   */
  def sum(xs: List[Int]): Int =
    if xs.isEmpty then 0
    else xs.head + sum(xs.tail)

  /**
   * This method returns the largest element in a list of integers.
   *
   * @param xs A list of natural numbers
   * @return The largest element in `xs`
   * @throws java.util.NoSuchElementException if `xs` is empty
   */
  def max(xs: List[Int]): Int =
    if xs.isEmpty then throw new java.util.NoSuchElementException("empty list")
      else if xs.tail.isEmpty then xs.head
      else
        val tailMax = max(xs.tail)
        if xs.head > tailMax then xs.head else tailMax
