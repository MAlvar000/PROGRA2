public class factorial{
    
static int factorial1(int n){
    int producto = 1;
    for(int i = 1; i <= n; i++){
        producto *= i;
    } return producto;
}


static int factorial2 (int n, int i, int producto){
    if(i > n){
        return producto;
    }else{
        return factorial2 (n, i+1, producto * i);
    }
}

static int factorial3 (int n){
    if(n == 0){
        return 1;
    }else{
        return n*factorial3(n-1);
    }
}
}