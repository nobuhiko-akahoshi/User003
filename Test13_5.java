import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class Test13_5 {
    public static void main(String[] args) {
        // PostgrogreSQLに接続するための情報
        String url = "jdbc:postgresql://localhost:5432/practice";
        String user = "postgres";
        String password = "maple";
        // SQLを実行するための情報
        String sql = "SELECT * FROM public.member ORDER BY id ASC";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        // ========================================
        // public.memberテーブルから全ての列を取得する
        // ========================================
        try{
            // PostgreSQLに接続
            con = DriverManager.getConnection(url , user , password);
            // SQLを実行する準備
            ps = con.prepareStatement(sql);
            // SQLを実行して結果を取得
            rs = ps.executeQuery();
            // カラム情報を取得
            ResultSetMetaData metaData = rs.getMetaData();
            // カラム数を取得
            int columnCount = metaData.getColumnCount();

            // 1レコードずつ取得
            while(rs.next()){

                //取得したカラムを取得
                for(int i = 1 ; i <= columnCount ; i++){
                    // カラム名とその値を取得する
                    String columnName = metaData.getColumnName(i);
                    Object vulue = rs.getObject(i);

                    System.out.print(columnName + ":" + vulue);

                    // 最後のカラム以外はスペースを入れる
                    if(i < columnCount){
                        System.out.print(" ");
                    }
                }
                // 1行終わったら改行する
                System.out.println();
            }
            
        }catch(SQLException e){
            e.printStackTrace();
        }finally{
            // 使用したものを最後に開いたものから閉じる
            try{
                if(rs != null){
                    rs.close();
                }
            }catch(SQLException e){
                e.printStackTrace();
            }
            try {
                if(ps != null){
                    ps.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if(con != null){
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
