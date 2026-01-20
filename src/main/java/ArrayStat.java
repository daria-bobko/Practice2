public class ArrayStat {
    public static int findMin(int[] array){
        if(array == null || array.length < 0 ){
            throw new ArrayIndexOutOfBoundsException("Incorrect array was chosen for this command");
        }
        int min = array[0];
        for(int value : array) {
            if(value < min){
                min = value;}
        }
return min;}
public static int findMax(int[]array){
    if(array == null || array.length < 0 ){
        throw new ArrayIndexOutOfBoundsException("Incorrect array was chosen for this command");
    }
    int max = array[0];
    for (int value : array) {
        if(value > max){
            max = value;}}
    return max;}
public static double calculateAvg(int[] array){
    if(array == null || array.length < 0 ){
        throw new ArrayIndexOutOfBoundsException("");
    }
    int sum = 0;
    for (int value : array){
        sum +=value;
    }
    return (double) sum  / array.length;}}
