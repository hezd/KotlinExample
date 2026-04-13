package algorithm

/**
 * 209. 长度最小的子数组
 * https://leetcode.cn/problems/minimum-size-subarray-sum/description/?envType=problem-list-v2&envId=kaKOoTTB
 */
class MinSubArrayLengthExample {
    fun minSubArrayLength(target: Int, nums: IntArray): Int {
        // 前缀和+二分查找
        // 1.计算初始化全局前缀和数组
        // 2.外层循环确定二分查找左边界，内层循环动态修正target，二分查找
        // 3.如果二分查找找到目标元素，更新最小长度继续执行一次外层循环，否则直接进入下一次外层循环

        val sums = IntArray(nums.size)
        for(i in 1 until nums.size) {
            sums[i] += nums[i-1]
        }
        var minArrayLength = Int.MIN_VALUE
        for(i in sums.indices) {
            val resolveTarget = sums[i]-sums[i-1]+target
            val index = nums.binarySearch(resolveTarget,i,sums.size)
            if(index >= 0) {
                minArrayLength = Math.min(minArrayLength,index-i)
            }
        }
        return if (minArrayLength == Int.MIN_VALUE) 0 else minArrayLength
    }
}