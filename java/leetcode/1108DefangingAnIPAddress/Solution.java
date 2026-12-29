// Pattern: String Manipulation
// Time: O(n), where n is the length of the input string, Space: O(n), where n is the length of the input string

class Solution {
    public String defangIPaddr(String address) {
        String[] newAddressChars = new String[address.length()];
        for (int i = 0; i < address.length(); i++){
            String c = String.valueOf(address.charAt(i));
            if (c.equals(".")){
                newAddressChars[i] = "[.]";
            } else {
                newAddressChars[i] = c;
            }
        }

        return String.join("",newAddressChars);
    }
}