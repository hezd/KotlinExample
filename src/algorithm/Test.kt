package algorithm

class Test {
}

class Solution {
    fun threeSum(nums: IntArray): List<List<Int>> {
        // 异常case
        if(nums.size<3)
            return emptyList()
        // 排序+对撞指针
        // 1.初始化对撞指针，结果集
        // 2.排序，方便排除无效组合
        // 3.外层循环，去重，确定第一个元素
        // 4.内层循环，去重，对撞指针缩减搜索空间
        nums.sort()
        val threeSumList = ArrayList<List<Int>>()
        var left = 1
        var right = nums.size-1
        for(i in 0 until nums.size-2){
            val first = nums[i]
            if(first==nums[i+1])
                continue
            while(left<right){
                val second = nums[left]
                val third = nums[right]
                if(second==nums[left+1]){
                    left++
                    continue
                }
                if(third == nums[right-1]){
                    right--
                    continue
                }
                val sum = second+third
                when{
                    sum==0->{
                        threeSumList.add(listOf(first,second,third))
                        left++
                        right--
                    }
                    sum>0->{
                        right--
                    }
                    else->{
                        left++
                    }
                }

            }
            continue
        }
        return threeSumList.toList()
    }
}