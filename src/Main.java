void main() {
    System.out.println(scobochki("(efbeifbeiufb)(fhhbwfh(ifbewifbw))"));
    System.out.println(scobochki("(efbeifbeiufb)(fhhbwfh(ifbewifbw)"));
    System.out.println(scobochki(")()(())"));
    System.out.println(scobochki("()((()"));
    System.out.println(scobochki("(C(C(C(C())cCCC0))(}))"));
    System.out.println(scobochki("{([])}"));
}
Boolean scobochki(String s){
    char[] arr = s.toCharArray();
    ArrayList<Character> opened =  new ArrayList<>();
    Map<Character, Character> counters = Map.of(')', '(', ']', '[',
            '}', '{');
    for(char c : arr){
        if(c == '(' || c == '[' || c == '{'){
            opened.add(c);
        }
        else if(c == ')' || c == ']' || c == '}'){
            if(!opened.isEmpty() && opened.getLast() == counters.get(c)){
                opened.removeLast();
            }
            else{return false;}
        }
    }
    if(opened.size() != 0){
        return false;
    }
    else{return true;}
}


