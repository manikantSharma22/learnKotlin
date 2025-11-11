fun main() {
    val arr = intArrayOf(1,2,3,4);
    println(arr[0]);
    println("5th element of arr: ${arr.getOrNull(4)}")

    val arr2 = intArrayOf(5,6,7,8);
    println("Indices off arr2 ${arr2.indices}")
    println(arr2[0])

    val arr3 = Array(4) {it+10};
    var i = 0
    while (i < arr3.size){
        print("${arr3[i]} ")
        i++
    }
    println()
    println("arr3: ${arr3.contentToString()}")

    // MutableList
    val ml = mutableListOf<Int>();
    for(num in arr3){
      ml.add(num);
    }
    println("MutableList $ml")
}