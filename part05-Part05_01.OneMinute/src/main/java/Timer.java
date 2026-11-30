public class Timer {
    private int hundreaths;
    private ClockHand seconds;

    public Timer(){
        this.hundreaths = 00;
        this.seconds = new ClockHand(60);
    }

    public void advance(){
        this.hundreaths++;

        if (this.hundreaths >= 100) {
            this.hundreaths = 00;
            this.seconds.advance();
        }
    }

    public String toString() {
        if(this.hundreaths < 10){
            return this.seconds + ":0" + this.hundreaths;
        }else{
            return this.seconds + ":" + this.hundreaths;
        }
    }
}
