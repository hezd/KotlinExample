package algorithm

/**
 * 15. 三数之和
 * https://leetcode.cn/problems/3sum/description/?envType=problem-list-v2&envId=kaKOoTTB
 */
class ThreeSumExample {
    fun threeSum(nums: IntArray): List<List<Int>> {
        // 异常case
        if (nums.size < 3)
            return emptyList()
        // 排序+对撞指针
        // 1.初始化对结果集
        // 2.排序，方便排除无效组合
        // 3.外层循环，去重防止重复搜索，从第二个元素开始与前一个比较如果相同停止本次循环继续下一轮循环
        // 4.内层循环，去重防止重复记录，找到目标三元组后更新结果集使用两个嵌套循环对左右边界去重如果有重复将指针定位到连续重复区域边缘最后一个元素，最后移动左右指针进入下一轮搜索

        nums.sort()
        val threeSumList = ArrayList<List<Int>>()

        for (i in 0 until nums.size - 2) {
            val first = nums[i]
            if (i > 0 && first == nums[i - 1])
                continue

            var left = i + 1
            var right = nums.size - 1
            while (left < right) {
                val second = nums[left]
                val third = nums[right]
                val sum = first + second + third
                when {
                    sum == 0 -> {
                        threeSumList.add(listOf(first, second, third))
                        while (left < right && second == nums[left + 1]) {
                            left++
                        }
                        while (left < right && third == nums[right - 1]) {
                            right--
                        }
                        left++
                        right--
                    }

                    sum > 0 -> {
                        right--
                    }

                    else -> {
                        left++
                    }
                }

            }
        }
        return threeSumList.toList()
    }
}
