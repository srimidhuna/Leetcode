class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<asteroids.length;i++){
            if(asteroids[i]>0){
                s.push(asteroids[i]);
            }
            else{
                boolean alive=true;
                while(alive && !s.isEmpty() && s.peek()>0){
                    if(s.peek()<Math.abs(asteroids[i])){
                        s.pop();
                    }
                    else if(s.peek()==Math.abs(asteroids[i])){
                        s.pop();
                        alive=false;
                    }
                    else{
                        alive=false;
                    }
                }
                if(alive){
                    s.push(asteroids[i]);
                }
            }
        }
        return s.stream().mapToInt(Integer::intValue).toArray();
    }
}