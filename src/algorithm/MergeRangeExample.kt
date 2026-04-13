package algorithm

/**
 * 56. 合并区间
 * https://leetcode.cn/problems/merge-intervals/description/?envType=problem-list-v2&envId=kaKOoTTB
 */
class MergeRangeExample {
    fun merge(intervals: Array<IntArray>): Array<IntArray> {
        // 异常case
        if(intervals.isEmpty())
            return arrayOf<IntArray>()
        // 1.排序方便重叠比较和缩减搜索空间
        // 2.初始化结果数组，原数组的首个子数组存入结果数组作为结果数组最后一个子数组待比较和更新
        // 3.循环遍历原数组，取出子数组与结果数组最后一个子数组比较，合并区间排除无效组合
        // 4.如果区间重叠，合并区间更新结果数组尾子数组右边界继续下一次循环重复3，否则子数组添加到结果集末尾继续下一次循环
        intervals.sortBy{it[0]}
        val resultArray = arrayListOf<IntArray>()
        resultArray.add(intervals.first())
        for(i in 1..<intervals.size){
            val first = intervals[i].first()
            val last = intervals[i].last()
            val resultLast = resultArray.last().last()
            if(first<=resultLast) {
                resultArray.last()[1]=maxOf(last,resultLast)
            }else{
                resultArray.add(intArrayOf(first,last))
            }
        }

        return resultArray.toTypedArray()
    }
}