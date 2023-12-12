public class SeqString implements IString{
    private char[] strvalue;//字符串组
    private int curlen;//当前串长度
    
    public SeqString(){
        strvalue = new char[0];
        curlen=0;
    }
    //构造方法2，以字符串常量构造串对象
    public SeqString(String str){
        char[] tempchararray = str. toCharArray();
        strvalue = tempchararray;
        curlen = tempchararray. length;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "SeqString{" +
                "strvalue=" + java.util.Arrays.toString(strvalue) +
                ", curlen=" + curlen +
                '}';
    }

    //构造方法3，以字符数组构造串对象
    public SeqString(char[] value){
        this. strvalue =new char[ value.length];
        for(int i=0;i<value.length; i++){
        this. strvalue[i]= value[i];
        curlen = value.length;
        }
    }
    //将一个已经存在的串置成空串
    public void clear(){
        this.curlen=0;
    }
    //判断当前串是否为空，若为空，则返回true;否则返回false
    public boolean isEmpty(){
        return curlen== 0;
    }
    //返回字符串长度
    public int length(){
        return curlen;
    }
    //返回字符串中序号为index的字符
    public char charAt(int index){
        if((index<0)||(index>=curlen)){
            throw new StringIndexOutOfBoundsException(index);
        }
        return strvalue[index];
    }

    //扩充字符串存储空间容量，参数指定容量
    public void allocate( int newCapacity){
        char[] temp = strvalue;
        strvalue = new char[newCapacity];
        for(int i=0;i<temp. length; i++)
        strvalue[i] = temp[i];
    }
    //返回串中序号从begin至end-1的子串
    public IString subString( int begin, int end){
        if(begin<0){
            throw new StringIndexOutOfBoundsException("起始位不为0");
        }if(end>curlen){
            throw new StringIndexOutOfBoundsException("起始位不大于串当前长度"+curlen);
        }if(begin>end){
            throw new StringIndexOutOfBoundsException("起始位不大于结束位");
        }if(begin==0 && end==curlen){
            return this;
        }else{
            char[]buffer = new char[end-begin];
            for(int i=0;i<buffer.length;i++){
                buffer[i]=this.strvalue[i+begin];
            }
            return new SeqString(buffer);
        }
    }
    //在当前串的第offset个字符之前插入串stroulsvx
    public IString insert( int offset, IString str) {
        if ((offset <0)||(offset>this.curlen)){
            throw new StringIndexOutOfBoundsException("插入位置不合法");
        }
        int len = str.length();
        int newCount = this.curlen + len;
        if (newCount> strvalue. length){
            allocate(newCount);
        }
        for (int i = this.curlen -1;i>= offset;i--){
        strvalue[len + i] = strvalue[i];//从offset开始向后移动len个字符
        }
        for(int i=0;i<len; i++){
        //复制串str
        strvalue[offset + i] = str.charAt(i);
        this.curlen = newCount;
        }
        return this;
        }//算法4.2结束

        //删除从begin 到end-1的子串，0≤begin≤length()-1,1≤end≤length()
        public IString delete( int begin, int end){
        if(begin<0){
            throw new StringIndexOutOfBoundsException("起始位置不能小于0");}
        if(end>curlen){
            throw new StringIndexOutOfBoundsException("结束位置不能大于串的当前长度："+curlen);}
        if(begin>end){
            throw new StringIndexOutOfBoundsException("开始位置不能大于结束位置");}
        for(int i=0;i<curlen -end;i++)
        //当前串长度减去(end- begin)
        //从end开始至串尾的子串向前移动到从begin开始的位置
            {strvalue[begin + i] = strvalue[end + i];}
        curlen = curlen-(end - begin);
        return this;
        }
        public int compareTo(SeqString str){
            int len1 = curlen;
            int len2 = str.curlen;
            int n = Math.min(len1,len2);
            char[]s1=strvalue;
            char[]s2=str.strvalue;
            int k =0;
            while(k<n){
                char ch1 = s1[k];
                char ch2 = s2[k];
                if(ch1 != ch2){
                    return ch1-ch2;
                }
                k++;
            }
            return len1-len2;
        }

        }
    
    
