class Solution {

    public String encode(List<String> strs) { // ["Hello", "World"] -> "Hello World"
        StringBuilder encode = new StringBuilder();

        int in_len = strs.size();
        for (int i = 0; i < in_len; i++){
            encode.append(strs.get(i));
            /* if (i + 1 < in_len){
                encode.append(",");
            }*/
            
            encode.append("é");
        }

        String encoded_string = encode.toString();
        return encoded_string;
    }

    public List<String> decode(String str) {
        // "Hello World" -> ["Hello", "World"]
        List<String> decoded = new ArrayList<>();
        // Build a string until comma is hit. Add buffer to str array,
        // reset buffer, repeat.
        int str_len = str.length();
        StringBuilder buffer = new StringBuilder();
        for(int i = 0; i < str_len; i++){
            char curr = str.charAt(i);
            if (curr == 'é'){
                // Copy buffer to output
                decoded.add(buffer.toString());
                // Clear buffer
                buffer.setLength(0); // Looked this up
            } else {
                // Add char to buffer
                buffer.append(curr);
            }
        }
/*         for (Character chr : str){
            if(chr.equals(',')){
                decoded.add(buffer.toString());
                StringBuilder buffer = new StringBuilder();
            } else {
                buffer.append(chr);
            }
        } */
        return decoded;        
    }
}
