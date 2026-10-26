//------------ edunate class 1.0 2024-06-05-----------------

// class Demo{
//     public static void main(String[] arg){
//         int a=10;
//         System.out.println(a);  
//     }
// }

//------------ star pattern 1.0 2024-06-05-----------------

// class Demo{
//     public static void main(String[] arg){
//         int i,j;
//         for(i=1;i<=5;i++){
//             for(j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


// class Demo{
//     public static void main(String[] arg){
//         int i,j;
//         for(i=1;i<=5;i++){
//             for(j=1;j<=i;j++){
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
// }

//---------- batterfly pattern 1.0 2024-06-05-----------------

// class Demo{
//     public static void main(String[] arg){
//         int i,j;
//         for(i=1;i<=5;i++){
//             for(j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             for(j=1;j<=2*(5-i);j++){
//                 System.out.print(" ");
//             }
//             for(j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

//---------- z pattern 1.0 2024-06-05-----------------

class Demo{
    public static void main(String[] arg){
        int i,j;
        for(i=1;i<=5;i++){
            for(j=1;j<=5;j++){
                if(i==1 || i==5 || i+j==6){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}