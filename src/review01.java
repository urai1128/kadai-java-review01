
public class review01 {

    public static void main(String[] args) {
        int price = 1000;  //商品価格
        int tax = taxAmount(price,10);//消費税額
        int allamount = tax + price; //消費税＋商品価格＝税込価格

        System.out.println(price +"円の商品の税込価格は" + allamount +"円" + "(消費税は"+ tax + "円)です");
    }
        //↓税額計算メソッド
    public static int taxAmount(int price, int taxRate) {
        int num =   price * taxRate / 100; //割合を整数で計算
        return num;



    }

}
