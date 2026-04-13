package algorithm

/**
 * 209. 长度最小的子数组
 * https://leetcode.cn/problems/minimum-size-subarray-sum/description/?envType=problem-list-v2&envId=kaKOoTTB
 */
class MinSubArrayLengthExample {
    fun minSubArrayLen(target: Int, nums: IntArray): Int {
        var minLen = Int.MAX_VALUE
        var sum = 0
        var left = 0
        for (right in 0 until nums.size) {
            sum += nums[right]
            while (sum >= target) {
                minLen = minOf(minLen, right - left + 1)
                sum -= nums[left]
                left++
            }
        }

        return if (minLen == Int.MAX_VALUE) 0 else minLen
    }

    fun minSubArrayLen2(target: Int, nums: IntArray): Int {
        var minLen = Int.MAX_VALUE
        var sum = 0
        val sumArray = IntArray(nums.size + 1)
        for (i in 0 until nums.size) {
            sum += nums[i]
            sumArray[i + 1] = sum
        }
        for (left in 0 until sumArray.size - 1) {
            val resolveTarget = sumArray[left] + target
            var right = sumArray.binarySearch(resolveTarget, left + 1, sumArray.size)
            if (right < 0) {
                right = -(right + 1)
            }
            if (right < sumArray.size) {
                minLen = minOf(minLen, right - left)
            }
        }
        return if (minLen == Int.MAX_VALUE) 0 else minLen
    }
}

