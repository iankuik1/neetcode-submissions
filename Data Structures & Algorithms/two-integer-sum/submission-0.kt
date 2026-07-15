class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val hashmap = mutableMapOf<Int, Int>()

        for (i in nums.indices) {
            val complement = target - nums[i]

            hashmap[complement]?.let { index ->
                return intArrayOf(index, i)
            }

            hashmap[nums[i]] = i
        }

        return intArrayOf()
    }
}