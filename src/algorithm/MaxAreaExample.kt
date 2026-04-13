package algorithm

/**
 * 11. 盛最多水的容器
 * https://leetcode.cn/problems/container-with-most-water/description/?envType=problem-list-v2&envId=kaKOoTTB
 */
class MaxAreaExample {

    fun maxArea(height: IntArray): Int {
        // 1.定义初始边界，左右指针，最大面积
        // 2.移动指针，排除无效组合
        // 3.找到最大面积额输出
        var left = 0
        var right = height.size-1
        var maxArea = 0
        while(left<right){
            val currentArea = (right-left)*Math.max(height[left],height[right])
            maxArea = Math.max(maxArea,currentArea)
            if(height[left]<=height[right]){
                left++
            }else{
                right--
            }
        }
        return maxArea
    }
}