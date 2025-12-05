package CodeSignal.SampleQuestions;

// Given an array a, your task is to output an array b of the same length by applying the following transformation: 
// – For each i from 0 to a.length - 1 inclusive, b[i] = a[i - 1] + a[i] + a[i + 1]
// – If an element in the sum a[i - 1] + a[i] + a[i + 1] does not exist, use 0 in its place
// – For instance, b[0] = 0 + a[0] + a[1]
public class ArrayManipulation {
    public static void main(String[] args){
        int[] input = new int[]{4, 0, 1, -2, 3};
        int[] output = transformArray(input);
        for(int b: output){
            System.out.println(b +", ");
        }
    }

    public static int[] transformArray(int[] input){
        int length = input.length;
        int[] output = new int[length];
        for(int i=0; i<input.length; i++){
            int first=0;
            int last=0;
            if(i>0){
                first=input[i-1];
            }
            if(i<input.length-1){
                last = input[i+1];
            }
            output[i] = first + input[i] + last;
        }
        return output;
    }
}
