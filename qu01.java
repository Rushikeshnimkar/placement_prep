public class qu01 {
    public static void main(String[] args) {
        String[] str ={"car", "truck"};
        String para = " have 2 Car one is Baleno Car and other is Farari Car but Truck is used for \n" +
                "transportation. ";
        String lowercase = para.toLowerCase();
        for(String s: str){
            int index =0;
            int count =0;


            while ((index = lowercase.indexOf(s, index)) != -1) {
                count++;
                index = index + s.length();
            }

            System.out.println(s + "occures " + count+ "times");

        }

    }
}
