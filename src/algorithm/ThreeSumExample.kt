package algorithm

/**
 * 15. 三数之和
 * https://leetcode.cn/problems/3sum/description/?envType=problem-list-v2&envId=kaKOoTTB
 */
class ThreeSumExample {
    fun threeSum(nums: IntArray): List<List<Int>> {
        if (nums.size < 3) return emptyList()

        val threeSumList = arrayListOf<List<Int>>()
        // 1.排序
        // 2.外层循环去重
        // 3.内层循环，双指针缩减搜索空间加去重
        nums.sort()

        val size = nums.size
        for (i in 0 until size - 2) {
            if (i > 0 && nums[i] == nums[i - 1])
                continue
            val first = nums[i]
            var left = i + 1
            var right = size - 1
            val target = -first
            while (left < right) {
                if (left > i + 1 && nums[left - 1] == nums[left]) {
                    left++
                    continue
                }

                if (right < size - 1 && nums[right - 1] == nums[right]) {
                    right--
                    continue
                }

                val sum = nums[left] + nums[right]
                when {
                    sum == target -> {
                        threeSumList.add(listOf(first, nums[left], nums[right]))
                        left++
                        right--
                    }
                    sum > target -> right--
                    else -> left++
                }
            }
        }

        return threeSumList
    }
}
