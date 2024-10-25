public class LinkStrand implements IDnaStrand {
    private Node myFirst, myLast;
    private long mySize;
    private int myAppends;
    private int myIndex;
    private Node myCurrent;
    private int myLocalIndex;

    public LinkStrand(){
        this("");
        
    }
    public LinkStrand(String source){
        initialize(source);
    }
    private class Node{
        String info;
        Node next;

        public Node(String s){
            this.info = s;
            this.next = null;
        }
    }
    @Override
    public long size() {
        return mySize;
    }
    @Override
    public void initialize(String source){
        this.myFirst = new Node(source);
        this.myLast = myFirst;
        this.mySize = source.length();
        this.myAppends =  0;
        this.myIndex = 0;
        this.myCurrent = myFirst;
        this.myLocalIndex = 0;
    }
    @Override
    public IDnaStrand getInstance(String source) {
        return new LinkStrand(source);

    }
    @Override
    public IDnaStrand append(String dna){
        myLast.next = new Node(dna);
        myLast = myLast.next;
        mySize += dna.length();
        myAppends++;
        return this;
    }
    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        Node list = myFirst;
        while(list != null){
            s.append(list.info);
            list = list.next;
        }
        return s.toString();
    }
    
    @Override
    public IDnaStrand reverse() {
        LinkStrand reversedStrand = new LinkStrand();
        Node current = myFirst;
        while(current != null){
            String reversedInfo = new StringBuilder(current.info).reverse().toString();
            Node newNode = new Node(reversedInfo);
            newNode.next = reversedStrand.myFirst;
            reversedStrand.myFirst = newNode;
            current = current.next;       
        }
        reversedStrand.mySize = this.mySize;
        reversedStrand.myAppends = this.myAppends;
        return reversedStrand;
    }
    @Override
    public int getAppendCount(){
        return myAppends;
    }   
    @Override
    public char charAt(int index){
        if(index < 0 || index >= mySize) {
            throw new IndexOutOfBoundsException("Index " + index + "is unbound");
        }
        if(index < myIndex){
            myIndex = 0;
            myLocalIndex = 0;
            myCurrent = myFirst;
        }
        for(int i = myIndex; i < index; i++){
            myIndex++;
            myLocalIndex++;
            if(myLocalIndex == myCurrent.info.length()){
                myLocalIndex = 0;
                myCurrent = myCurrent.next;
            }
        }
        return myCurrent.info.charAt(myLocalIndex);
        
    }

    
}
